package principal;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import entidades.Cliente;
import entidades.Eshak;
import entidades.Steven;
import dialogos.NodoDialogo;
import dialogos.OpcionDialogo;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector2;
import utilidades.ManejadorEntrada;
import entidades.Producto;

public class JuegoPantalla implements Screen {

    private final Main juego;
    private OrthographicCamera camara;
    private Viewport vista;
    private ManejadorEntrada entrada;

    private Texture fondoCantina;
    private Texture mostrador;
    private Texture texturaCoca;
    private Texture imagenFinalDia;

    private Cliente cliente;
    private ManejadorCocina cocinaManager;
    private Sound sonidoVenta;

    private ShapeRenderer shapeRenderer;
    private BitmapFont fuente;

    private boolean dialogoActivo = false;
    private boolean dialogoTerminado = false;
    private boolean mostrandoRespuestaEntrega = false;
    private boolean respuestaDelSistema = false;

    private String textoRespuestaEntrega = "";

    private float posX = -350;
    private float posY = 60;
    private float destinoX = 200;
    private float velocidad = 250;
    private float tiempoCaminado = 0;

    private boolean llegoAlMostrador = false;
    private boolean retirandose = false;
    private boolean noHayMasClientes = false;

    private float anchoPersonaje = 480;
    private float altoPersonaje = 510;

    private boolean transicionando = false;
    private float tiempoTransicion = 0;
    private static final float DURACION_TRANSICION = 0.5f;

    private static final float ANCHO_VIRTUAL = 1280;
    private static final float ALTO_VIRTUAL = 720;

    private float cocaX = 1205;
    private float cocaY = 275;
    private float cocaAncho = 26;
    private float cocaAlto = 48;

    private float tiempoHambre = 0;
    private static final float INTERVALO_HAMBRE = 5f;

    // Cierre del día
    private boolean mostrandoCierreDia = false;
    private boolean mostrandoImagenFinal = false;
    private boolean esperandoEspacioCierre = false;

    public JuegoPantalla(Main juego) {
        this.juego = juego;

        camara = new OrthographicCamera();
        vista = new FitViewport(ANCHO_VIRTUAL, ALTO_VIRTUAL, camara);
        vista.apply(true);

        entrada = new ManejadorEntrada(vista);

        fondoCantina = new Texture(
            Gdx.files.internal("MENUS/CANTINA DEFI.png")
        );

        mostrador = new Texture(
            Gdx.files.internal("MENUS/MOSTRADOR.png")
        );

        texturaCoca = new Texture(
            Gdx.files.internal("MENUS/COCA.png")
        );

        imagenFinalDia = new Texture(
            Gdx.files.internal("MENUS/FINAL_DIA.jpeg")
        );

        sonidoVenta = Gdx.audio.newSound(
            Gdx.files.internal("SONIDOS/click_o_caja.mp3")
        );

        cliente = new Steven();

        shapeRenderer = new ShapeRenderer();

        fuente = new BitmapFont();
        fuente.getData().setScale(1.5f);

        cocinaManager = new ManejadorCocina(juego.jugador);
    }

    @Override
    public void render(float delta) {

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (mostrandoImagenFinal) {
            dibujarImagenFinal();
            if (entrada.presionoEspacio()) {
                // El día finalizó. Por ahora volvemos al menú.
                juego.setScreen(new MenuPantalla(juego));
            }
            return;
        }

        if (mostrandoCierreDia) {
            dibujarCierreDia();

            if (entrada.presionoEspacio()) {
                mostrandoCierreDia = false;
                mostrandoImagenFinal = true;
            }
            return;
        }

        cocinaManager.actualizar(delta);

        if (!noHayMasClientes) {
            tiempoHambre += delta;

            if (tiempoHambre >= INTERVALO_HAMBRE) {
                juego.jugador.reducirHambre();
                tiempoHambre = 0;
            }
            if (juego.jugador.getHambre() <= 0) {
                juego.setScreen(new PerderHambrePantalla(juego));
                return;
            }
        }

        if (entrada.presionoEscape()) {
            juego.setScreen(new PausaPantalla(juego, this));
            return;
        }

        if (transicionando) {
            tiempoTransicion += delta;

            if (tiempoTransicion >= DURACION_TRANSICION) {
                juego.setScreen(new Cocina(juego, this, cocinaManager));
                return;
            }
        }

        actualizarMovimiento(delta);

        if (llegoAlMostrador && !retirandose &&
            !noHayMasClientes && !dialogoActivo &&
            !dialogoTerminado && !mostrandoRespuestaEntrega) {

            dialogoActivo = true;
        }

        if (entrada.hayClick()) {
            Vector2 pos = entrada.getUltimoClick();

            manejarComerPancho(pos);
            manejarEntregaPedido(pos);
            manejarVentaCoca(pos);

            if (!mostrandoRespuestaEntrega && dialogoActivo) {
                manejarClickDialogo(pos);
            }
        }

        if (mostrandoRespuestaEntrega) {

            if (entrada.presionoEspacio()) {
                mostrandoRespuestaEntrega = false;
                respuestaDelSistema = false;
                comprobarSalidaCliente();
            }

        } else if (dialogoActivo) {

            NodoDialogo nodoActual =
                cliente.getDialogo().getNodoActual();

            if (nodoActual.getOpciones().isEmpty() &&
                entrada.presionoEspacio()) {

                dialogoActivo = false;
                dialogoTerminado = true;
                comprobarSalidaCliente();
            }
        }

        if (!transicionando && entrada.presionoDerecha()) {
            transicionando = true;
            tiempoTransicion = 0;
        }

        if (!transicionando && entrada.presionoIzquierda()) {
            juego.setScreen(new ComputadoraPantalla(juego, this));
            return;
        }

        camara.update();

        juego.batch.setProjectionMatrix(camara.combined);
        juego.batch.begin();

        if (llegoAlMostrador) {
            juego.batch.setColor(0.65f, 0.65f, 0.65f, 1f);
        } else {
            juego.batch.setColor(1f, 1f, 1f, 1f);
        }

        juego.batch.draw(
            fondoCantina, 0, 0,
            ANCHO_VIRTUAL, ALTO_VIRTUAL
        );

        juego.batch.setColor(1f, 1f, 1f, 1f);

        float anguloInclinacion = 0;

        if (!llegoAlMostrador || retirandose) {
            anguloInclinacion =
                (float) Math.sin(tiempoCaminado * 12) * 10f;
        }

        if (!noHayMasClientes) {
            Texture texturaCliente = cliente.getTextura();

            juego.batch.draw(
                texturaCliente,
                posX, posY,
                anchoPersonaje / 2f, 0,
                anchoPersonaje, altoPersonaje,
                1f, 1f,
                anguloInclinacion,
                0, 0,
                texturaCliente.getWidth(),
                texturaCliente.getHeight(),
                false, false
            );
        }

        juego.batch.draw(
            mostrador, 0, 0,
            ANCHO_VIRTUAL, ALTO_VIRTUAL
        );

        juego.batch.draw(
            texturaCoca,
            cocaX, cocaY,
            cocaAncho, cocaAlto
        );

        juego.batch.end();

        if (mostrandoRespuestaEntrega) {
            dibujarRespuestaEntrega();
        } else if (dialogoActivo) {
            dibujarDialogo();
        }

        dibujarHUD();
        dibujarBarraCoccionHUD();

        if (transicionando) {
            float alpha = Math.min(
                1f, tiempoTransicion / DURACION_TRANSICION
            );

            dibujarTransicion(alpha);
        }
    }

    private void manejarComerPancho(Vector2 posicion) {

        float x = posicion.x;
        float y = posicion.y;

        if (x >= 20 && x <= 220 &&
            y >= 20 && y <= 65) {

            if (cocinaManager.comerPancho()) {

                respuestaDelSistema = true;

                textoRespuestaEntrega =
                    "Te comiste el pancho. Recuperaste 30 puntos de hambre.";

                mostrandoRespuestaEntrega = true;
                dialogoActivo = false;
            }
        }
    }

    private void actualizarMovimiento(float delta) {

        if (retirandose) {

            tiempoCaminado += delta;
            posX += velocidad * delta;

            if (posX > ANCHO_VIRTUAL) {

                boolean eraSteven = cliente instanceof Steven;

                cliente.dispose();

                if (eraSteven) {

                    cliente = new Eshak();
                    prepararEntradaCliente();

                } else {

                    noHayMasClientes = true;
                    retirandose = false;
                    llegoAlMostrador = false;
                    dialogoActivo = false;
                    dialogoTerminado = true;

                    mostrandoCierreDia = true;
                }
            }

        } else if (!llegoAlMostrador && !noHayMasClientes) {

            tiempoCaminado += delta;
            posX += velocidad * delta;

            if (posX >= destinoX) {
                posX = destinoX;
                llegoAlMostrador = true;
            }
        }
    }

    private void comprobarSalidaCliente() {

        if (cliente.pedidoCompleto() &&
            dialogoTerminado &&
            !mostrandoRespuestaEntrega &&
            !retirandose) {

            retirandose = true;
            dialogoActivo = false;
            tiempoCaminado = 0;
        }
    }

    private void prepararEntradaCliente() {

        posX = -350;
        posY = 60;
        tiempoCaminado = 0;

        llegoAlMostrador = false;
        retirandose = false;
        dialogoActivo = false;
        dialogoTerminado = false;
        mostrandoRespuestaEntrega = false;
        respuestaDelSistema = false;
        textoRespuestaEntrega = "";
    }

    private void mostrarRespuestaCliente(String texto) {

        respuestaDelSistema = false;
        textoRespuestaEntrega = texto;
        mostrandoRespuestaEntrega = true;
        dialogoActivo = false;
    }

    private void manejarEntregaPedido(Vector2 posicion) {

        if (!llegoAlMostrador || retirandose) return;

        float x = posicion.x;
        float y = posicion.y;

        if (x >= posX && x <= posX + anchoPersonaje &&
            y >= posY && y <= posY + altoPersonaje) {

            if (!cliente.tieneProductoPendiente("Pancho")) {
                return;
            }

            if (cocinaManager.entregarPanchoACliente()) {

                Producto pancho = cliente.buscarProducto("Pancho");

                juego.jugador.agregarDinero(
                    pancho.getPrecioVenta()
                );

                cliente.completarProducto("Pancho");

                sonidoVenta.play(juego.volumen);

                mostrarRespuestaCliente("Gracias por el pancho.");
            }
        }
    }

    private void manejarVentaCoca(Vector2 posicion) {

        if (!llegoAlMostrador || retirandose) return;

        float x = posicion.x;
        float y = posicion.y;

        if (x >= cocaX && x <= cocaX + cocaAncho &&
            y >= cocaY && y <= cocaY + cocaAlto) {

            if (!cliente.tieneProductoPendiente("Coca-Cola")) {
                return;
            }

            if (!juego.jugador.tieneStockCocas()) {

                mostrarRespuestaCliente(
                    "No tenés más Coca-Cola en stock."
                );

                return;
            }

            Producto coca = cliente.buscarProducto("Coca-Cola");

            juego.jugador.descontarStockCoca();

            juego.jugador.agregarDinero(
                coca.getPrecioVenta()
            );

            cliente.completarProducto("Coca-Cola");

            sonidoVenta.play(juego.volumen);

            mostrarRespuestaCliente(
                "¡Espectacular! Nada mejor que una Coca bien fría."
            );
        }
    }

    private void dibujarHUD() {

        shapeRenderer.setProjectionMatrix(camara.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(0, 0, 0, 0.7f);
        shapeRenderer.rect(0, 680, ANCHO_VIRTUAL, 40);

        shapeRenderer.setColor(0.2f, 0.5f, 0.2f, 1f);
        shapeRenderer.rect(20, 20, 200, 45);

        shapeRenderer.end();

        juego.batch.begin();

        fuente.setColor(Color.WHITE);

        String informacion =
            "Dinero: $" + (int) juego.jugador.getDinero() +
                "   |   Hambre: " + juego.jugador.getHambre() +
                "   |   Infracciones: " + juego.jugador.getInfracciones() +
                "   |   Panchos: " + juego.jugador.getStockPanchos() +
                "   |   Cocas: " + juego.jugador.getStockCocas() +
                "   |   [IZQ] Computadora   |   [DER] Cocina   |   [ESC] Pausa";

        fuente.draw(juego.batch, informacion, 20, 706);
        fuente.draw(juego.batch, "COMER PANCHO", 45, 49);

        juego.batch.end();
    }

    private void dibujarDialogo() {

        NodoDialogo nodo = cliente.getDialogo().getNodoActual();

        shapeRenderer.setProjectionMatrix(camara.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(new Color(0, 0, 0, 0.85f));
        shapeRenderer.rect(80, 40, 1120, 250);

        shapeRenderer.end();

        juego.batch.begin();

        fuente.setColor(Color.WHITE);

        fuente.draw(
            juego.batch,
            cliente.getNombre() + ":",
            120, 250
        );

        fuente.draw(
            juego.batch,
            nodo.getTextoPersonaje(),
            120, 210
        );

        float posicionY = 155;

        for (int i = 0; i < nodo.getOpciones().size(); i++) {

            OpcionDialogo opcion = nodo.getOpciones().get(i);

            fuente.draw(
                juego.batch,
                (i + 1) + ". " + opcion.getTextoOpcion(),
                140, posicionY
            );

            posicionY -= 55;
        }

        juego.batch.end();
    }

    private void dibujarRespuestaEntrega() {

        shapeRenderer.setProjectionMatrix(camara.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(new Color(0, 0, 0, 0.85f));
        shapeRenderer.rect(80, 40, 1120, 250);

        shapeRenderer.end();

        juego.batch.begin();

        fuente.setColor(Color.WHITE);

        if (respuestaDelSistema) {
            fuente.draw(juego.batch, "SISTEMA:", 120, 250);
        } else {
            fuente.draw(
                juego.batch,
                cliente.getNombre() + ":",
                120, 250
            );
        }

        fuente.draw(
            juego.batch,
            textoRespuestaEntrega,
            120, 210
        );

        juego.batch.end();
    }

    private void dibujarBarraCoccionHUD() {

        if (cocinaManager.getEstadoSalchicha() ==
            ManejadorCocina.EstadoSalchicha.VACIO) {
            return;
        }

        shapeRenderer.setProjectionMatrix(camara.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        float barraAncho = 180f;
        float barraX = 20f;
        float barraY = 640f;

        shapeRenderer.setColor(0.2f, 0.2f, 0.2f, 1f);
        shapeRenderer.rect(barraX, barraY, barraAncho, 16);

        float progreso = Math.min(
            1.0f,
            cocinaManager.getTiempoCoccion() /
                cocinaManager.getTiempoQuemado()
        );

        if (cocinaManager.getEstadoSalchicha() ==
            ManejadorCocina.EstadoSalchicha.COCINANDO) {

            shapeRenderer.setColor(1f, 0.8f, 0.2f, 1f);

        } else if (cocinaManager.getEstadoSalchicha() ==
            ManejadorCocina.EstadoSalchicha.LISTO) {

            shapeRenderer.setColor(0.2f, 0.8f, 0.2f, 1f);

        } else {

            shapeRenderer.setColor(0.8f, 0.2f, 0.2f, 1f);
        }

        shapeRenderer.rect(
            barraX + 2,
            barraY + 2,
            (barraAncho - 4) * progreso,
            12
        );

        shapeRenderer.end();
    }

    private void manejarClickDialogo(Vector2 posicion) {

        float x = posicion.x;
        float y = posicion.y;

        NodoDialogo nodo = cliente.getDialogo().getNodoActual();

        float posicionY = 155;

        for (int i = 0; i < nodo.getOpciones().size(); i++) {

            if (x >= 120 && x <= 1150 &&
                y >= posicionY - 35 &&
                y <= posicionY + 15) {

                if (cliente instanceof Steven &&
                    nodo.getId() == 1 && i == 0) {

                    cliente.agregarProductoAlPedido(
                        new Producto("Coca-Cola", 100.0, false)
                    );
                }

                cliente.getDialogo().seleccionarOpcion(i);
                return;
            }

            posicionY -= 55;
        }
    }

    private void dibujarCierreDia() {

        shapeRenderer.setProjectionMatrix(camara.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(0, 0, 0, 0.85f);
        shapeRenderer.rect(80, 40, 1120, 250);

        shapeRenderer.end();

        juego.batch.begin();

        fuente.setColor(Color.WHITE);

        fuente.draw(
            juego.batch,
            "Vos:",
            120, 250
        );

        fuente.draw(
            juego.batch,
            "Bueno, ya voy a cerrar por hoy. Fue un día bastante largo.",
            120, 210
        );

        fuente.draw(
            juego.batch,
            "Presioná ESPACIO para continuar.",
            120, 100
        );

        juego.batch.end();
    }

    private void dibujarImagenFinal() {

        juego.batch.begin();

        juego.batch.draw(
            imagenFinalDia,
            0, 0,
            ANCHO_VIRTUAL, ALTO_VIRTUAL
        );

        juego.batch.end();
    }

    private void dibujarTransicion(float alpha) {

        Gdx.gl.glEnable(GL20.GL_BLEND);

        shapeRenderer.setProjectionMatrix(camara.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(0, 0, 0, alpha);
        shapeRenderer.rect(
            0, 0,
            ANCHO_VIRTUAL, ALTO_VIRTUAL
        );

        shapeRenderer.end();

        Gdx.gl.glDisable(GL20.GL_BLEND);
    }

    @Override
    public void resize(int width, int height) {
        vista.update(width, height, true);
    }

    @Override
    public void show() {
        transicionando = false;
        tiempoTransicion = 0;
        Gdx.input.setInputProcessor(entrada);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {

        if (fondoCantina != null) fondoCantina.dispose();
        if (cliente != null) cliente.dispose();
        if (mostrador != null) mostrador.dispose();
        if (texturaCoca != null) texturaCoca.dispose();
        if (imagenFinalDia != null) imagenFinalDia.dispose();
        if (sonidoVenta != null) sonidoVenta.dispose();
        if (shapeRenderer != null) shapeRenderer.dispose();
        if (fuente != null) fuente.dispose();
    }
}

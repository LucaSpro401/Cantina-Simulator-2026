package principal;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import utilidades.ManejadorEntrada;

public class ComputadoraPantalla implements Screen {

    private Main juego;
    private JuegoPantalla pantallaAnterior;

    private OrthographicCamera camara;
    private Viewport vista;
    private ManejadorEntrada entrada;

    private Texture fondoComputadora;
    private ShapeRenderer shapeRenderer;
    private BitmapFont fuente;

    private static final float ANCHO = 1280;
    private static final float ALTO = 720;

    private static final int CANTIDAD_PANCHOS = 5;
    private static final double COSTO_PANCHOS = 250.0;

    private boolean mostrandoMensaje = false;
    private String mensaje = "";

    public ComputadoraPantalla(
        Main juego,
        JuegoPantalla pantallaAnterior
    ) {
        this.juego = juego;
        this.pantallaAnterior = pantallaAnterior;

        camara = new OrthographicCamera();

        vista = new FitViewport(ANCHO, ALTO, camara);
        vista.apply(true);

        entrada = new ManejadorEntrada(vista);

        fondoComputadora = new Texture(
            Gdx.files.internal("MENUS/COMPUTADORA.jpg")
        );

        shapeRenderer = new ShapeRenderer();

        fuente = new BitmapFont();
        fuente.getData().setScale(1.7f);
    }

    @Override
    public void render(float delta) {

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (entrada.presionoIzquierda()) {
            juego.setScreen(pantallaAnterior);
            return;
        }

        if (entrada.hayClick()) {
            manejarClick(entrada.getUltimoClick());
        }

        camara.update();

        juego.batch.setProjectionMatrix(camara.combined);
        juego.batch.begin();

        juego.batch.draw(
            fondoComputadora,
            0, 0,
            ANCHO, ALTO
        );

        juego.batch.end();

        dibujarBotonStock();
        dibujarInformacion();

    }

    private void manejarClick(Vector2 posicion) {

        float x = posicion.x;
        float y = posicion.y;

        // Zona del botón COMPRAR STOCK.
        if (x >= 400 && x <= 880 &&
            y >= 250 && y <= 400) {

            if (juego.jugador.getDinero() >= COSTO_PANCHOS) {

                juego.jugador.reponerStock(
                    CANTIDAD_PANCHOS,
                    COSTO_PANCHOS
                );

                mostrandoMensaje = true;
                mensaje = "Compraste 5 panchos por $250.";

            } else {

                mostrandoMensaje = true;
                mensaje = "No tenés dinero suficiente.";
            }
        }
    }

    private void dibujarBotonStock() {

        shapeRenderer.setProjectionMatrix(camara.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(0.15f, 0.45f, 0.2f, 1f);

        shapeRenderer.rect(
            400, 250,
            480, 150
        );

        shapeRenderer.end();

        juego.batch.begin();

        fuente.setColor(Color.WHITE);

        fuente.draw(
            juego.batch,
            "COMPRAR STOCK",
            510, 340
        );

        fuente.draw(
            juego.batch,
            "5 PANCHOS - $250",
            510, 290
        );

        juego.batch.end();
    }

    private void dibujarInformacion() {

        juego.batch.begin();

        fuente.setColor(Color.WHITE);

        fuente.draw(
            juego.batch,
            "Dinero disponible: $" +
                (int) juego.jugador.getDinero(),
            30, 680
        );

        fuente.draw(
            juego.batch,
            "Stock de panchos: " +
                juego.jugador.getStockPanchos(),
            30, 640
        );

        fuente.draw(
            juego.batch,
            "[IZQ] Volver a la cantina",
            30, 50
        );

        if (mostrandoMensaje) {
            fuente.draw(
                juego.batch,
                mensaje,
                400, 200
            );
        }

        juego.batch.end();
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(entrada);
    }

    @Override
    public void resize(int width, int height) {
        vista.update(width, height, true);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {

        if (fondoComputadora != null) {
            fondoComputadora.dispose();
        }

        if (shapeRenderer != null) {
            shapeRenderer.dispose();
        }

        if (fuente != null) {
            fuente.dispose();
        }
    }
}

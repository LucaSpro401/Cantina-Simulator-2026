package principal;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import utilidades.ManejadorEntrada;

public class AjustesPantalla implements Screen {

    private final Main juego;
    private OrthographicCamera camara;
    private Viewport vista;
    private Texture ajustesImagen;
    private ManejadorEntrada entrada;

    private static int volumen = 100;
    private static boolean pantallaCompleta = false;

    private static final float ANCHO_VIRTUAL = 1280;
    private static final float ALTO_VIRTUAL = 720;

    public AjustesPantalla(Main juego) {
        this.juego = juego;

        camara = new OrthographicCamera();
        vista = new FitViewport(ANCHO_VIRTUAL, ALTO_VIRTUAL, camara);
        vista.apply(true);

        ajustesImagen = new Texture(Gdx.files.internal("MENUS/ajustess.jpg"));
        entrada = new ManejadorEntrada(vista);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camara.update();
        juego.batch.setProjectionMatrix(camara.combined);

        juego.batch.begin();
        juego.batch.draw(ajustesImagen, 0, 0, ANCHO_VIRTUAL, ALTO_VIRTUAL);
        juego.batch.end();

        if (entrada.hayClick()) {
            Vector2 pos = entrada.getUltimoClick();
            float x = pos.x;
            float y = pos.y;

            if (x >= 603 && x <= 646 && y >= 273 && y <= 309) {
                if (volumen > 0) volumen -= 10;
                juego.setVolumenPorcentaje(volumen);
            }

            if (x >= 707 && x <= 748 && y >= 274 && y <= 309) {
                if (volumen < 100) volumen += 10;
                juego.setVolumenPorcentaje(volumen);
            }

            if (x >= 602 && x <= 753 && y >= 140 && y <= 235) {
                if (pantallaCompleta) {
                    Gdx.graphics.setWindowedMode(1280, 720);
                    pantallaCompleta = false;
                } else {
                    Gdx.graphics.setFullscreenMode(Gdx.graphics.getDisplayMode());
                    pantallaCompleta = true;
                }
                vista.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
            }

            if (x >= 601 && x <= 750 && y >= 14 && y <= 114) {
                juego.setScreen(new MenuPantalla(juego));
            }
        }
    }

    @Override
    public void resize(int width, int height) {
        vista.update(width, height, true);
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(entrada);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        if (ajustesImagen != null) ajustesImagen.dispose();
    }
}

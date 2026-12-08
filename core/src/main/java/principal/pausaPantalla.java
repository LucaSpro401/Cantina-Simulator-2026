package principal;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import utilidades.manejadorEntrada;

public class pausaPantalla implements Screen {

    private final Main juego;
    private final Screen pantallaAnterior;
    private OrthographicCamera camara;
    private Viewport vista;
    private ShapeRenderer shapeRenderer;
    private BitmapFont fuente;
    private manejadorEntrada entrada;

    private static final float ANCHO_VIRTUAL = 1280;
    private static final float ALTO_VIRTUAL = 720;

    public pausaPantalla(Main juego, Screen pantallaAnterior) {
        this.juego = juego;
        this.pantallaAnterior = pantallaAnterior;

        camara = new OrthographicCamera();
        vista = new FitViewport(ANCHO_VIRTUAL, ALTO_VIRTUAL, camara);
        vista.apply(true);

        shapeRenderer = new ShapeRenderer();
        fuente = new BitmapFont();
        fuente.getData().setScale(2f);

        entrada = new manejadorEntrada(vista);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.12f, 0.12f, 0.15f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (entrada.hayClick()) {
            Vector2 pos = entrada.getUltimoClick();
            float x = pos.x;
            float y = pos.y;

            // Botón Reanudar
            if (x >= 440 && x <= 840 && y >= 320 && y <= 390) {
                juego.setScreen(pantallaAnterior);
                return;
            }

            // Botón Volver al Menú
            if (x >= 440 && x <= 840 && y >= 210 && y <= 280) {
                juego.setScreen(new MenuPantalla(juego));
                return;
            }
        }

        camara.update();

        shapeRenderer.setProjectionMatrix(camara.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0.2f, 0.55f, 0.2f, 1f);
        shapeRenderer.rect(440, 320, 400, 70);
        shapeRenderer.setColor(0.6f, 0.2f, 0.2f, 1f);
        shapeRenderer.rect(440, 210, 400, 70);
        shapeRenderer.end();

        juego.batch.setProjectionMatrix(camara.combined);
        juego.batch.begin();
        fuente.setColor(Color.WHITE);
        fuente.draw(juego.batch, "PAUSA", 590, 520);
        fuente.draw(juego.batch, "REANUDAR", 560, 365);
        fuente.draw(juego.batch, "MENU PRINCIPAL", 515, 255);
        juego.batch.end();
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
        shapeRenderer.dispose();
        fuente.dispose();
    }
}

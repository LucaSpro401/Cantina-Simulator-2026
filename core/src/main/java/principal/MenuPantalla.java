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

public class MenuPantalla implements Screen {

    private final Main juego;
    private OrthographicCamera camara;
    private Viewport vista;
    private Texture menuImagen;
    private ManejadorEntrada entrada;

    private static final float ANCHO_VIRTUAL = 1280;
    private static final float ALTO_VIRTUAL = 720;

    public MenuPantalla(Main juego) {
        this.juego = juego;

        camara = new OrthographicCamera();
        vista = new FitViewport(ANCHO_VIRTUAL, ALTO_VIRTUAL, camara);
        vista.apply(true);

        menuImagen = new Texture(Gdx.files.internal("MENUS/MENU.jpg"));
        entrada = new ManejadorEntrada(vista);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camara.update();
        juego.batch.setProjectionMatrix(camara.combined);

        juego.batch.begin();
        juego.batch.draw(menuImagen, 0, 0, ANCHO_VIRTUAL, ALTO_VIRTUAL);
        juego.batch.end();

        if (entrada.hayClick()) {
            Vector2 pos = entrada.getUltimoClick();
            float x = pos.x;
            float y = pos.y;

            if (x >= 558 && x <= 777 && y >= 358 && y <= 398) {
                juego.jugador = new entidades.Jugador("Jugador", 1000);
                juego.setScreen(new DiaPantalla(juego));
            }

            if (x >= 560 && x <= 776 && y >= 296 && y <= 334) {
                juego.setScreen(new AjustesPantalla(juego));
            }

            if (x >= 557 && x <= 779 && y >= 234 && y <= 276) {
                Gdx.app.exit();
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
        if (menuImagen != null) menuImagen.dispose();
    }
}

package principal;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.ScreenAdapter;

public class PerderHambrePantalla extends ScreenAdapter {

    private Main juego;

    private SpriteBatch batch;
    private Texture imagenPerder;

    private OrthographicCamera camara;
    private FitViewport viewport;

    public PerderHambrePantalla(Main juego) {
        this.juego = juego;

        batch = new SpriteBatch();

        camara = new OrthographicCamera();
        viewport = new FitViewport(1280, 720, camara);
        viewport.apply();

        camara.position.set(640, 360, 0);
        camara.update();

        imagenPerder = new Texture(Gdx.files.internal("MENUS/PERDER_HAMBRE.jpeg"));
    }

    @Override
    public void render(float delta) {

        ScreenUtils.clear(0, 0, 0, 1);

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            dispose();
            juego.setScreen(new MenuPantalla(juego));
            return;
        }

        viewport.apply();
        batch.setProjectionMatrix(camara.combined);

        batch.begin();

        batch.draw(imagenPerder, 0, 0, 1280, 720);

        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
    }

    @Override
    public void dispose() {
        batch.dispose();
        imagenPerder.dispose();
    }
}

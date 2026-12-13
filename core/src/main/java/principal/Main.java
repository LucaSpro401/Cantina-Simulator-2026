package principal;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import entidades.Jugador;

public class Main extends Game {

    public SpriteBatch batch;
    public Music musicaFondo;
    public float volumen = 1.0f;

    public Jugador jugador;

    @Override
    public void create() {
        batch = new SpriteBatch();

        musicaFondo = Gdx.audio.newMusic(Gdx.files.internal("SONIDOS/musica.mp3"));
        musicaFondo.setLooping(true);
        musicaFondo.setVolume(volumen);
        musicaFondo.play();

        System.out.println("JUEGO INICIADO");
        this.setScreen(new MenuPantalla(this));
    }

    public void setVolumenPorcentaje(int porcentaje) {
        volumen = porcentaje / 100f;

        if (musicaFondo != null) {
            musicaFondo.setVolume(volumen);
        }
    }

    @Override
    public void render() {
        super.render();
    }

    @Override
    public void dispose() {
        if (batch != null) batch.dispose();
        if (musicaFondo != null) musicaFondo.dispose();
        if (getScreen() != null) getScreen().dispose();
    }
}

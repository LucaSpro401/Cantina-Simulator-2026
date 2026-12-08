package utilidades;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;

public class manejadorEntrada extends InputAdapter {

    private Viewport vista;
    private boolean clickPendiente = false;
    private Vector2 ultimoClick = new Vector2();

    private boolean teclaDerecha = false;
    private boolean teclaIzquierda = false;
    private boolean teclaEspacio = false;
    private boolean teclaEscape = false;

    public manejadorEntrada(Viewport vista) {
        this.vista = vista;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        ultimoClick.set(screenX, screenY);
        vista.unproject(ultimoClick);
        clickPendiente = true;
        return true;
    }

    @Override
    public boolean keyDown(int keycode) {
        if (keycode == Input.Keys.RIGHT) teclaDerecha = true;
        if (keycode == Input.Keys.LEFT) teclaIzquierda = true;
        if (keycode == Input.Keys.SPACE) teclaEspacio = true;
        if (keycode == Input.Keys.ESCAPE) teclaEscape = true;
        return true;
    }

    public boolean hayClick() {
        if (clickPendiente) {
            clickPendiente = false;
            return true;
        }
        return false;
    }

    public Vector2 getUltimoClick() {
        return ultimoClick;
    }

    public boolean presionoDerecha() {
        if (teclaDerecha) {
            teclaDerecha = false;
            return true;
        }
        return false;
    }

    public boolean presionoIzquierda() {
        if (teclaIzquierda) {
            teclaIzquierda = false;
            return true;
        }
        return false;
    }

    public boolean presionoEspacio() {
        if (teclaEspacio) {
            teclaEspacio = false;
            return true;
        }
        return false;
    }

    public boolean presionoEscape() {
        if (teclaEscape) {
            teclaEscape = false;
            return true;
        }
        return false;
    }
}

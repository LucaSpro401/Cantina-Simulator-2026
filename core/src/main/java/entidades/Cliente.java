package entidades;

import com.badlogic.gdx.graphics.Texture;
import dialogos.ArbolDialogo;
import java.util.ArrayList;
import java.util.List;

public abstract class Cliente {
    protected String nombre;
    protected Texture textura;
    protected List<Producto> pedido;
    protected ArbolDialogo dialogo;

    public Cliente(String nombre, String rutaTextura) {
        this.nombre = nombre;
        this.textura = new Texture(rutaTextura);
        this.pedido = new ArrayList<>();
        this.dialogo = new ArbolDialogo();

        generarPedidoAleatorio();
        configurarDialogos();
    }

    protected void generarPedidoAleatorio() {
        Producto pancho = new Producto("Pancho", 150.0, true);
        Producto coca = new Producto("Coca-Cola", 100.0, false);

        int tipoPedido = (int) (Math.random() * 3);

        switch (tipoPedido) {
            case 0:
                pedido.add(pancho);
                break;
            case 1:
                pedido.add(coca);
                break;
            case 2:
                pedido.add(pancho);
                pedido.add(coca);
                break;
        }
    }

    public boolean tieneProductoPendiente(String nombreProducto) {
        for (Producto producto : pedido) {
            if (producto.getNombre().equals(nombreProducto)) {
                return true;
            }
        }
        return false;
    }

    public Producto buscarProducto(String nombreProducto) {
        for (Producto producto : pedido) {
            if (producto.getNombre().equals(nombreProducto)) {
                return producto;
            }
        }
        return null;
    }

    public void completarProducto(String nombreProducto) {
        Producto producto = buscarProducto(nombreProducto);

        if (producto != null) {
            pedido.remove(producto);
        }
    }

    public boolean pedidoCompleto() {
        return pedido.isEmpty();
    }

    public void agregarProductoAlPedido(Producto producto) {
        if (!tieneProductoPendiente(producto.getNombre())) {
            pedido.add(producto);
        }
    }

    protected abstract void configurarDialogos();

    public String getNombre() { return nombre; }
    public Texture getTextura() { return textura; }
    public List<Producto> getPedido() { return pedido; }
    public ArbolDialogo getDialogo() { return dialogo; }

    public void dispose() {
        if (textura != null) {
            textura.dispose();
        }
    }
}

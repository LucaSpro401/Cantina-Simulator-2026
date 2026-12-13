package entidades;

import dialogos.NodoDialogo;

public class Eshak extends Cliente {

    public Eshak() {
        super("Eshak", "PERSONAJES/ESHAK.png");

        pedido.clear();
        pedido.add(new Producto("Pancho", 150.0, true));
    }

    @Override
    protected void configurarDialogos() {

        NodoDialogo inicio = new NodoDialogo(
            1,
            "Hola, quiero un pancho y rapido porque el LoL me llama."
        );

        inicio.agregarOpcion("Pancho marchando.", 2);
        inicio.agregarOpcion("Bueno, bueno, no me apures, voy a mi ritmo.", 3);

        NodoDialogo respuestaRapida = new NodoDialogo(
            2,
            "Dale, quiero irme a mi casa a jugar."
        );
        respuestaRapida.agregarOpcion("Continuar.", 4);

        NodoDialogo respuestaTranquila = new NodoDialogo(
            3,
            "Estoy apurado, que sea rapido."
        );
        respuestaTranquila.agregarOpcion("Continuar.", 4);

        NodoDialogo cuentaExamen = new NodoDialogo(
            4,
            "Vengo de rendir Redes y me turbo mando a pastar."
        );

        cuentaExamen.agregarOpcion(
            "Uh, que bajon, pero bueno tranqui que la podes recuperar.",
            5
        );

        cuentaExamen.agregarOpcion(
            "Eso pasa por no estudiar.",
            6
        );

        NodoDialogo respuestaComprensiva = new NodoDialogo(
            5,
            "Si bueno, ya vere."
        );

        NodoDialogo respuestaDura = new NodoDialogo(
            6,
            "Si que estudie, pasa que no dormi nada."
        );

        dialogo.agregarNodo(inicio);
        dialogo.agregarNodo(respuestaRapida);
        dialogo.agregarNodo(respuestaTranquila);
        dialogo.agregarNodo(cuentaExamen);
        dialogo.agregarNodo(respuestaComprensiva);
        dialogo.agregarNodo(respuestaDura);
    }
}

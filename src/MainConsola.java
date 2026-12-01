import controlador.Controlador;
import modelo.Jugador;
import modelo.Mesa;
import vista.VistaConsola;

import java.util.ArrayList;
import java.util.List;

public class MainConsola {

    public static void main(String[] args) {

        List<String> nombreJugadores = new ArrayList<>();

        nombreJugadores.add("Jugador1");
        nombreJugadores.add("Jugador2");
        nombreJugadores.add("Jugador3");

        Mesa mesa = new Mesa(nombreJugadores);
        Controlador controlador = new Controlador(mesa);

        VistaConsola vista1 = new VistaConsola("Jugador1", controlador);
        VistaConsola vista2 = new VistaConsola("Jugador2", controlador);
        VistaConsola vista3 = new VistaConsola("Jugador3", controlador);

        controlador.agregarVista(vista1);
        controlador.agregarVista(vista2);
        controlador.agregarVista(vista3);

        controlador.iniciarJuego();
    }
}

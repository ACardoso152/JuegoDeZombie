package vista;

import modelo.Carta;
import modelo.Jugador;

import java.util.List;

public interface IVista {

    void mostrarInicioJuego(int cantidadJugadores);
    void mostrarCartaRobada(String nombreJugador, String nombreVictima, Carta cartaRobada);
    void mostrarParejaDescartada(String nombreJugador, List<Carta> descartadas);
    void mostrarTurnoActual(String nombreJugadorActual, String nombreVictimaActual);
    void mostrarFinJuego(String nombrePerdedor);
    void mostrarCartas(List<Carta> cartas);
    void mostrarCartasOcultas(int Cantidad);
    void pedirJugada();
    void jugadorSeSalvo(String salvado);
    String getNombreJugadorPropietario();
}

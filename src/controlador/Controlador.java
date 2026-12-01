package controlador;

import modelo.*;
import vista.IVista;

import java.util.ArrayList;
import java.util.List;

public class Controlador implements IObservador {
    private Mesa mesa;
    private List<IVista> vistas = new ArrayList<>();
    private List<String> nombreJugadores = new ArrayList<>();

    public Controlador(Mesa mesa) {
        this.mesa = mesa;
        this.mesa.agregarObservador(this);
    }

    public void recibirNombreJugador(String nombre){
        nombreJugadores.add(nombre);
    }

    public void agregarVista(IVista vista) {
        vistas.add(vista);
    }

    public void iniciarJuego(){
        this.mesa.prepararJuego();
    }

    public void seleccionarCarta(int indiceCarta){
        mesa.jugarTurno(indiceCarta);
    }

    @Override
    public void actualizar(IObservable observable, Evento evento) {
        switch (evento) {
            case INICIO_JUEGO:
                for (IVista v : vistas) v.mostrarInicioJuego(mesa.getNumeroJugadores());
                break;
            case CARTA_ROBADA:
                for (IVista v : vistas) v.mostrarCartaRobada(mesa.getNombreJugador(), mesa.getUltimaVictimaNombre(), mesa.getUltimaCartaRobada());
                break;
            case PAREJA_DESCARTADA:
                for (IVista v : vistas) v.mostrarParejaDescartada(mesa.getNombreUltimoJugadorDescarte(),mesa.getUltimasCartasDescartadas());
                break;
            case CAMBIO_TURNO:
                String actual = mesa.getNombreJugador();;
                String victima = mesa.getNombreVictima();

                for (IVista v : vistas) {
                    v.mostrarTurnoActual(mesa.getNombreJugador(), mesa.getNombreVictima());
                }
                for (IVista v : vistas){
                    if (v.getNombreJugadorPropietario().equals(mesa.getNombreJugador())) {
                        v.pedirJugada();
                        break;
                    }
                }

                break;
            case JUGADOR_SE_SALVO:
                for (IVista v : vistas) {
                    v.jugadorSeSalvo(mesa.getNombreJugadorSalvado());
                }
                break;
            case FIN_JUEGO:
                for (IVista v : vistas) v.mostrarFinJuego(mesa.getNombrePerdedor());
                break;
        }
    }

    public List<Carta> getCartasDe(String nombreJugador){
        return mesa.getCartasDe(nombreJugador);
    }

    public int getCantidadDeCartasDeVictima(){
        return mesa.getCartasDe(mesa.getNombreVictima()).size();
    }
}
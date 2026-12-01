package vista;

import controlador.Controlador;
import modelo.Carta;

import java.util.List;
import java.util.Scanner;

public class VistaConsola implements IVista{
    private String nombreJugadorPropietario;
    private Controlador controlador;
    private Scanner scanner = new Scanner(System.in);

    public VistaConsola(String nombreJugadorPropietario, Controlador controlador) {
        this.nombreJugadorPropietario = nombreJugadorPropietario;
        this.controlador = controlador;
    }

    @Override
    public void mostrarInicioJuego(int cantidadJugadores) {
        System.out.println("INICIO DE LA PARTIDA");
        System.out.println("Cantidad de jugadores:" + cantidadJugadores);
    }

    @Override
    public void mostrarCartaRobada(String nombreJugador, String nombreVictima, Carta cartaRobada) {
        if (this.nombreJugadorPropietario.equals(nombreJugador)) {
            System.out.println(nombreJugador + " le robaste el " + cartaRobada + " a " + nombreVictima);

        }else{
            System.out.println(nombreJugador + " le robó a " + nombreVictima);
        }
    }

    @Override
    public void mostrarParejaDescartada(String nombreJugador, List<Carta> descartadas) {
        System.out.println("--------------");
        System.out.println("El jugador: " + nombreJugador + " descarto: ");
        mostrarCartas(descartadas);
    }

    @Override
    public void mostrarTurnoActual(String nombreJugadorActual, String nombreVictimaActual) {

        if (this.nombreJugadorPropietario.equals(nombreJugadorActual)){
            System.out.println("--------------");
            System.out.println("¡Es tu turno, " + nombreJugadorPropietario + "!" );

            // Se piden las cartas al controlador y se muestran
            List<Carta> misCartas = controlador.getCartasDe(nombreJugadorPropietario);
            System.out.println("Tus cartas actuales: ");
            mostrarCartas(misCartas);

            //Se piden las cartas de la victima
            List<Carta> susCartas = controlador.getCartasDe(nombreVictimaActual);
            System.out.println("Las cartas de tu oponente " + nombreVictimaActual + ": ");
            mostrarCartasOcultas(susCartas.size());
        }else {
            System.out.println("Es el turno de " + nombreJugadorActual + ". Esperando su jugada...");
        }
    }

    public void pedirJugada(){
        int cantidadCartasVictima = controlador.getCantidadDeCartasDeVictima();
        int opcion = -1;
        boolean entradaValida = false;

        while (!entradaValida) {
            System.out.println("Debes robar una carta de tu rival, ingresa el numero de indice: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                if (opcion >= 0 && opcion < cantidadCartasVictima) {
                    entradaValida = true;
                }else {
                    System.out.println("Indice fuera de rango. Por favor ingresá un número entre 0 y " + (cantidadCartasVictima - 1) + ".");
                }
            } else {
                System.out.println("Entrada inválida. Por favor ingresá un número entero.");
                scanner.nextLine();
            }
        }
        controlador.seleccionarCarta(opcion);
    }

    @Override
    public void jugadorSeSalvo(String salvado) {
        if (this.nombreJugadorPropietario.equals(salvado)) {
            System.out.println(nombreJugadorPropietario + " FELICIDADES YA TE SALVASTE");
        }else{
            System.out.println(salvado + " YA SE SALVÓ");

        }
    }

    @Override
    public String getNombreJugadorPropietario() {
        return nombreJugadorPropietario;
    }

    @Override
    public void mostrarFinJuego(String nombrePerdedor) {
        System.out.println("FIN DE LA PARTIDA");
        if (this.nombreJugadorPropietario.equals(nombrePerdedor)) {
            System.out.println(nombrePerdedor + " perdiste :( ");
        }else{
            System.out.println(nombreJugadorPropietario + " FELICIDADES GANASTE");
            System.out.println(nombrePerdedor + " es el perdedor");
        }
    }

    @Override
    //Metodo auxiliar para mostrar las cartas
    public void mostrarCartas(List<Carta> cartas){
        for (int i = 0; i < cartas.size(); i++) {
            Carta c = cartas.get(i);
            System.out.println(" [" + i + "] " + c); //llama a c.toString()
        }
        System.out.println();
    }

    @Override
    //Metodo auxiliar para mostrar las cartas boca abajo
    public void mostrarCartasOcultas(int cantidad){
        for (int i = 0; i < cantidad; i++) {
            System.out.print(" [" + i + "] X |");
        }
        System.out.println();
    }
}

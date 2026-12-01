package modelo;

import java.util.ArrayList;
import java.util.List;

public class Mesa implements IObservable {
    private List<IObservador> observadores = new ArrayList<>();
    private Mazo mazo;
    private List<Jugador> jugadores = new ArrayList<>();
    private  int turnoActual;
    private Carta ultimaCartaRobada = null;
    private Jugador ultimoJugadorDescarte;
    private List<Carta> ultimasCartasDescartadas = new ArrayList<>();
    private String ultimaVictimaNombre;
    private String jugadorSalvado;



    public Mesa(List<String> nombreJugadores) {
        mazo = new Mazo();

        for (String n : nombreJugadores){
            Jugador j = new Jugador(n);
            jugadores.add(j);
        }

        turnoActual=0;
    }

    public void prepararJuego(){
        //Reparte las cartas
        while (!mazo.esVacio()){
            for (Jugador j : jugadores){
                if (mazo.esVacio()){
                    break;
                }
                j.recibirCarta(mazo.sacarSuperior());
            }
        }
        notificarCambio(Evento.INICIO_JUEGO);

        //Todos los jugadores descartan parejas
        for (Jugador j : jugadores){
            procesarDescarte(j);
        }
        notificarCambio(Evento.CAMBIO_TURNO);
    }

    public void jugarTurno(int iCartaElegida) {
        Jugador jugadorActual = jugadores.get(turnoActual);
        Jugador jugadorVictima = jugadores.get(obtenerIndiceVictima());

        this.ultimaVictimaNombre = jugadorVictima.getNombre();
        //Le roba la carta y la guarda para mostrarla
        Carta robada = jugadorVictima.darCartaEn(iCartaElegida);
        jugadorActual.recibirCarta(robada);
        this.ultimaCartaRobada = robada;
        notificarCambio(Evento.CARTA_ROBADA);

        //Verificamos si la victima se salvo
        if (!jugadorVictima.tieneCartas()) {
            jugadorSalvado = jugadorVictima.getNombre();
            notificarCambio(Evento.JUGADOR_SE_SALVO);
        }

        //Descarta parejas
        procesarDescarte(jugadorActual);

        //Verificamos si el jugador se salvo
        if (!jugadorActual.tieneCartas()) {
            jugadorSalvado = jugadorActual.getNombre();
            notificarCambio(Evento.JUGADOR_SE_SALVO);
        }

        //Consulta si es el fin del juego
        if (esFinJuego()) {
            notificarCambio(Evento.FIN_JUEGO);
        } else {
            //Pasa al siguente turno
            turnoActual = obtenerSiguienteTurno();
            notificarCambio(Evento.CAMBIO_TURNO);
        }
    }

    public boolean esFinJuego(){
        int sum = 0;
        //Busca cuantos tienen cartas
        for (Jugador j : jugadores){
            if (j.tieneCartas()) sum++;
        }
        //Si es solo uno, es el fin del juego, hay ganador
        return sum <= 1;
    }

    public Jugador obtenerPerdedor(){
        //Si es fin deel juego, busca quien se quedo con cartas
        if (esFinJuego()){
            for (Jugador j : jugadores){
                if (j.tieneCartas()) return j;
            }
        }
        //Si no, devuelve null
        return null;
    }


    private int obtenerSiguienteTurno(){
        int siguiente = (turnoActual + 1) % jugadores.size();

        while (!jugadores.get(siguiente).tieneCartas() && !esFinJuego()){
            siguiente = (siguiente + 1) % jugadores.size();
        }
        return siguiente;
    }


    private int obtenerIndiceVictima() {
        int total = jugadores.size();

        //Se prueba candidato por candidato dando como máximo 1 vuelta a la mesa

        for (int i = 1; i < total; i++){
            //Calculo para obtener el anterior
            int candidato = (turnoActual - i + total) % total;

            //La victima debe ser un rival que tenga cartas
            if (candidato != turnoActual && jugadores.get(candidato).tieneCartas()) {
                return candidato;
            }
        }
        //Si nadie tiene cartas para robar
        return -1;
    }



    @Override
    public void agregarObservador(IObservador observador) {
        //Evita que se lance un NullPointerException o que una misma vista see dibuje dos veces por el mismo evento
        if (observador != null && !observadores.contains(observador)){
            observadores.add(observador);
        }
    }

    @Override
    public void notificarCambio(Evento evento) {
        //Es mejor iterar sobre una copia por si se cierra una vista
        for (IObservador o : new ArrayList<>(observadores)){
            o.actualizar(this,evento);
        }
    }

    private void procesarDescarte(Jugador j){
        //Intenta descartar y guardarlas
        List<Carta> descartadas = j.descartarParejas();
        //Si se descartaron:
        if (!descartadas.isEmpty()){
            this.ultimoJugadorDescarte = j;
            this.ultimasCartasDescartadas = descartadas;
            notificarCambio(Evento.PAREJA_DESCARTADA);
        }
    }

    public int getNumeroJugadores(){
        return jugadores.size();
    }

    public String getNombreJugador(){
        return jugadores.get(turnoActual).getNombre();
    }

    public String getNombreVictima() {
        if (obtenerIndiceVictima() != -1){
            return jugadores.get(obtenerIndiceVictima()).getNombre();
        }else {
            return "Nadie (sin cartas)";
        }

    }

    public String getNombrePerdedor(){
            if (obtenerPerdedor().getNombre() == null){
                return "Nadie";
            }
        return obtenerPerdedor().getNombre();
    }

    public Carta getUltimaCartaRobada() {
        return ultimaCartaRobada;
    }

    public String getNombreUltimoJugadorDescarte() {
        return ultimoJugadorDescarte.getNombre();
    }

    public List<Carta> getUltimasCartasDescartadas() {
        return ultimasCartasDescartadas;
    }

    public List<Carta> getCartasDe(String nombreJugador){
        for (Jugador j : jugadores){
            if (j.getNombre().equals(nombreJugador)){
                return j.getCartas();
            }
        }
        //Si no encuentra retorna la lista vacia
        return new ArrayList<>();
    }

    public String getNombreJugadorSalvado(){
        return jugadorSalvado;
    }

    public String getUltimaVictimaNombre(){
        return ultimaVictimaNombre;
    }
}

package modelo;

import java.util.ArrayList;
import java.util.List;

public class Jugador {
    private String nombre;
    private Mano mano = new Mano();

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public void recibirCarta(Carta carta){
        mano.agregarCarta(carta);
    }

    public Carta darCartaEn(int i){
        return mano.sacarPorIndice(i);
    }

    public List<Carta> descartarParejas(){
        return mano.descartarParejas();
    }

    public boolean tieneCartas(){
        return (!mano.esVacio());
    }

    public void mezclarMano(){
        mano.mezclar();
    }

    public String getNombre() {
        return nombre;
    }

    public List<Carta> getCartas(){
        return mano.getCartas();
    }

}

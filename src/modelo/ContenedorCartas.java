package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class ContenedorCartas {
    protected List<Carta> cartas = new ArrayList<>();


    public void agregarCarta(Carta carta){
        cartas.add(carta);
    }

    public void mezclar(){
        Collections.shuffle(cartas);
    }

    public boolean esVacio(){
        return cartas.isEmpty();
    }

    public int cantidad(){
        return cartas.size();
    }

    protected Carta obtener(int i){
        return  cartas.get(i);
    }

    protected Carta remover(int i){
        return cartas.remove(i);
    }

}

package modelo;

import java.util.ArrayList;
import java.util.List;

public class Mano extends ContenedorCartas{

    public Carta sacarPorIndice(int i){
        return this.remover(i);
    }

    public List<Carta>  descartarParejas() {
        //Las que van formando parejas
        List<Carta> descartadas = new ArrayList<>();
        //Si una carta forma pareja marcamos su posición como true
        // para que no vuelva a ser emparejada con otra carta en la misma pasada**
        boolean[] marcadas = new boolean[cartas.size()];

        //selecciona la carta que va a buscar pareja
        for (int i = 0; i < cartas.size(); i++) {
            //Si i no fue emparejada en un paso anterior
            if (!marcadas[i]) {
                //selecciona la carta candidata
                for (int j = i + 1; j < cartas.size(); j++) {
                    //Si j no fue emparejada en un paso anterior
                    if (!marcadas[j]) {

                        Carta c1 = cartas.get(i);
                        Carta c2 = cartas.get(j);

                        if (c1.esPareja(c2)) {
                            //las marca
                            marcadas[i] = true;
                            marcadas[j] = true;
                            //se agregan a la lista de descarte
                            descartadas.add(c1);
                            descartadas.add(c2);
                            break;
                        }
                    }
                }
            }
        }
        for (Carta c : descartadas) {
            cartas.remove(c);
        }
        return descartadas;
    }

    public List<Carta> getCartas(){
        return cartas;
    }

}

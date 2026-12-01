package modelo;

public class Mazo extends ContenedorCartas {

    public Mazo() {
        this.inicializar();
    }

    public void inicializar(){
        //Crea y agrega las cartas al mazo
        cartas.clear();
        for (Palo p : Palo.values()){
            for (int i = 1; i <= 13; i++) {
                cartas.add(new CartaNormal(i,p));
            }
        }
        cartas.add(new CartaJoker());
        this.mezclar();
    }

    public Carta sacarSuperior(){
        return this.remover(0);
    }
}

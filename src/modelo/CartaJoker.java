package modelo;

public class CartaJoker extends Carta{
    @Override
    public boolean esPareja(Carta otra) {
        return false;
    }

    @Override
    public boolean esParejaCon(CartaNormal otra) {
        return false;
    }

    @Override
    public String toString(){
        return ("Joker 🃏");
    }
}

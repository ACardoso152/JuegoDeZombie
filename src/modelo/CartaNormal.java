package modelo;

public class CartaNormal extends Carta {
    private int numero;
    private Palo palo;

    public CartaNormal(int numero, Palo palo) {
        this.numero = numero;
        this.palo = palo;
    }
    //Esto es double dispatch
    @Override
    public boolean esPareja(Carta otra) {
        // Se delega la comparación a la otra carta para que su tipo concreto
        // determine como debe compararse con una CartaNormal.
        return otra.esParejaCon(this);
    }

    @Override
    public boolean esParejaCon(CartaNormal otra) {
        return this.getNumero() == otra.getNumero();
    }

    public int getNumero() {
        return numero;
    }

    public Palo getPalo() {
        return palo;
    }

    @Override
    public String toString(){
        return (    this.getNumero() + " de " + this.getPalo());
    }

}

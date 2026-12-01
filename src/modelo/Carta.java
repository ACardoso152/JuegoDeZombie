package modelo;

public abstract class Carta {

    //Esto es double dispatch
    public abstract boolean esPareja(Carta otra);
    // Define cómo debe comportarse cada tipo de carta al compararse con una CartaNormal.
    public abstract boolean esParejaCon(CartaNormal otra);
}

package modelo;


public interface IObservable {

    void agregarObservador(IObservador observador);

    void notificarCambio(Evento evento);
}

package modelo;

public interface IObservador {
    public void actualizar(IObservable observable, Evento evento);
}

package CajaRegistradora;

public interface IHandler {

    public void setNext(IHandler next);
    public void handle(int cantidad);

}

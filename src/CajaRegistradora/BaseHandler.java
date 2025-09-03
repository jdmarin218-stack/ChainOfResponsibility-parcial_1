package CajaRegistradora;

public abstract  class BaseHandler implements IHandler {
    protected IHandler next;

    @Override
    public void setNext(IHandler next) {
        this.next = next;
    }

    @Override
    public void handle(int cantidad) {
        if (next != null) {
            next.handle(cantidad);
        } else {
            System.out.println("No se puede procesar la cantidad: " + cantidad);
        }

    }
}
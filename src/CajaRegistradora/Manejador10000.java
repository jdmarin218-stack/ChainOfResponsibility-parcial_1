package CajaRegistradora;

public class Manejador10000 extends BaseHandler{

    @Override
    public void handle(int cantidad) {
        if (cantidad >= 10000) {
            int num = cantidad / 10000;
            int resto = cantidad % 10000;
            System.out.println("Dispensando " + num + " billetes de 10000");

            if (resto > 0 && next != null) {
                next.handle(resto);
            }
        } else {
            super.handle(cantidad);
        }
    }
}

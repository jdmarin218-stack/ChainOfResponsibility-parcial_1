package CajaRegistradora;

public class Manejador5000 extends BaseHandler {

    @Override
    public void handle(int cantidad) {
        if (cantidad >= 5000) {
            int num = cantidad / 5000;
            int resto = cantidad % 5000;
            System.out.println("Dispensando " + num + " billetes de 5000");

            if (resto > 0 && next != null) {
                next.handle(resto);
            }
        } else {
            super.handle(cantidad);
        }
    }
}

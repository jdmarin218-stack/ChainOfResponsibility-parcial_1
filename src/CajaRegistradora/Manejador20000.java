package CajaRegistradora;

public class Manejador20000  extends BaseHandler {

    @Override
    public void handle(int cantidad) {
        if (cantidad >= 20000) {
            int num = cantidad / 20000;
            int resto = cantidad % 20000;
            System.out.println("Dispensando " + num + " billetes de 20000");

            if (resto > 0 && next != null) {
                next.handle(resto);
            }
        } else {
            super.handle(cantidad);
        }
    }

}

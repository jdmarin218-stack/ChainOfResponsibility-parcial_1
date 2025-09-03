package CajaRegistradora;

public class Manejador100000  extends BaseHandler{

    @Override
    public void  handle(int cantidad) {
        if (cantidad >= 100000) {
            int num = cantidad / 100000;
            int resto = cantidad % 100000;
            System.out.println("Dispensando " + num + " billetes de 100000");

            if (resto > 0 && next != null) {
                next.handle(resto);
            }
        } else {
            super.handle(cantidad);
        }
    }
}


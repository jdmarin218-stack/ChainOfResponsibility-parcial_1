package CajaRegistradora;

public class Manejador50000 extends BaseHandler {

    @Override
    public void handle(int cantidad) {
        if (cantidad >= 50000) {
            int num = cantidad / 50000;
            int resto = cantidad % 50000;
            System.out.println("Dispensando " + num + " billetes de 50000");

            if (resto > 0 && next != null) {
                next.handle(resto);
            }
        } else{
            super.handle(cantidad);
        }
    }
}



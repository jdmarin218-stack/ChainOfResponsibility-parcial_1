import CajaRegistradora.IHandler;
import CajaRegistradora.Manejador10000;
import CajaRegistradora.Manejador100000;
import CajaRegistradora.Manejador20000;
import CajaRegistradora.Manejador5000;
import CajaRegistradora.Manejador50000;

public class App {
    public static void main(String[] args) throws Exception {
        IHandler h1 = new Manejador100000();
        IHandler h2 = new Manejador50000();
        IHandler h3 = new Manejador20000();
        IHandler h4 = new Manejador10000();
        IHandler h5 = new Manejador5000();

        h1.setNext(h2);
        h2.setNext(h3);
        h3.setNext(h4);
        h4.setNext(h5);

        int monto = 52500;
        System.out.println("Solicitando retiro de: " + monto);

        if (monto % 5000 != 0) {
            System.out.println("Error: La cantidad debe ser múltiplo de 5000.");
        } else {
            h1.handle(monto);
        }
    }   
}

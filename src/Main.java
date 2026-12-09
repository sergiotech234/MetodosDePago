public class Main {
    public static void main(String[] args) {

        Pago[] pagos = {
                new tarjeta(1234,"Pepe",500.50),
                new Paypal("Pepe@gmail.com",600.80)
        };
        System.out.println("Llamada a los metodos");
        System.out.println("--------");
        pagos[0].realizarPago(50);
        pagos[0].mostrarMetodo();
        pagos[0].toString();
        System.out.println("--------");
        pagos[1].realizarPago(80);
        pagos[1].mostrarMetodo();
        pagos[1].toString();
        System.out.println("--------");
        System.out.println();
        System.out.println("Llamada por un for each");
        for (Pago p: pagos){
            System.out.println("--------");
            p.toString();
            p.mostrarMetodo();
            p.mostrarInformacion();
        }
    }
}
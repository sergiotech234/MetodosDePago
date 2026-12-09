public class tarjeta implements Pago{

    private int numeroTarjeta;
    private String titular;
    private double saldo;

    public tarjeta(int numeroTarjeta, String titular, double saldo) {
        this.numeroTarjeta = numeroTarjeta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public int getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(int numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "tarjeta{" +
                "numeroTarjeta=" + numeroTarjeta +
                ", titular='" + titular + '\'' +
                ", saldo=" + saldo +
                '}';
    }

    @Override
    public void realizarPago(double cantidad) {
        if (cantidad<=saldo){
            saldo-=cantidad;
            System.out.println("El pago se ha realizado");
            System.out.println("Cantidad: "+cantidad+", y el saldo: "+saldo);
        }else {
            System.out.println("Saldo insuficiente");
        }
    }

    @Override
    public void mostrarMetodo() {
        System.out.println("Metodo de pago: Tarjeta");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("pago con tarjeta");
        System.out.println("Tarjeta: "+numeroTarjeta);
        System.out.println("Titular: "+titular);
        System.out.println("Saldo: "+saldo);
    }
}

public class Paypal implements Pago{

    private String correoElectronico;
    private double saldo;

    public Paypal(String correoElectronico, double saldo) {
        this.correoElectronico = correoElectronico;
        this.saldo = saldo;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "Paypal{" +
                "correoElectronico='" + correoElectronico + '\'' +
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
        System.out.println("Metodo de pago: Paypal");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("pago con Paypal");
        System.out.println("Correo: "+correoElectronico);
        System.out.println("Saldo: "+saldo);
    }
}

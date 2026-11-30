package org.example;

public class NotificacionSMS extends Notificacion{
    private String numeroTelefono;
    private String operadora;

    public NotificacionSMS(String destinatario, String mensaje, String fecha, String numeroTelefono, String operadora) {
        super(destinatario, mensaje, fecha);
        this.numeroTelefono = numeroTelefono;
        this.operadora = operadora;
    }

    public String getNumeroTelefono() {
        return numeroTelefono;
    }

    public void setNumeroTelefono(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }

    public String getOperadora() {
        return operadora;
    }

    public void setOperadora(String operadora) {
        this.operadora = operadora;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Para: "+numeroTelefono);
        System.out.println("Operadora: " + operadora);
        System.out.println("Mensaje: " + getMensaje());
    }

    @Override
    public boolean enviar() {
        if (numeroTelefono.length() == 10) {
            return true;
        }else{
            System.out.println("Numro invalido");
            return false;
        }
    }

    @Override
    public double obtenerCostoEnvio() {
        return (getMensaje().length() / 50 + 1) * 0.10;
    }
    @Override
    public String getTipoCanal() {
        return "SMS";
    }
}

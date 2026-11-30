package org.example;

public class NotificacionEmail extends Notificacion{
    private String asunto;
    private String emailDestino;

    public NotificacionEmail(String destinatario, String mensaje, String fecha, String asunto, String emailDestino) {
        super(destinatario, mensaje, fecha);
        this.asunto = asunto;
        this.emailDestino = emailDestino;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getEmailDestino() {
        return emailDestino;
    }

    public void setEmailDestino(String emailDestino) {
        this.emailDestino = emailDestino;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Asunto: " + asunto);
        System.out.println("Mensaje: "  + getMensaje());
    }

    @Override
    public boolean enviar() {
        if(getEmailDestino().contains("@")){
            return true;
        }else{
            System.out.println("sin @");
            return false;
        }
    }

    @Override
    public double obtenerCostoEnvio() {
        return 0.0;
    }

    @Override
    public String getTipoCanal() {
        return "Email";
    }
}

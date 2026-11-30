package org.example;

public abstract class Notificacion{
    private String destinatario;
    private String mensaje;
    private String fecha;

    public Notificacion(String destinatario, String mensaje, String fecha) {
        this.destinatario = destinatario;
        setMensaje(mensaje);
        this.fecha = fecha;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getFecha() {
        return fecha;
    }

    public void setMensaje(String mensaje) {
        if(mensaje!=null){
            this.mensaje = mensaje;
        }else {
            this.mensaje = "Desconocido mensaje";
        }
    }
    public void mostrarInfo(){
        System.out.println("Para: "+destinatario);
    }
    public abstract boolean enviar();
    public abstract double obtenerCostoEnvio();
    public abstract String getTipoCanal();

}

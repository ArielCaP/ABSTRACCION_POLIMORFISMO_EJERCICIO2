package org.example;

public class NotificacionPush extends Notificacion{
    private String dispositivoid;
    private String app;

    public NotificacionPush(String destinatario, String mensaje, String fecha, String dispositivoid, String app) {
        super(destinatario, mensaje, fecha);
        this.dispositivoid = dispositivoid;
        this.app = app;
    }

    public String getDispositivoid() {
        return dispositivoid;
    }

    public void setDispositivoid(String dispositivoid) {
        this.dispositivoid = dispositivoid;
    }

    public String getApp() {
        return app;
    }

    public void setApp(String app) {
        this.app = app;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Para: "+getDestinatario()+"-"+dispositivoid);
        System.out.println("App: "+app);
        System.out.println("Mensaje: "+getMensaje());
    }

    @Override
    public boolean enviar() {
        return true;
    }

    @Override
    public double obtenerCostoEnvio() {
        return 0.0;
    }

    @Override
    public String getTipoCanal() {
        return "Push";
    }

}

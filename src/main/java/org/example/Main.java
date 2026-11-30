package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Notificacion>listNotificacion=new ArrayList<>();
        listNotificacion.add(new NotificacionEmail("ariel@mail.com","Su pago esta pendiente","27/05/2026","Recordatorio de pago","juan@mail.com"));
        listNotificacion.add(new NotificacionEmail("erick@mail.com","Tenemos ofertas para ti", "24/05/2026","Promocion","maria_mail.com"));
        listNotificacion.add(new NotificacionSMS("mario@mail.com","Su codigo de verificacion es 123456","24/05/2026","0998765432","Claro"));
        listNotificacion.add(new NotificacionSMS("julio@mail.com","Bienvenido","26/05/2026","099876","Movistar"));
        listNotificacion.add(new NotificacionPush("Device-ABC123","Nueva actualizacion disponible","26/05/2026","ABC123","MiApp"));
        listNotificacion.add(new NotificacionPush("Device-XYZ789","Tienes una nueva notificacion","26/05/2026","XYZ789","OtraApp"));

        int exitosas=0;
        int fallidas=0;
        double totalEnvio=0;
        for (int i=0;i<listNotificacion.size();i++) {
            // Polimorfismo: variable tipo Notificacion objetos hijos
            Notificacion noti=listNotificacion.get(i);
            System.out.println("Notificacion: "+(i+1)+": ");
            System.out.println("Tipo: "+noti.getTipoCanal());
            noti.mostrarInfo();
            if(noti.enviar()){
                System.out.println("Estado: ENVIADO");
                exitosas++;
            }else {
                System.out.println("Estado: FALLO ");
                fallidas++;
            }
            totalEnvio+=noti.obtenerCostoEnvio();
            System.out.printf("Costo: $%.2f%n", noti.obtenerCostoEnvio());
            System.out.println("---------------------------");
        }
        System.out.println("===ESTADISTICAS===");
        System.out.println("Total de notificaciones: "+listNotificacion.size());
        System.out.println("Enviadas exitosamente: "+exitosas);
        System.out.println("Fallidas: "+fallidas);
        System.out.printf("Costo total de envio: $%.2f%n", totalEnvio);
        System.out.println();
        System.out.println("Notificacion con costo (SMS): ");
        for(int i=0;i<listNotificacion.size();i++) {
            Notificacion noti = listNotificacion.get(i);
            if (noti.obtenerCostoEnvio() > 0 && noti instanceof NotificacionSMS) {
                NotificacionSMS sms = (NotificacionSMS) noti;   // casting
                String linea = "- SMS a " + sms.getNumeroTelefono()
                        + ": $" + String.format("%.2f", sms.obtenerCostoEnvio());
                if (!sms.enviar()) {
                    linea += " (fallido)";
                }
                System.out.println(linea);
            }

        }
    }
}

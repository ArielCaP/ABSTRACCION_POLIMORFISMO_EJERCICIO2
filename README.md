# Ejercicio 2: Sistema de Notificaciones

## Enunciado
>Sistema para enviar notificaciones por diferentes canales.

1. Clase abstracta Notificacion:
- Atributos PRIVATE: destinatario (String), mensaje (String), fecha (String)
- Constructor que inicialice todos los atributos
- Getters para todos los atributos
- Setter para mensaje con validación (no debe estar vacío)
- Método concreto: mostrarInfo() imprime información básica
- Método abstracto: enviar() retorna boolean
- Método abstracto: obtenerCostoEnvio() retorna double
- Método abstracto: getTipoCanal() retorna String

2. Clase NotificacionEmail (extiende Notificacion):
- Atributos adicionales PRIVATE: asunto (String), emailDestino (String)
- Constructor
- Getters y setters apropiados
- Implementar enviar(): retorna true si getEmailDestino() contiene "@"
- Implementar obtenerCostoEnvio(): retornar 0.0 (gratuito)
- Implementar getTipoCanal(): retornar "Email"

3. Clase NotificacionSMS (extiende Notificacion):
- Atributos adicionales PRIVATE: numeroTelefono (String), operadora (String)
- Constructor
- Getters y setters apropiados
- Implementar enviar(): retorna true si numero tiene 10 dígitos (usar .length())
- Implementar obtenerCostoEnvio(): $0.10 por cada 50 caracteres del mensaje
  (usar getMensaje().length() / 50 * 0.10)
- Implementar getTipoCanal(): retornar "SMS"

4. Clase NotificacionPush (extiende Notificacion):
- Atributos adicionales PRIVATE: dispositivoId (String), app (String)
- Constructor
- Getters y setters apropiados
- Implementar enviar(): siempre retorna true
- Implementar obtenerCostoEnvio(): retornar 0.0 (gratuito)
- Implementar getTipoCanal(): retornar "Push"

## Salida deseada:

```text
Notificación 1:
Tipo: Email
Para: juan@mail.com
Asunto: Recordatorio de pago
Mensaje: Su pago está pendiente
Estado: ✓ ENVIADO
Costo: $0.00
------------------------------
Notificación 2:
Tipo: Email
Para: maria_mail.com (sin @)
Asunto: Promoción
Mensaje: Tenemos ofertas para ti
Estado: ✗ FALLO (Email inválido)
Costo: $0.00
------------------------------
Notificación 3:
Tipo: SMS
Para: 0998765432
Operadora: Claro
Mensaje: Su código de verificación es 123456
Estado: ✓ ENVIADO
Costo: $0.10
------------------------------
Notificación 4:
Tipo: SMS
Para: 099876 (menos de 10 dígitos)
Operadora: Movistar
Mensaje: Bienvenido
Estado: ✗ FALLO (Número inválido)
Costo: $0.10
------------------------------
Notificación 5:
Tipo: Push
Para: Device-ABC123
App: MiApp
Mensaje: Nueva actualización disponible
Estado: ✓ ENVIADO
Costo: $0.00
------------------------------
Notificación 6:
Tipo: Push
Para: Device-XYZ789
App: OtraApp
Mensaje: Tienes una nueva notificación
Estado: ✓ ENVIADO
Costo: $0.00
------------------------------
=== ESTADÍSTICAS ===
Total notificaciones: 6
Enviadas exitosamente: 4
Fallidas: 2
Costo total de envío: $0.20
Notificaciones con costo (SMS):
- SMS a 0998765432: $0.10
- SMS a 099876: $0.10 (fallido)
```

## Ejecucion:
<p><img width="395" height="421" alt="image" src="https://github.com/user-attachments/assets/032b4e72-5183-4000-9dc4-f0c3d37d42b2" />
</p>
<p><img width="348" height="501" alt="image" src="https://github.com/user-attachments/assets/af6d0e0f-ece1-4a12-abac-fab5b26016fb" />
</p>


# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo:
- Integrantes:
  - Esteban Cueva  
  - Stheeven Quishpe

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP       | `OrderService` mezclaba la coordinación de pedidos con la generación de facturas y el envío de notificaciones | Se trasladó la facturación a `InvoiceGenerator` y el envío a `SendNotification`; `OrderService` conserva la coordinación del procesamiento | Los formatos de factura y notificación pueden cambiar por separado sin modificar `OrderService` |
| OCP       |   DiscountCalculator utilizaba condicionales para determinar los descuentos según el tipo de cliente.                       | Se implementó la interfaz DiscountPolicy y un registro de políticas de descuento, incorporando el descuento VIP del 20 % sin modificar la lógica de cálculo.                       | Permite agregar nuevas políticas de descuento sin modificar la lógica estable, reduciendo el riesgo de regresiones.                   |
| LSP       | DeferredPayment incumplía el contrato original de Payment, provocando un tratamiento especial mediante instanceof en OrderService.                       |  Se redefinió el contrato de pay() para representar el importe cobrado inmediatamente y se eliminó la comprobación de tipos concretos.                     | Ambas modalidades de pago pueden sustituirse sin afectar el procesamiento de pedidos, conservando las reglas de negocio.                   |
| ISP       | `NotificationService` obligaba a `EmailNotification` a implementar SMS y push, aunque esos métodos solo lanzaban excepciones | Se sustituyó por la interfaz pequeña `EmailSender`, que declara únicamente `sendEmail`; `SendNotification` depende de ese contrato | Las implementaciones de correo solo cumplen operaciones que realmente soportan y pueden sustituirse sin métodos ficticios |
| DIP       |                        |                       |                    |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS (8/8) |
| Descuento VIP del 20 % | PASS |
| Pago inmediato y diferido | PASS (8/8) |
| Generación de facturas y notificaciones | PASS |
| Confirmaciones REGULAR, PREMIUM y VIP mediante una interfaz de correo mínima | PASS (10/10) |
| Funcionamiento con un repositorio alternativo | |

## 5. Conclusión grupal

Explica brevemente cuál fue la mejora de diseño más significativa
del proyecto y por qué.

Máximo 100 palabras.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.

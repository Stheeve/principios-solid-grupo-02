
# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo: 2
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
| DIP       | `OrderService` creaba directamente `MemoryOrderRepository`, acoplando la lógica de pedidos al almacenamiento en memoria | Se definió `OrderRepository` con `save` y `find`; `MemoryOrderRepository` lo implementa y el repositorio se entrega al constructor de `OrderService` desde `Main` | La persistencia se puede sustituir sin modificar `OrderService`, como muestra la prueba con un repositorio basado en una lista |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS (8/8) |
| Separación de facturas y notificaciones (SRP) | PASS (5/5) |
| Descuento VIP y políticas de descuento (OCP) | PASS (4/4) |
| Pago inmediato y diferido (LSP) | PASS (8/8) |
| Generación de facturas y notificaciones | PASS |
| Confirmaciones REGULAR, PREMIUM y VIP mediante una interfaz de correo mínima (ISP) | PASS (10/10) |
| Repositorios en memoria y alternativo, incluido pedido inexistente (DIP) | PASS (8/8) |

## 5. Conclusión grupal

La mejora más significativa fue desacoplar `OrderService` del repositorio
en memoria. Al depender de `OrderRepository` y recibir su implementación
desde `Main`, el procesamiento conserva sus reglas mientras cambia el
mecanismo de almacenamiento. La prueba con un repositorio basado en una
lista demuestra que la sustitución no exige modificar la lógica de negocio.
Esta separación facilita futuras extensiones y pruebas.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.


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
| LSP       |                        |                       |                    |
| ISP       |                        |                       |                    |
| DIP       |                        |                       |                    |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | |
| Ocho pruebas de regresión originales | |
| Descuento VIP del 20 % | |
| Pago inmediato y diferido | |
| Generación de facturas y notificaciones | |
| Funcionamiento con un repositorio alternativo | |

## 5. Conclusión grupal

Explica brevemente cuál fue la mejora de diseño más significativa
del proyecto y por qué.

Máximo 100 palabras.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.

# Ejercicio 4.1.4 - Sistema de Alertas de Stock Bajo para Comercio Electrónico
## Contexto del Problema
- Una tienda en línea necesita notificar automáticamente al departamento de compras y al sistema de marketing cuando el inventario de un producto desciende por debajo de un umbral mínimo preestablecido, permitiendo activar órdenes de reabastecimiento o campañas de liquidación.
## Objetivo
- Diseñar un Observer funcional que gestione un estado interno dinámico con reglas de negocio condicionales y notificaciones selectivas.
### Requisitos funcionales:
* Permitir disminuir la cantidad en stock de un producto a través de operaciones de venta simuladas.
* Evaluar el umbral crítico tras cada modificación y notificar exclusivamente a los departamentos interesados cuando se cumpla la condición de stock bajo.
### Restricciones técnicas:
* El producto sujeto debe encapsular los datos de inventario y protegerlos contra modificaciones externas no autorizadas.
* La implementación debe permitir que los observadores decidan qué acción tomar basándose en los datos recibidos durante la notificación.
# Salida por Consola
<img width="1040" height="372" alt="image" src="https://github.com/user-attachments/assets/8638b86c-ed5e-42c8-b8a7-fc6016c54be0" />

# U3-ejercicio35
# Jerarquía de Muebles y Mobiliario de Oficina

## Objetivo principal del ejercicio

Desarrollar un modelo orientado a objetos en Java que represente distintos tipos de muebles mediante herencia, permitiendo reutilizar atributos y métodos comunes y especializar su comportamiento.

## Descripción

Se creó una clase base llamada `Mueble`, que contiene los atributos material, color y peso. También incorpora un método para calcular los costos de envío.

A partir de esta clase se desarrollaron tres clases hijas:

- `SillaErgonomica`: incorpora ajuste de altura y soporte lumbar.
- `EscritorioModular`: incorpora dimensiones de superficie y cantidad de cajoneras.
- `ArchivoRodante`: incorpora cantidad de gavetas y sistema de seguridad.

Cada clase hija sobrescribe el método `calcularEnvio()` para aplicar un costo adicional según las características de manipulación del producto.

## Conceptos aplicados

- Herencia.
- Encapsulamiento.
- Constructores.
- Sobrescritura de métodos.
- Uso de `super`.
- Polimorfismo.

## Resultado

El programa instancia diferentes tipos de muebles, consulta sus características particulares y muestra por consola la información detallada y el costo de envío correspondiente.

![U3 ejercicio35](U3%20ejercicio35.png)

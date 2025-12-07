
💻 Programación Orientada a Objetos (POO)
La POO es un paradigma de programación que organiza el diseño de software alrededor de datos u objetos, en lugar de funciones y lógica. Los cuatro pilares principales de la POO son:

Abstracción: Mostrar solo la información esencial y ocultar los detalles de implementación.

Encapsulamiento: Agrupar los datos (propiedades) y los métodos (comportamiento) que operan sobre esos datos en una unidad (la clase), y controlar el acceso a ellos.

Herencia: Permitir que una clase (subclase) herede propiedades y métodos de otra clase (superclase).

Polimorfismo: Permitir que un mismo método tenga diferentes implementaciones dependiendo del objeto que lo invoca.






🏦 Ejercicio de POO con Kotlin: Simulador de Cajero Automático (ATM)

Este proyecto es un ejercicio práctico de Programación Orientada a Objetos (POO) implementado en **Kotlin**. Simula las funcionalidades básicas de un cajero automático para una cuenta bancaria, aplicando los cuatro pilares fundamentales de la POO: **Encapsulamiento**, **Herencia**, **Abstracción** y **Polimorfismo** (en una extensión simple de la estructura).

## 🚀 Conceptos de POO Aplicados

El diseño del proyecto está dividido en tres clases para demostrar una separación clara de responsabilidades:

| Archivo | Clase Principal | Conceptos Aplicados | Descripción |
| :--- | :--- | :--- | :--- |
| `CuentaBancaria.kt` | `CuentaBancaria` | **Encapsulamiento**, **Abstracción** | Clase base que gestiona el `saldo`. El saldo es `private` y solo se puede modificar internamente mediante métodos controlados, ocultando los detalles de implementación al exterior. |
| `Operaciones.kt` | `Operaciones` | **Herencia** | Hereda de `CuentaBancaria`. Añade la lógica del negocio (`depositar`, `retirar`), haciendo uso controlado de las funcionalidades de la clase padre. |
| `Main.kt` | `CajeroAutomatico` | **Abstracción** | Clase que maneja la interfaz de usuario (el menú) y orquesta la interacción con la clase `Operaciones`. El usuario del cajero no necesita saber cómo se guardan los datos, solo qué opciones están disponibles. |

## 📂 Estructura del Proyecto

El código está organizado en tres archivos principales para una mejor modularización:
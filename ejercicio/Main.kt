//este sera el main principal que llamara a los demas archivos
//crearemos un cajero automatico que permita al usuario interactuar con su cuenta bancaria
//crearemos el menu y usaremos el scanner para leer la entrada del usuario

import ejercicio.CuentaBancaria
import ejercicio.Operaciones
import java.util.Scanner

class cajeroAutomatico {
    fun iniciar() {
        val scanner = Scanner(System.`in`)
        println("Bienvenido al Cajero Automático")

        // Solicitar saldo inicial y contraseña
        print("Ingrese el saldo inicial de su cuenta: ")
        val saldoInicial = scanner.nextDouble()
        print("Cree una contraseña para su cuenta: ")
        val contrasena = scanner.next()

        // Crear instancia de Operaciones
        val operaciones = Operaciones(saldoInicial, contrasena)

        var opcion: Int
        do {
            println("\n--- Menú del Cajero Automático ---")
            println("1. Consultar Saldo")
            println("2. Depositar Dinero")
            println("3. Retirar Dinero")
            println("4. Salir")
            print("Seleccione una opción: ")
            opcion = scanner.nextInt()

            when (opcion) {
                1 -> {
                    print("Ingrese su contraseña: ")
                    val contrasenaIngresada = scanner.next()
                    operaciones.mostrarSaldo(contrasenaIngresada)
                }
                2 -> {
                    print("Ingrese la cantidad a depositar: ")
                    val cantidadDeposito = scanner.nextDouble()
                    print("Ingrese su contraseña: ")
                    val contrasenaIngresada = scanner.next()
                    operaciones.agregarDinero(cantidadDeposito, contrasenaIngresada)
                }
                3 -> {
                    print("Ingrese la cantidad a retirar: ")
                    val cantidadRetiro = scanner.nextDouble()
                    print("Ingrese su contraseña: ")
                    val contrasenaIngresada = scanner.next()
                    operaciones.sacarDinero(cantidadRetiro, contrasenaIngresada)
                }
                4 -> println("Gracias por usar el Cajero Automático. ¡Hasta luego!")
                else -> println("Opción inválida. Por favor, intente de nuevo.")
            }
        } while (opcion != 4)

        scanner.close()
    }
}
fun main() {
    val cajero = cajeroAutomatico()
    cajero.iniciar()
}

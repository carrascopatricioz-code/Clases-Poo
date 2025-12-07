//crearemos nuestra primer clase en kotlin
class Persona {
    //propiedades de la clase
    var nombre: String = ""
    var edad: Int = 0

    //metodo de la clase
    fun saludar() {
        println("Hola, mi nombre es $nombre y tengo $edad años.")
    }
}

//creacion de objetos
fun main() {
    //instanciacion de la clase Persona
    val persona1 = Persona()
    //asignacion de valores a las propiedades
    persona1.nombre = "Juan"
    persona1.edad = 25
    //llamada al metodo saludar
    persona1.saludar()

    val persona2 = Persona()
    persona2.nombre = "Ana"
    persona2.edad = 30
    persona2.saludar()
}


//creacion de constructores
class Animal(var especie: String, var edad: Int) {
    //metodo de la clase
    fun hacerSonido() {
        println("El $especie hace un sonido.")
    }
}   
//creacion de objetos con constructor
fun main2() {
    //instanciacion de la clase Animal con constructor
    val animal1 = Animal("Perro", 3)
    //llamada al metodo hacerSonido
    animal1.hacerSonido()

    val animal2 = Animal("Gato", 2)
    animal2.hacerSonido()
}


//clases con visibilidad
class CuentaBancaria(private var saldo: Double) {   
    //metodo para depositar dinero
    fun depositar(cantidad: Double) {
        if (cantidad > 0) {
            saldo += cantidad
            println("Depósito exitoso. Nuevo saldo: $saldo")
        } else {
            println("Cantidad inválida para depósito.")
        }
    }

    //metodo para retirar dinero
    fun retirar(cantidad: Double) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad
            println("Retiro exitoso. Nuevo saldo: $saldo")
        } else {
            println("Cantidad inválida para retiro.")
        }
    }

    //metodo para consultar el saldo
    fun consultarSaldo() {
        println("El saldo actual es: $saldo")
    }
}
//creacion de objetos con visibilidad
fun main3() {
    //instanciacion de la clase CuentaBancaria
    val cuenta = CuentaBancaria(1000.0)
    //llamada a los metodos de la clase
    cuenta.consultarSaldo()
    cuenta.depositar(500.0)
    cuenta.retirar(200.0)
    cuenta.consultarSaldo()
}   


//para resumir, hemos creado varias clases en Kotlin con diferentes características, 
//incluyendo propiedades, métodos, constructores y visibilidad. 
//Hemos instanciado objetos de estas clases y llamado a sus métodos para demostrar su funcionalidad.
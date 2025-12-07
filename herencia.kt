//la herencia en kotlin permite crear una nueva clase basada en una clase existente
//la clase base o superclase
//en simples palabras, la herencia permite reutilizar codigo y crear jerarquias de clases


open class Vehiculo(var marca: String, var modelo: String) {
    //metodo de la clase base
    fun mostrarInfo() {
        println("Marca: $marca, Modelo: $modelo")
    }
}
//clase derivada o subclase que hereda de la clase Vehiculo
class Coche(marca: String, modelo: String, var numPuertas: Int) : Vehiculo(marca, modelo) {
    //metodo de la clase derivada
    fun mostrarDetalles() {
        println("Marca: $marca, Modelo: $modelo, Número de puertas: $numPuertas")
    }
}

//uso de la clase vehiculo y coche
fun main() {
    //creacion de un objeto de la clase Vehiculo
    val vehiculo1 = Vehiculo("Toyota", "Corolla")
    vehiculo1.mostrarInfo()

    //creacion de un objeto de la clase Coche
    val coche1 = Coche("Honda", "Civic", 4)
    coche1.mostrarDetalles()
}


//otro ejemplo de herencia y subclase es la de una clase Animal y una clase gato que hereda de Animal
open class Animal(var nombre: String) {
    fun hacerSonido() {
        println("$nombre hace un sonido.")
    }
    fun dormir() {
        println("$nombre está durmiendo.")
    }
}

//ahora creamos la subclase Gato que hereda de Animal
class Gato(nombre: String, var raza: String) : Animal(nombre) {
    fun maullar() {
        println("$nombre está maullando.")
    }
    fun mostrarRaza() {
        println("$nombre es de la raza $raza.")
    }
    fun cazar() {
        println("$nombre está cazando.")
    }
} 

//uso de la herencia con Animal y Gato
fun main2() {
    //creacion de un objeto de la clase Animal
    val animal1 = Animal("Felino")
    animal1.hacerSonido()
    animal1.dormir()

    //creacion de un objeto de la clase Gato
    val gato1 = Gato("Misi", "Siames")
    gato1.hacerSonido() //metodo heredado de Animal
    gato1.dormir()      //metodo heredado de Animal
    gato1.maullar()     //metodo de Gato
    gato1.mostrarRaza() //metodo de Gato
    gato1.cazar()       //metodo de Gato
}


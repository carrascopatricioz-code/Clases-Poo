//el termino polimorfismo significa "muchas formas" y se refiere a la capacidad de una función o método 
//para comportarse de diferentes maneras según el contexto en el que se utilice.
//en simples palabras, permite que una misma interfaz pueda ser utilizada para diferentes tipos de datos

//Utilizaremos las clases Animal y Gato que definimos anteriormente, y agregaremos otra subclase, Perro.

open class Animal(val nombre: String) {
    // Debe ser 'open' para permitir que las subclases lo sobrescriban
    open fun hacerSonido() {
        println("El animal $nombre hace un sonido genérico.")
    }
}

class Gato(nombre: String, val raza: String) : Animal(nombre) {
    // Sobrescritura específica de Gato
    override fun hacerSonido() {
        println("El gato $nombre dice 'Miau'.")
    }
}

class Perro(nombre: String, val color: String) : Animal(nombre) {
    // Sobrescritura específica de Perro
    override fun hacerSonido() {
        // También podemos llamar a la implementación del padre si es necesario:
        // super.hacerSonido()
        println("El perro $nombre dice 'Guau'.")
    }
}

//funcion que utiliza polimorfismo
fun main() {
    // 1. Crear instancias de diferentes subclases
    val miGato = Gato("Misi", "Siamés")
    val miPerro = Perro("Fido", "Marrón")
    val animalGenerico = Animal("Desconocido")

    // 2. Crear una lista de tipo Animal
    // Aquí es donde se aplica el polimorfismo: la lista contiene objetos
    // que son Gato y Perro, pero la referenciamos como una lista de Animales.
    val animalesEnCasa: List<Animal> = listOf(miGato, miPerro, animalGenerico)

    println("--- La llamada polimórfica ---")
    
    // 3. Iterar sobre la lista y llamar al mismo método
    // El método 'hacerSonido()' se resuelve **dinámicamente** en tiempo de ejecución.
    // Aunque la variable 'a' es de tipo Animal, se llama a la implementación
    // correcta (Gato.hacerSonido() o Perro.hacerSonido()).
    for (a in animalesEnCasa) {
        a.hacerSonido()
    }
    /*
    Salida:
    El gato Misi dice 'Miau'.
    El perro Fido dice 'Guau'.
    El animal Desconocido hace un sonido genérico.
    */
}

//El polimorfismo permite que una misma interfaz (en este caso, el método hacerSonido())
//se comporte de manera diferente según el tipo real del objeto (Gato, Perro o Animal genérico).
//Esto facilita la extensibilidad y el mantenimiento del código, ya que podemos agregar nuevas subclases
//sin modificar el código que utiliza la clase base.
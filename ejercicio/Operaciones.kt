//en operaciones, esta extiende a CuentaBancaria y agrega operaciones adicionales
//aplicando herencia y encapsulamiento  la logica de las operaciones bancarias
//usamos package para organizar el codigo

package ejercicio  
class Operaciones(saldo: Double, contrasena: String) : CuentaBancaria(saldo, contrasena) {
    //metodo para consultar saldo
    fun mostrarSaldo(contrasenaIngresada: String) {
        consultarSaldo(contrasenaIngresada)
    }
    //metodo para depositar dinero
    fun agregarDinero(cantidad: Double, contrasenaIngresada: String) {
        if (cantidad > 0) {
            depositar(cantidad, contrasenaIngresada)
        } else {
            println("Cantidad inválida para depósito.")
        }   
    }
    //metodo para retirar dinero
    fun sacarDinero(cantidad: Double, contrasenaIngresada: String) {
          if (cantidad > 0) {
              retirar(cantidad, contrasenaIngresada)
          } else {
              println("Cantidad inválida para retiro.")
          } 
    }
}
//en resumen, esta clase Operaciones hereda de CuentaBancaria
//y proporciona métodos adicionales para interactuar con la cuenta bancaria
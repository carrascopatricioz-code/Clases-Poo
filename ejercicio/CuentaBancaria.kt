//esta clase sera de encapsulamiento de una cuenta bancaria
//lo cual hara que el usuario pueda interactuar con su cuenta de manera segura
//tambien le daremos una contraseña para mayor seguridad
package ejercicio
class CuentaBancaria(private var saldo: Double, private val contrasena: String) {   
   //metodo para consultar el saldo con verificacion de contraseña
    fun consultarSaldo(contrasenaIngresada: String) {
       if (contrasenaIngresada == contrasena) {
           println("El saldo actual es: $saldo")
       } else {
           println("Contraseña incorrecta. No se puede consultar el saldo.")
       }
   }
    //metodo para depositar dinero
    fun depositar(cantidad: Double, contrasenaIngresada: String) {
         if (contrasenaIngresada == contrasena) {
              if (cantidad > 0) {
                saldo += cantidad
                println("Depósito exitoso. Nuevo saldo: $saldo")
              } else {
                println("Cantidad inválida para depósito.")
              }
         } else {
              println("Contraseña incorrecta. No se puede realizar el depósito.")
         }
    }
    //metodo para retirar dinero
    fun retirar(cantidad: Double, contrasenaIngresada: String) {
         if (contrasenaIngresada == contrasena) {
              if (cantidad > 0 && cantidad <= saldo) {
                saldo -= cantidad
                println("Retiro exitoso. Nuevo saldo: $saldo")
              } else {
                println("Cantidad inválida para retiro.")
              }
         } else {
              println("Contraseña incorrecta. No se puede realizar el retiro.")
         }
    }
}
//en resumen, esta clase CuentaBancaria encapsula el saldo y la contraseña,
//y proporciona métodos seguros para interactuar con la cuenta bancaria.



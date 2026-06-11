fun main() {
    // *** CLASES BASICAS ***

//    val perro = Perro("Firulais")
//    val gato = Gato("Michi")
//
//    perro.hacerSonido()
//    gato.hacerSonido()


    // *** SUPER ***
//    val vendedor = Vendedor("Ana", 3000.0, 500.0)
//    println("Salario de ${vendedor.nombre} total es: ${vendedor.calcularSalario()}")


    // *** INTERFACES ***
//    val picaflor = Ave("Picaflorcito")
//    val boasito = Avion("Boasito")
//
//    picaflor.volar()
//    boasito.volar()


    // *** DATA CLASSES ***
//    val felix = Usuario(1, "Felix", "felix@gmail.com")
//    println(felix)
//    println(felix.nombre)
//    println(felix.email)
//
//    val luis = Usuario(1, "Luis", "luis@gmail.com")
//    println(luis)
//    println(luis.nombre)
//    println(luis.email)


    // *** NULL SAFETY ***
//    var nombre: String = "Ana"
//    //nombre = null
//
//    var nombre2: String? = "Alejandra"
//    nombre2 = null

//    val nombre: String? = null
//    val longitud = nombre?.length ?: 0
//
//    print(longitud)


    // *** POLIMORFISMO ***
    val figuras = listOf(Circulo(5.0), Cuadrado(4.0))

    for (figura in figuras){
        println("Area: ${figura.calcularArea()}")
    }

    val circulito = Circulo(5.0)
    val cuadradito = Cuadrado(4.0)

    println(circulito.calcularArea())
    println(cuadradito.calcularArea())
}

// *** CLASES BASICAS ***

//open class Animal(val nombre: String){
//    open fun hacerSonido(){
//        println("El animal hace un sonido")
//    }
//}
//
//class Perro(nombre: String): Animal(nombre){
//    override fun hacerSonido(){
//        println("$nombre dice: GUAU!")
//    }
//}
//
//class Gato(nombre: String): Animal(nombre){
//    override fun hacerSonido(){
//        println("$nombre dice: MIAU!")
//    }
//}


// *** SUPER ***
//open class Empleado(val nombre: String, val salarioBase: Double){
//    open fun calcularSalario(): Double {
//        return salarioBase
//    }
//}
//
//class Vendedor(nombre: String, salarioBase: Double, val comision: Double)
//    : Empleado(nombre, salarioBase){
//
//    override fun calcularSalario(): Double {
//        return super.calcularSalario() + comision
//    }
//
//}


// *** INTERFACES ***
//interface Volador {
//    fun volar()
//}
//
//class Ave(val nombre: String): Volador{
//    override fun volar() {
//        println("El ave $nombre esta volando")
//    }
//}
//
//class Avion(val modelo: String): Volador{
//    override fun volar() {
//        println("El avión modelo $modelo esta despegando")
//    }
//}


// *** DATA CLASSES ***
//data class Usuario(val id: Int, val nombre: String, val email: String)


// *** POLIMORFISMO ***
open class Figura{
    open fun calcularArea(): Double {
        return 0.0
    }
}

class Circulo(val radio: Double): Figura(){
    override fun calcularArea(): Double {
        return Math.PI * radio * radio
    }
}

class Cuadrado(val lado: Double): Figura(){
    override fun calcularArea(): Double {
        return lado * lado
    }
}



fun main(){
val nombre = "Kotlin Fest"
val precioEntrada: Double = 12500.0
var cantidadDeEntradas: Int = 3
val cargoPorServicio: Double = 1500.0
val descuento: Double = 5000.0
val eventoDisponible: Boolean = true
val categoria: Char = 'A'
val edadDelComprador: Int = 20

    var Subtotal: Double = precioEntrada * cantidadDeEntradas
    var SubtotalCargos: Double = cargoPorServicio * cantidadDeEntradas
    var totalAntes: Double = Subtotal + SubtotalCargos
    var Total: Double = totalAntes - descuento

    val mayorDeEdad = edadDelComprador >=18
    val tieneAutorizacion = true
    val puedeComprar= mayorDeEdad


    println("Evento: $nombre")
    println("Categoria: $categoria")
    println("Precio Entrada: $precioEntrada")
    println("Cantidad Inicial: $cantidadDeEntradas")

    println("Subtotal: $Subtotal")
    println("Cargo por servicio: $SubtotalCargos")
    println("Total antes del descuento: $totalAntes")
    println("Descuento: $descuento")
    println("Total final: $Total")
    println("Mayor de edad: $mayorDeEdad")
    println("Evento disponible: $eventoDisponible")
    println("Tiene autorizacion: $tieneAutorizacion")
    println("Puede comprar: $puedeComprar")
    cantidadDeEntradas = 4
    println("Cantidad Actualizada: $cantidadDeEntradas")
}
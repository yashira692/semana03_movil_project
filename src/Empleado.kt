open class Empleado(val nombre: String, val edad: Int, val puesto: String, val salario: Double) {
    open fun mostrarInfo() {
        println(" $nombre | Edad: $edad | Puesto: $puesto | Salario: S/ $salario")
    }
}

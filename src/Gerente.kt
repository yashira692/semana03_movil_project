interface AccionEmpleado {
    fun trabajar()
}

class Gerente(nombre: String, edad: Int, salario: Double, val departamento: String)
    : Empleado(nombre, edad, "Gerente", salario), AccionEmpleado {

    override fun mostrarInfo() {
        println(" $nombre | Edad: $edad | Puesto: Gerente | Dep: $departamento | Salario: S/ $salario")
    }

    override fun trabajar() {
        println("$nombre está organizando al equipo de $departamento ")
    }
}

class Desarrollador(nombre: String, edad: Int, salario: Double, val lenguaje: String)
    : Empleado(nombre, edad, "Desarrollador", salario), AccionEmpleado {

    override fun mostrarInfo() {
        println(" $nombre | Edad: $edad | Puesto: Desarrollador ($lenguaje) | Salario: S/ $salario")
    }

    override fun trabajar() {
        println("$nombre está programando en $lenguaje ")
    }
}

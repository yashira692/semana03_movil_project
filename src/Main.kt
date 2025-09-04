fun main() {
    println("Sistema de Empresa")

    val gerente = Gerente("Laura Gómez", 40, 8500.0, "Tecnología")
    val dev1 = Desarrollador("Carlos Pérez", 28, 4500.0, "Kotlin")
    val dev2 = Desarrollador("Ana Torres", 25, 4200.0, "Python")

    val empleados: List<Empleado> = listOf(gerente, dev1, dev2)

    println("\n--- Información de Empleados ---")
    empleados.forEach { it.mostrarInfo() }

    println("\n--- Acciones de Empleados ---")
    (empleados[0] as Gerente).trabajar()
    (empleados[1] as Desarrollador).trabajar()
    (empleados[2] as Desarrollador).trabajar()
}

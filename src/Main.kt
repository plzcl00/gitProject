data class Empleado(val nombre: String, val edad:Int){
    companion object{
        fun aniadirEmpleado(empleado:Empleado, lista: MutableList<Empleado>){
            lista.add(empleado);
        }
    }
}
fun main(){
    var empleado1: Empleado = Empleado("Pepito", 43);
    var empleado2: Empleado = Empleado("Rocío", 30);
    var empleado3: Empleado = Empleado("María", 21);

    var listaEmpleados: MutableList<Empleado> = mutableListOf(empleado1, empleado2);
    Empleado.aniadirEmpleado(empleado3, listaEmpleados);
    listaEmpleados.forEach{ println(it)};
}
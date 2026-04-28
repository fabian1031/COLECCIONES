public class Main {
    public static void main(String[] args) {

        // --- Ejercicio 1 ---
        ListaTareas lista = new ListaTareas();
        lista.agregarTarea("Estudiar Java");
        lista.agregarTarea("Hacer ejercicio");
        lista.agregarTarea("Leer un libro");
        lista.mostrarTareas();
        lista.completarTarea("Hacer ejercicio");
        System.out.println("Pendientes: " + lista.totalPendientes());

        // --- Ejercicio 2 ---
        BibliotecaLibros biblioteca = new BibliotecaLibros();
        biblioteca.agregarLibro("la cancion de aquiles");
        biblioteca.agregarLibro("tulipanes de marte");
        biblioteca.agregarLibro("la cancion de aquiles"); // duplicado
        biblioteca.mostrarLibros();
        biblioteca.verificarLibro("la cancion de aquiles");
        biblioteca.verificarLibro("Harry Potter");   // no existe
        System.out.println("Total libros: " + biblioteca.totalLibros());

        // --- Ejercicio 3 ---
        DirectorioTrabajadores directorio = new DirectorioTrabajadores();
        directorio.agregarTrabajador("Ana", 3500000);
        directorio.agregarTrabajador("Luis", 4200000);
        directorio.agregarTrabajador("María", 3800000);
        directorio.mostrarTrabajadores();
        directorio.actualizarSalario("Luis", 4500000);
        System.out.println("Salario promedio: $" + directorio.salarioPromedio());
    }
}
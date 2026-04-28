import java.util.ArrayList;

public class ListaTareas {
    private ArrayList<String> tareas = new ArrayList<>();

    public void agregarTarea(String tarea) {
        tareas.add(tarea);
        System.out.println("tarea agregada: " + tarea);
    }

    public void mostrarTareas() {
        System.out.println("==tareas pendientes==");
        for (String tarea : tareas) {
            System.out.println("• " + tarea);
        }
    }

    public void completarTarea(String tarea) {
        if (tareas.contains(tarea)) {
            tareas.remove(tarea);
            System.out.println("tarea completada: " + tarea);
        } else {
            System.out.println("la tarea no existe: " + tarea);
        }
    }

    public int totalPendientes() {
        return tareas.size();
    }

    public static void main(String[] args) {
        ListaTareas lista = new ListaTareas();

        lista.agregarTarea("estudiar Java");
        lista.agregarTarea("hacer ejercicio");
        lista.agregarTarea("leer un libro");

        lista.mostrarTareas();
        lista.completarTarea("hacer ejercicio");

        System.out.println("total pendientes: " + lista.totalPendientes());
    }
}

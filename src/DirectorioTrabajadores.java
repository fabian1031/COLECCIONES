import java.util.HashMap;
import java.util.Map;

public class DirectorioTrabajadores {


    private HashMap<String, Double> trabajadores = new HashMap<>();


    public void agregarTrabajador(String nombre, double salario) {
        trabajadores.put(nombre, salario);
        System.out.println("Trabajador agregado: " + nombre + " - $" + salario);
    }


    public void mostrarTrabajadores() {
        System.out.println("==Directorio de Trabajadores==");
        for (Map.Entry<String, Double> entry : trabajadores.entrySet()) {
            System.out.println("• " + entry.getKey() + " - $" + entry.getValue());
        }
    }


    public void actualizarSalario(String nombre, double nuevoSalario) {
        if (trabajadores.containsKey(nombre)) {
            trabajadores.put(nombre, nuevoSalario);
            System.out.println("Salario actualizado: " + nombre + " - $" + nuevoSalario);
        } else {
            System.out.println("Trabajador no encontrado: " + nombre);
        }
    }


    public double salarioPromedio() {
        double total = 0;
        for (double salario : trabajadores.values()) {
            total += salario;
        }
        return total / trabajadores.size();
    }


    public static void main(String[] args) {
        DirectorioTrabajadores directorio = new DirectorioTrabajadores();

        directorio.agregarTrabajador("Ana", 3500000);
        directorio.agregarTrabajador("Luis", 4200000);
        directorio.agregarTrabajador("Maria", 3800000);

        directorio.mostrarTrabajadores();

        directorio.actualizarSalario("Luis", 4500000);
        directorio.actualizarSalario("Carlos", 3000000); // no existe

        System.out.println("Salario promedio: $" + directorio.salarioPromedio());
    }
}
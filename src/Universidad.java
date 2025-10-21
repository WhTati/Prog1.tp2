import java.util.Arrays;
import java.util.Comparator;

public class Universidad {
    private String nombre;
    private String direccion;
    private Estudiante[] estudiantes;

    public Universidad(String nombre, String direccion, Estudiante[] estudiantes) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.estudiantes = estudiantes;
    }

    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public Estudiante[] getEstudiantes() { return estudiantes; }

    @Override
    public String toString() {
        return "Universidad: " + nombre + " - Dirección: " + direccion;
    }

    public void ordenarEstudiantesPorApellido() {
        if (estudiantes == null || estudiantes.length <= 1) return;

        int n = estudiantes.length;
        for (int i = 0; i < n - 1; i++) {
            int indiceMinimo = i;
            for (int j = i + 1; j < n; j++) {
                if (estudiantes[j].getApellido().compareToIgnoreCase(estudiantes[indiceMinimo].getApellido()) < 0) {
                    indiceMinimo = j;
                }
            }
            if (indiceMinimo != i) {
                Estudiante temp = estudiantes[i];
                estudiantes[i] = estudiantes[indiceMinimo];
                estudiantes[indiceMinimo] = temp;
            }
        }
    }

    public static int busquedaBinariaEstudiantes(Estudiante[] estudiantes, String apellido) {
        if (estudiantes == null || estudiantes.length == 0) return -1;

        Arrays.sort(estudiantes, Comparator.comparing(Estudiante::getApellido, String.CASE_INSENSITIVE_ORDER));

        int inicio = 0, fin = estudiantes.length - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            int cmp = estudiantes[medio].getApellido().compareToIgnoreCase(apellido);
            if (cmp == 0) return medio;
            else if (cmp < 0) inicio = medio + 1;
            else fin = medio - 1;
        }

        return -1;
    }
}


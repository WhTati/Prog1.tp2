import java.util.Comparator;

public class Universidad {
    private String nombre;
    private String direccion;
    private ListaEnlazada<Estudiante> estudiantes;

    public Universidad(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.estudiantes = new ListaEnlazada<>();
    }

    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }

    public void agregarEstudiante(Estudiante nuevoEstudiante) {
        if (nuevoEstudiante == null) return;

        Comparator<Estudiante> comparadorApellido = new Comparator<Estudiante>() {
            @Override
            public int compare(Estudiante e1, Estudiante e2) {
                return e1.getApellido().compareToIgnoreCase(e2.getApellido());
            }
        };

        estudiantes.insertarOrdenado(nuevoEstudiante, comparadorApellido);
    }

    public void mostrarEstudiantes() {
        System.out.println("Estudiantes en " + nombre + ":");
        Nodo<Estudiante> actual = estudiantes.getCabeza();
        while (actual != null) {
            System.out.println(actual.dato);
            actual = actual.siguiente;
        }
    }

    public Estudiante busquedaBinariaPorApellido(String apellidoBuscado) {
        if (estudiantes.esVacia()) return null;

        Object[] arregloObjetos = estudiantes.convertirAArray();
        
        int inicio = 0;
        int fin = arregloObjetos.length - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            Estudiante estudianteMedio = (Estudiante) arregloObjetos[medio];
            
            int comparacion = estudianteMedio.getApellido().compareToIgnoreCase(apellidoBuscado);

            if (comparacion == 0) {
                return estudianteMedio;
            } else if (comparacion < 0) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Universidad: " + nombre + " - Dirección: " + direccion;
    }
}

public class Estudiante extends Persona implements MiembroUniversidad {
    private String carrera;
    private float promedio;
    private ListaEnlazada<Materia> materias;

    public Estudiante(String nombre, String apellido, int edad, String documento, String carrera, float promedio) {
        super(nombre, apellido, edad, documento);
        this.carrera = carrera;
        this.promedio = promedio;
        this.materias = new ListaEnlazada<>();
    }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
    
    public float getPromedio() { return promedio; }
    
    public ListaEnlazada<Materia> getMaterias() { return materias; }

    public void agregarMateria(Materia m) {
        if (m != null) materias.agregar(m);
    }

    
    public void calcularPromedio() {
        this.promedio = (float) calcularPromedioRecursivo(materias.getCabeza(), 0, 0.0);
    }

    private double calcularPromedioRecursivo(Nodo<Materia> actual, int contador, double suma) {
        if (actual == null) {
            return contador == 0 ? 0 : suma / contador;
        }
        return calcularPromedioRecursivo(actual.siguiente, contador + 1, suma + actual.dato.getCalificacion());
    }

    @Override
    public String obtenerRol() { return "Estudiante"; }

    @Override
    public String obtenerInformacionCompleta() {
        return "Estudiante: " + getNombre() + " " + getApellido() + " - Carrera: " + carrera + " - Promedio: " + promedio;
    }

    @Override
    public String toString() {
        return super.toString() + " - Carrera: " + carrera + " - Promedio: " + promedio;
    }
}
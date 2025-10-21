import java.util.ArrayList;

public class Estudiante extends Persona {
    private String carrera;
    private float promedio;
    private ArrayList<Materia> materias;

    public Estudiante(String nombre, String apellido, int edad, String documento, String carrera, float promedio) {
        super(nombre, apellido, edad, documento);
        this.carrera = carrera;
        this.promedio = promedio;
        this.materias = new ArrayList<>();
    }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public float getPromedio() { return promedio; }
    public void setPromedio(float promedio) { this.promedio = promedio; }

    public ArrayList<Materia> getMaterias() { return materias; }

    public void agregarMateria(Materia m) {
        if (m != null) materias.add(m);
    }

    public void calcularPromedio() {
        if (materias.isEmpty()) {
            promedio = 0;
            return;
        }
        float suma = 0;
        for (Materia m : materias) {
            suma += m.getCalificacion();
        }
        promedio = suma / materias.size();
    }

    public static double calcularPromedioRecursivo(Materia[] materias, int indice) {
        if (materias == null || materias.length == 0 || indice == materias.length) return 0;
        if (indice == materias.length - 1) return materias[indice].getCalificacion();
        return materias[indice].getCalificacion() + calcularPromedioRecursivo(materias, indice + 1);
    }

    public double calcularPromedioIterativo() {
        if (materias.isEmpty()) return 0;
        float suma = 0;
        for (Materia m : materias) suma += m.getCalificacion();
        return suma / materias.size();
    }

    @Override
    public String toString() {
        return super.toString() + " - Carrera: " + carrera + " - Promedio: " + promedio;
    }
}


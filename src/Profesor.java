import java.util.ArrayList;

public class Profesor extends Persona {
    private String especialidad;
    private int aniosExperiencia;
    private ArrayList<Materia> materiasAsignadas;

    public Profesor(String nombre, String apellido, int edad, String documento, String especialidad, int aniosExperiencia) {
        super(nombre, apellido, edad, documento);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
        this.materiasAsignadas = new ArrayList<>();
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public int getAniosExperiencia() { return aniosExperiencia; }
    public void setAniosExperiencia(int aniosExperiencia) { this.aniosExperiencia = aniosExperiencia; }

    public void asignarMateria(Materia m) {
        if (m != null) {
            materiasAsignadas.add(m);
            m.setProfesor(this);
        }
    }

    @Override
    public String toString() {
        return super.toString() + " - Especialidad: " + especialidad;
    }
}

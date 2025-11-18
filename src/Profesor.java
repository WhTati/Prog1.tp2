public class Profesor extends Persona implements MiembroUniversidad {
    private String especialidad;
    private int aniosExperiencia;
    private ListaEnlazada<Materia> materiasAsignadas;

    public Profesor(String nombre, String apellido, int edad, String documento, String especialidad, int aniosExperiencia) {
        super(nombre, apellido, edad, documento);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
        this.materiasAsignadas = new ListaEnlazada<>();
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public int getAniosExperiencia() { return aniosExperiencia; }
    public void setAniosExperiencia(int aniosExperiencia) { this.aniosExperiencia = aniosExperiencia; }

    public void asignarMateria(Materia m) {
        if (m != null) {
            materiasAsignadas.agregar(m);
            m.setProfesor(this);
        }
    }

    @Override
    public String obtenerRol() { return "Docente"; }

    @Override
    public String obtenerInformacionCompleta() {
        return "Profesor: " + getNombre() + " " + getApellido() + " - Especialidad: " + especialidad;
    }

    @Override
    public String toString() {
        return super.toString() + " - Especialidad: " + especialidad;
    }
}
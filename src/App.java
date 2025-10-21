public class App {
    public static void main(String[] args) {

        Estudiante est1 = new Estudiante("Juan", "Perez", 20, "1111", "Ingeniería", 0);
        Estudiante est2 = new Estudiante("Maria", "Gomez", 22, "2222", "Medicina", 0);
        Estudiante est3 = new Estudiante("Luis", "Lopez", 21, "3333", "Ingeniería", 0);
        Estudiante est4 = new Estudiante("Ana", "Martinez", 23, "4444", "Arquitectura", 0);

        Estudiante[] estudiantes = {est1, est2, est3, est4};
        Universidad uni = new Universidad("UTN", "Av. Siempre Viva 123", estudiantes);

        System.out.println("Antes de ordenar:");
        for (Estudiante e : estudiantes) System.out.println(e);

        uni.ordenarEstudiantesPorApellido();

        System.out.println("\nDespués de ordenar por apellido:");
        for (Estudiante e : estudiantes) System.out.println(e);

        // Búsqueda binaria
        String apellidoBuscado = "Martinez";
        int indice = Universidad.busquedaBinariaEstudiantes(estudiantes, apellidoBuscado);
        if (indice != -1) {
            System.out.println("\nEstudiante encontrado: " + estudiantes[indice]);
        } else {
            System.out.println("\nEstudiante con apellido " + apellidoBuscado + " no encontrado.");
        }
    }
}

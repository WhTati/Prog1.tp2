public class App {
    public static void main(String[] args) {
        System.out.println("--- Sistema Universitario (Versión Final) ---");

        Universidad uni = new Universidad("UTN", "Campus Central");

        uni.agregarEstudiante(new Estudiante("Carlos", "Zavala", 22, "444", "Sistemas", 0));
        uni.agregarEstudiante(new Estudiante("Ana", "Arrieta", 20, "111", "Química", 0));
        uni.agregarEstudiante(new Estudiante("Beto", "Benitez", 21, "222", "Física", 0));

        System.out.println("\nListado de estudiantes (Ordenado automáticamente):");
        uni.mostrarEstudiantes();

        String buscado = "Benitez";
        System.out.println("\nBuscando a: " + buscado + " (Binaria con array)...");
        Estudiante encontrado = uni.busquedaBinariaPorApellido(buscado);
        
        if (encontrado != null) {
            System.out.println("¡Encontrado! " + encontrado.obtenerInformacionCompleta());
            
            System.out.println("\nCalculando promedio recursivo...");
            encontrado.agregarMateria(new Materia("Matemática", "M1", 4, 9.0f));
            encontrado.agregarMateria(new Materia("Programación", "P1", 4, 8.0f));
            
            encontrado.calcularPromedio();
            System.out.println("Promedio final: " + encontrado.getPromedio());
        } else {
            System.out.println("No se encontró al estudiante.");
        }
    }
}
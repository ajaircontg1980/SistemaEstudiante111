public class Estudiante {

    String nombre;
    double calificacion;

    public Estudiante(String nombre, double calificacion) {
        this.nombre = nombre;
        this.calificacion = calificacion;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Calificación: " + calificacion);
    }

    public boolean aprobo() {
        return calificacion >= 70;
    }
}
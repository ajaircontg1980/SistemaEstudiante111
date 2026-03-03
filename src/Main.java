public class Main {
    public static void main(String[] args) {

        Estudiante est1 = new Estudiante("Ana", 85);
        Estudiante est2 = new Estudiante("Luis", 60);

        est1.mostrarInfo();
        System.out.println("¿Aprobó? " + est1.aprobo());

        System.out.println("-----");

        est2.mostrarInfo();
        System.out.println("¿Aprobó? " + est2.aprobo());
    }
}
public class Main {
    public static void main(String[] args) {
        CentroCopias centro = new CentroCopias();
        Estudiante[] estudiantes = new Estudiante[5];
        Thread[] hilos = new Thread[5];

        // Creamos e iniciamos los 5 hilos
        for (int i = 0; i < 5; i++) {
            estudiantes[i] = new Estudiante(i, centro);
            hilos[i] = new Thread(estudiantes[i]);
            hilos[i].start();
        }

        // El programa debe durar 20 segundos
        try {
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Finalización correcta de los hilos
        System.out.println("\n--- FINALIZANDO SIMULACIÓN ---");
        for (int i = 0; i < 5; i++) {
            estudiantes[i].detener();
            hilos[i].interrupt(); // Por si están en wait() o sleep()
        }

        // Mostrar resultados finales
        for (int i = 0; i < 5; i++) {
            System.out.println("Estudiante " + i + " hizo copias " + estudiantes[i].getContadorCopias() + " veces");
        }
    }
}
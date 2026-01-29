import java.util.Random;

public class Estudiante implements Runnable { // Implementamos Runnable como pide el enunciado
    private final String nombre;
    private final CentroCopias centro;
    private int contadorCopias = 0;
    private final Random random = new Random();
    // Volatile para que el hilo sepa cuándo parar desde el Main
    private volatile boolean ejecutando = true;

    public Estudiante(int id, CentroCopias centro) {
        this.nombre = "Estudiante " + id;
        this.centro = centro;
    }

    public void detener() {
        this.ejecutando = false;
    }

    public int getContadorCopias() {
        return contadorCopias;
    }

    @Override
    public void run() {
        try {
            while (ejecutando) {
                // 1. Estudia (Tiempo aleatorio)
                System.out.println(nombre + " está estudiando");
                Thread.sleep(random.nextInt(2000) + 1000);

                // 2 y 3. Va al centro y solicita máquina
                System.out.println(nombre + " solicita máquina");
                int maquinaAsignada = centro.solicitarMaquina(nombre);

                // 4. Hace las copias
                System.out.println(nombre + " usa máquina " + maquinaAsignada);
                Thread.sleep(random.nextInt(1500) + 500); // Simulamos el tiempo de copiado

                contadorCopias++;

                // 5. Libera y vuelve a estudiar
                centro.liberarMaquina(maquinaAsignada, nombre);
            }
        } catch (InterruptedException e) {
            System.out.println(nombre + " interrumpido.");
            Thread.currentThread().interrupt();
        }
    }
}

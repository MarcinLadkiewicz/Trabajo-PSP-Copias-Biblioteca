import java.util.Arrays;

public class CentroCopias {
    private static final int NUM_MAQUINAS = 2;
    private boolean[] maquinasLibres = new boolean[NUM_MAQUINAS];

    public CentroCopias() {
        // Inicialmente todas las máquinas están libres (true)
        Arrays.fill(maquinasLibres, true);
    }

    // Método sincronizado para pedir una máquina
    public synchronized int solicitarMaquina(String nombreEstudiante) throws InterruptedException {
        int idMaquina = -1;

        // Mientras no haya máquinas, el hilo espera (no es un bucle infinito vacío)
        while ((idMaquina = obtenerMaquinaLibre()) == -1) {
            System.out.println(nombreEstudiante + " espera, no hay máquinas libres.");
            wait(); // El estudiante se bloquea hasta que alguien libere una máquina
        }

        maquinasLibres[idMaquina] = false; // Ocupamos la máquina
        return idMaquina;
    }

    // Método sincronizado para liberar la máquina
    public synchronized void liberarMaquina(int idMaquina, String nombreEstudiante) {
        maquinasLibres[idMaquina] = true;
        System.out.println(nombreEstudiante + " termina y libera máquina " + idMaquina);
        notifyAll(); // Avisamos a los que están en wait() de que ya hay un sitio libre
    }

    private int obtenerMaquinaLibre() {
        for (int i = 0; i < NUM_MAQUINAS; i++) {
            if (maquinasLibres[i]) return i;
        }
        return -1;
    }
}

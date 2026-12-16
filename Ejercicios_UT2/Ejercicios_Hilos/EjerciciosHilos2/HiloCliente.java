package Ejercicios2.Ejercicio1;

public class HiloCliente extends Thread {
    private int numCli;
    private Cola cola;

    public HiloCliente(int numCli, Cola cola) {
        this.numCli = numCli;
        this.cola = cola;
    }

    public void run() {
        cola.get(numCli);

    }

    public int getNumCli() {
        return numCli;
    }
}

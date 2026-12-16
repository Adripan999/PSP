package Ejercicios2.Ejercicio1;

import static java.lang.Thread.sleep;

public class Caja extends Thread{
    // private Cola cola;
    private volatile boolean estaDisponible;
    private int numCaja;
    private Cola cola;

    public Caja(int numCaja, Cola cola) {
        this.numCaja = numCaja;
        this.cola = cola;
        estaDisponible = true;
    }

    public void run() {
        while (estaDisponible) {
            int numCliente = cola.put(numCaja);
            System.out.println("Caja " + numCaja + " atendiendo al cliente " + numCliente);
            try {
                sleep(5000);
            } catch (InterruptedException e) {
            }
            System.out.println("Caja " + numCaja + " terminó con el cliente " + numCliente);
        }
    }

    public int getNumCaja() {
        return numCaja;
    }

    public void setEstaDisponible(boolean estaDisponible) {
        this.estaDisponible = estaDisponible;
    }
}

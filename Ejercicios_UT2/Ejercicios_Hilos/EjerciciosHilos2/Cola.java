package Ejercicios2.Ejercicio1;


public class Cola {
    private int numCaja;
    private int numCliente;
    private String estado = "libre"; // PUEDE SER LIBRE, ESPERANDO U OCUPADA

    public synchronized int get(int numCliente) {
        // Queda a la espera hasta que la cola se llene ("mientras cola vacía espero en wait()")
        while (!estado.equals("esperando")) {
            try {
                wait();
            } catch (InterruptedException e) { }
        }
        //Una vez hay valor disponible se devuelve
        this.numCliente = numCliente;
        estado = "ocupada"; // Este estado vacio simboliza que esta pasando el id de cliente a la caja
        notifyAll();
        return numCaja;
    }


    public synchronized int put(int numCaja) {
        // Queda a la espera hasta que la cola se vacíe ("mientras haya datos en la cola espero en wait()")
        while (!estado.equals("libre")) {
            try {
                wait();
            } catch (InterruptedException e) { }
        }
        this.numCaja = numCaja;

        estado = "esperando";
        notifyAll();

        // PARA ESPERAR A QUE EL CLIENTE NOTIFIQUE Y SE LEA SU ID ANTES DE MANDAR QUE SE ESCRIBA EN SU RUN
        while (estado.equals("esperando")) {
            try {
                wait();
            } catch (InterruptedException e) { }
        }

        estado = "libre"; // La caja ya recogió al cliente y deja el mostrador "libre"
        notifyAll();
        return numCliente;
    }



}

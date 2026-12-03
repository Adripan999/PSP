public class HiloParImparEjecutar{
    public static void main(String[] args) {
        Thread hiloPar = new Thread(new HiloParImpar(1), "par");
        Thread hiloImpar = new Thread(new HiloParImpar(2), "impar");

        hiloPar.start();
        hiloImpar.start();
    }
}

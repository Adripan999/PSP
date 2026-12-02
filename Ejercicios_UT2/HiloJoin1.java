public class HiloJoin1 extends Thread  
{    
    public void run()  
    {    
        for(int i=1; i<=25; i++)  
        {    
            System.out.println("Soy el thread con id "+getName()+"-"+i);    
        }    
    }    
    public static void main(String args[])  
    {   
        // Se crean los hilos
        HiloJoin1 t1 = new HiloJoin1();    
        HiloJoin1 t2 = new HiloJoin1();    
        HiloJoin1 t3 = new HiloJoin1();   

        // Inicio de ejecución del thread t1 
        t1.start();   
        
        
        // t1 invoca a join -> el siguiente hilo comenzará cuando t1 haya finalizado/muerto
        try  
        {    
            t1.join();    
        }catch(Exception e){System.out.println(e);}    
        
        // Inicio de ejecución de los thread t2 y t3
        t2.start();   
        t3.start();    
    }  
}


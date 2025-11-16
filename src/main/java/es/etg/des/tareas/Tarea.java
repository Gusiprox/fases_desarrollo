package es.etg.des.tareas;

public abstract class Tarea implements Runnable{

    final int MULTIPLICADOR_A_SEGUNDOS = 1000;

    protected int tiempoEspera;
    protected String nombre;

    @Override
    public void run(){
        
        String mgs = String.format("He terminado como %s",nombre);

        try {
            Thread.sleep(tiempoEspera * MULTIPLICADOR_A_SEGUNDOS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(mgs);
    }
    
}

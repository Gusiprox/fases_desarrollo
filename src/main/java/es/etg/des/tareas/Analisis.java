package es.etg.des.tareas;

public class Analisis extends Tarea{
    
    final int TIEMPO_ESPERA = 3;
    final String NOMBRE = "Analisis";

    public Analisis(){

        super.nombre = NOMBRE;
        super.tiempoEspera = TIEMPO_ESPERA;
    }
}

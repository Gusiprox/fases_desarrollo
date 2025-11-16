package es.etg.des.tareas;

public class Codificacion extends Tarea{
    
    final int TIEMPO_ESPERA = 1;
    final String NOMBRE = "Codificación";

    public Codificacion(){

        super.nombre = NOMBRE;
        super.tiempoEspera = TIEMPO_ESPERA;
    }
}

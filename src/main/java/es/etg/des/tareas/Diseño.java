package es.etg.des.tareas;

public class Diseño extends Tarea{
    
    final int TIEMPO_ESPERA = 2;
    final String NOMBRE = "Diseño";

    public Diseño(){

        super.nombre = NOMBRE;
        super.tiempoEspera = TIEMPO_ESPERA;
    }
}

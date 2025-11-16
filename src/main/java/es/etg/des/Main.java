package es.etg.des;

import es.etg.des.tareas.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Thread analisis = new Thread(new Analisis());
        Thread diseño = new Thread(new Diseño());
        Thread codificacion = new Thread(new Codificacion());
        Thread pruebas = new Thread(new Pruebas());


        analisis.start();
        diseño.start();

        analisis.join();
        diseño.join();

        codificacion.start();
        codificacion.join();

        pruebas.start();
    }
}
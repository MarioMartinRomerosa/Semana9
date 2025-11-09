package Semana9;

public class EjemploTareas {

    // Método que lanza tareas concurrentes
    public static void iniciarTareas() {
        // Tarea 1: imprimir números
        Thread numeros = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Número: " + i);
                try {
                    Thread.sleep(500); // pausa medio segundo
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // Tarea 2: imprimir letras
        Thread letras = new Thread(() -> {
            for (char c = 'A'; c <= 'E'; c++) {
                System.out.println("Letra: " + c);
                try {
                    Thread.sleep(700); // pausa un poco más larga
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // Iniciar ambas tareas concurrentemente
        numeros.start();
        letras.start();
    }

    public static void main(String[] args) {
        System.out.println("Iniciando tareas concurrentes...");
        iniciarTareas();
    }
}

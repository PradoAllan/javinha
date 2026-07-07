package aula67;

public class Threads extends Thread {

    private int id;
    private long tempo;
    private Integer counter;

    public Threads(int id, int tempo, Integer counter) {
        this.id = id;
        this.tempo = tempo;
        this.counter = counter;
        start();
    }

    private void add() {
        System.out.println("Thread: " + this.id + " added 1");
        counter++;
    }

    @Override
    public void run() {
        System.out.println("Thread " + this.id + " Executando...");

//        for (int i = 0; i < 10; i++) {
//            System.out.println("Thread: " + this.id + " contador: " + i);
//            try {
//                Thread.sleep(this.tempo);
//            } catch (InterruptedException error) {
//                error.getMessage();
//            }
//        }

        add();
        add();

        System.out.println("Final: " + counter);

    }


}

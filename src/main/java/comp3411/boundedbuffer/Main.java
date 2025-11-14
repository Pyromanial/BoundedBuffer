package comp3411.boundedbuffer;

/**
 *
 * @author kyle
 */

public class Main {
    public static void main(String[] args) {
        BoundedBuffer buffer = new BoundedBuffer();

        Producer prod = new Producer(buffer);
        Consumer cons = new Consumer(buffer);

        Thread prodThread = new Thread(prod);
        Thread consThread = new Thread(cons);

        prodThread.start();
        consThread.start();

        try{prodThread.join();}
        catch(InterruptedException ie) {}

        try{consThread.join();}
        catch(InterruptedException ie) {}

        System.out.println(cons.test);
    }
}
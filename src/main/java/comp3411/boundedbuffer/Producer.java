package comp3411.boundedbuffer;

/**
 *
 * @author kyle
 */

public class Producer implements Runnable {

    private final BoundedBuffer dest;

    private final String toPrint = "Hello World!";
    private int prntIndx = 0;

    @Override public void run()
    {
        for (int i = 0; i < 12000; i++) {
            dest.write(toPrint.charAt(prntIndx));
            prntIndx = (prntIndx + 1) % 12;
        }
    }

    Producer(BoundedBuffer dest) {
        this.dest = dest;
    }
}
package comp3411.boundedbuffer;

/**
 *
 * @author kyle
 */

public class Consumer implements Runnable {

    private final BoundedBuffer dest;
    public String test = "Result: ";

    @Override public void run()
    {
        for (int i = 0; i < 12000; i++) {
            test += dest.read();
        }
    }

    Consumer(BoundedBuffer dest) {
        this.dest = dest;
    }
}
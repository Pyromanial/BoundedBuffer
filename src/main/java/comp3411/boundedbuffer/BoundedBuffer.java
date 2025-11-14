/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package comp3411.boundedbuffer;

/**
 *
 * @author kyle
 */
public class BoundedBuffer {

    private final int BUFFER_SIZE = 5;
    private char[] buffer = new char[BUFFER_SIZE];

     private int count = 0;
     private int index = 0;
     private int outdex = 0;


    synchronized public void write(char toWrite)
    {
        while (count == BUFFER_SIZE)
        {
            try{ wait(); }
            catch(InterruptedException ie){}
        }

        synchronized (this)
        {
            buffer[index] = toWrite;
            count++;

            notify();
        }

        index = (index + 1) % BUFFER_SIZE;
    }

    synchronized public char read()
    {
        char toRead;

        while (count == 0)
        {
            try{ wait(); }
            catch(InterruptedException ie){}
        }

        synchronized (this)
        {
            toRead = buffer[outdex];
            count--;

            notify();
        }

        outdex = (outdex + 1) % BUFFER_SIZE;

        return toRead;
    }
}

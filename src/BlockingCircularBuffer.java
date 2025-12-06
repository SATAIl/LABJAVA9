public class BlockingCircularBuffer {
    private final String[] buffer;
    private int head = 0;
    private int tail = 0;
    private int count = 0;

    public BlockingCircularBuffer(int size) {
        buffer = new String[size];
    }

    public synchronized void put(String item) throws InterruptedException {
        while (count == buffer.length) {
            wait(); // буфер повний
        }
        buffer[tail] = item;
        tail = (tail + 1) % buffer.length;
        count++;
        notifyAll();
    }

    public synchronized String take() throws InterruptedException {
        while (count == 0) {
            wait(); // буфер порожній
        }
        String item = buffer[head];
        head = (head + 1) % buffer.length;
        count--;
        notifyAll();
        return item;
    }
}

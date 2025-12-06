public class Main2 {
    public static void main(String[] args) throws Exception {

        BlockingCircularBuffer buffer1 = new BlockingCircularBuffer(20);
        BlockingCircularBuffer buffer2 = new BlockingCircularBuffer(20);

        for (int i = 0; i < 5; i++) {
            final int id = i;
            Thread t = new Thread(() -> {
                int n = 0;
                while (true) {
                    try {
                        buffer1.put("Потік №" + id + " згенерував повідомлення " + (n++));
                    } catch (InterruptedException ignored) {}
                }
            });
            t.setDaemon(true);
            t.start();
        }

        for (int i = 0; i < 2; i++) {
            final int id = i;
            Thread t = new Thread(() -> {
                while (true) {
                    try {
                        String msg = buffer1.take();
                        buffer2.put("Потік №" + id + " переклав повідомлення: " + msg);
                    } catch (InterruptedException ignored) {}
                }
            });
            t.setDaemon(true);
            t.start();
        }

        // 3) main — читає 100 повідомлень
        for (int i = 0; i < 100; i++) {
            String out = buffer2.take();
            System.out.println(out);
        }

        System.out.println("\nГотово. Програма завершується.");
    }
}

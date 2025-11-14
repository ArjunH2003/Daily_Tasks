package Thread;

class Download implements Runnable {
    private int id;
    private int delay;

    public Download(int id, int delay) {
        this.id = id;
        this.delay = delay;
    }

    public void run() {
        try {
            Thread.sleep(delay);
            System.out.println("Chunk " + id + " downloaded.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class Downloader {

    public static void main(String[] args) throws InterruptedException {

        int chunks = 5;
        Thread[] threads = new Thread[chunks];

        for (int i = 0; i < chunks; i++) {
            threads[i] = new Thread(new Download(i + 1, 1000 * (i + 1)));
            threads[i].start();
        }

        for (int i = 0; i < chunks; i++) {
            threads[i].join();
        }

        System.out.println("Download complete");
    }
}

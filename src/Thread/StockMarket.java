package Thread;

import java.util.*;

class Stock implements Runnable {
    private String name;
    private double price;
    private Random rnd = new Random();

    public Stock(String name, double startPrice) {
        this.name = name;
        this.price = startPrice;
    }

    public void run() {
        for (int i = 0; i < 10; i++) {
            price += (rnd.nextDouble() - 0.5) * 2;
            try {
                Thread.sleep(1500 + rnd.nextInt(2000));
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }
}

public class StockMarket {

    public static void main(String[] args) throws InterruptedException {

        List<Stock> stocks = Arrays.asList(
                new Stock("TATA", 1500),
                new Stock("INFOSYS", 2800),
                new Stock("NIPPON", 700)
        );

        List<Thread> threads = new ArrayList<>();
        for (Stock s : stocks) {
            Thread t = new Thread(s);
            threads.add(t);
            t.start();
        }

        boolean running = true;
        while (running) {
            System.out.println("Current prices:");
            for (Stock s : stocks) {
                System.out.printf("%s: %.2f  ", s.getName(), s.getPrice());
            }
            System.out.println();

            Thread.sleep(2000);

            running = false;
            for (Thread t : threads) {
                if (t.isAlive()) {
                    running = true;
                    break;
                }
            }
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Stock simulation finished.");
    }
}

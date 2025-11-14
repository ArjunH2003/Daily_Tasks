package Thread;

public class FoodDelivery {

    public static void main(String[] args) {

        Thread statusThread = new Thread(new Runnable() {
            public void run() {
                String[] statuses = {"Received", "Preparing", "Out for delivery", "Near you", "Delivered"};
                for (int i = 0; i < statuses.length; i++) {
                    System.out.println("Status: " + statuses[i]);
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        break;
                    }
                }
            }
        });

        Thread etaThread = new Thread(new Runnable() {
            public void run() {
                int eta = 30;
                while (eta > 0) {
                    System.out.println("Estimated delivery time: " + eta + " min");
                    eta -= 5;
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        break;
                    }
                }
            }
        });

        statusThread.start();
        etaThread.start();

        try {
            statusThread.join();
            etaThread.join();
        } catch (InterruptedException e) {}

        System.out.println("Delivery flow ended.");
    }
}

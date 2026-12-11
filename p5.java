package JavaLabPlan;

class Counter {
    int count = 0;

    void incrementWithoutSync() {
        count++;
    }

    synchronized void incrementWithSync() {
        count++;
    }
}

public class p5 {
    public static void main(String[] args) throws InterruptedException {
        Counter normalCounter = new Counter();

        Thread first = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                normalCounter.incrementWithoutSync();
            }
        });

        Thread second = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                normalCounter.incrementWithoutSync();
            }
        });

        first.start();
        second.start();
        first.join();
        second.join();

        System.out.println("Count without synchronization: " + normalCounter.count);

        Counter synchronizedCounter = new Counter();

        Thread third = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                synchronizedCounter.incrementWithSync();
            }
        });

        Thread fourth = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                synchronizedCounter.incrementWithSync();
            }
        });

        third.start();
        fourth.start();
        third.join();
        fourth.join();

        System.out.println("Count with synchronization: " + synchronizedCounter.count);
    }
}

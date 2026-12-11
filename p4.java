package JavaLabPlan;

public class p4 {
    public static void main(String[] args) {
        Thread worker = new Thread(() -> {
            try {
                System.out.println("Worker thread has started.");
                Thread.sleep(1500);
                System.out.println("Worker thread has finished.");
            } catch (InterruptedException e) {
                System.out.println("Worker thread was interrupted.");
            }
        });

        System.out.println("State before start: " + worker.getState());

        worker.start();

        try {
            Thread.sleep(200);
            System.out.println("State while working: " + worker.getState());

            worker.join();
            System.out.println("State after completion: " + worker.getState());
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted.");
        }

        Thread backgroundTask = new Thread(() -> {
            while (true) {
                System.out.println("Background daemon thread is running.");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    return;
                }
            }
        });

        backgroundTask.setDaemon(true);
        backgroundTask.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Is daemon: " + backgroundTask.isDaemon());
        System.out.println("Priority: " + backgroundTask.getPriority());

        backgroundTask.start();

        try {
            Thread.sleep(1200);
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted.");
        }

        System.out.println("Main method is ending.");
    }
}

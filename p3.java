package JavaLabPlan;

class NumberTask extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " - " + i);

            try {
                Thread.sleep(700);
            } catch (InterruptedException e) {
                System.out.println(getName() + " was interrupted.");
                return;
            }
        }
    }
}

public class p3 {
    public static void main(String[] args) {
        NumberTask first = new NumberTask();
        NumberTask second = new NumberTask();
        NumberTask third = new NumberTask();

        first.setName("First thread");
        second.setName("Second thread");
        third.setName("Third thread");

        first.start();
        second.start();
        third.start();

        try {
            Thread.sleep(1200);

            System.out.println("Sending interrupt to the third thread.");
            third.interrupt();

            first.join();
            second.join();

            System.out.println("First and second threads have finished.");
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted.");
        }
    }
}

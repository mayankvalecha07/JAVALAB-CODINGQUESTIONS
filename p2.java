package JavaLabPlan;

class MyThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " is running: " + i);
        }
    }
}

class MyRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " is running: " + i);
        }
    }
}

public class p2 {
    public static void main(String[] args) {
        MyThread firstThread = new MyThread();
        firstThread.setName("Thread class task");

        Thread secondThread = new Thread(new MyRunnable(), "Runnable task");

        firstThread.start();
        secondThread.start();
    }
}

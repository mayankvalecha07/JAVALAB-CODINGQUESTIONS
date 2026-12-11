package JavaLabPlan;

class SharedTasks {
    void firstTask() {
        System.out.println(Thread.currentThread().getName() + " is doing some work.");

        synchronized (this) {
            for (int i = 1; i <= 5; i++) {
                System.out.println("First task, step " + i);
            }
        }
    }

    void secondTask() {
        System.out.println(Thread.currentThread().getName() + " is doing some other work.");

        synchronized (this) {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Second task, step " + i);
            }
        }
    }
}

public class p6 {
    public static void main(String[] args) {
        SharedTasks tasks = new SharedTasks();

        Thread first = new Thread(tasks::firstTask, "Thread A");
        Thread second = new Thread(tasks::secondTask, "Thread B");

        first.start();
        second.start();
    }
}

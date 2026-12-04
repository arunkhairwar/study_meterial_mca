// Way 1: extend Thread   |   Way 2: implement Runnable
class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Thread-A : " + i);
            try { Thread.sleep(100); } catch (InterruptedException e) { }
        }
    }
}
class MyTask implements Runnable {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Thread-B : " + i);
            try { Thread.sleep(100); } catch (InterruptedException e) { }
        }
    }
}
public class ThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread();
        Thread t2 = new Thread(new MyTask());
        System.out.println("t1 state: " + t1.getState());   // NEW
        t1.start();  t2.start();
        System.out.println("t1 state: " + t1.getState());   // RUNNABLE
        t1.join();   t2.join();                             // wait for both
        System.out.println("t1 state: " + t1.getState());   // TERMINATED
    }
}

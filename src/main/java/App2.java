public class App2 {
    public static void main(String[] args) {

        /*
        MonThread2 thread1 = new MonThread2("Thread 1");
        MonThread2 thread2 = new MonThread2("Thread 2");

        Thread t1 = new Thread(thread1);
        Thread t2 = new Thread(thread2);
        t1.start();
        t2.start();
        */

        MonThread2 thread1 = new MonThread2("Thread 1");

        Thread t1 = new Thread(thread1);
        Thread t2 = new Thread(thread1);
        t1.start();
        t2.start();

    }
}

package ThreadPool;

public class Talkactive implements Runnable {

    private int val;

    public Talkactive(int val) {
        this.val = val;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Thread " + val + " - " + i);
        }
    }
}

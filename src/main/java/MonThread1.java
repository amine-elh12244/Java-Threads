
public class MonThread1  extends Thread {

    public MonThread1(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            System.out.println(getName() + " - " + i);
        }
    }

}

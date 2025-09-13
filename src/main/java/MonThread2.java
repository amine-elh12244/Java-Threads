public class MonThread2 implements Runnable {
    
    private String name;
    private int count ;
    public MonThread2(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10000; i++) {
            synchronized (this) {
                count++;
            }
            System.out.println(this.name + " - " + count);
        }
    }

}

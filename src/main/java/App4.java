public class App4 {
    public static void main(String[] args) {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println("Runnable Thread - " + i);
                }
            }
        };
        /*
        // Using a lambda expression because Runnable is a functional interface
        Runnable runnable = () -> {
        for (int i = 0; i < 10; i++) System.out.println("Runnable Thread - " + i);
        };
         */
        Thread thread = new Thread(runnable);
        thread.start();


    }
}

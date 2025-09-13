package ThreadPool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class App3 {
    public static void main(String[] args) {
        /*
        * pour chaque tache a executer, on va créer un threads
        * donc si on a 10 taches, on va créer 10 threads
         */
        /*
        for (int i = 0; i < 10; i++) {
            Talkactive talkative = new Talkactive(i);
            Thread thread = new Thread(talkative);
            thread.start();
        }
         */
        // On utilise un pool de threads pour executer les taches
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        /*
        * On va soumettre 1000 taches au pool de threads
        * le pool de threads va executer les taches en parallele
        * alors que dans le cas precedent, on a créé 1000 threads,
        * ce qui n'est pas optimal
        * * Ici, on utilise un pool de threads de taille fixe (10 threads),
        * ce qui signifie que
        * seulement 10 threads seront actifs en même temps.
         */
        for (int i = 0; i < 1000; i++) {
            executorService.execute(new Talkactive(i));
        }
        executorService.shutdown(); // On demande au pool de threads de se fermer
    }
}

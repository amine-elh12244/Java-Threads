public class App1 {
    public static void main(String[] args) {
        MonThread1 thread1 = new MonThread1("Thread 1");
        MonThread1 thread2 = new MonThread1("Thread 2");
        MonThread1 thread3 = new MonThread1("Thread 3");

        /*
        * La thread principale va lancer les threads dérivés de MonThread.
        * Chaque thread va exécuter sa méthode run() en parallèle.
        * Chaque thread affichera son nom et un compteur de 0 à 999.
        * * Note: L'ordre d'exécution des threads n'est pas garanti, car chaque thread
        * peut s'exécuter indépendamment et en parallèle.
        * Les threads ne bloqueront pas l'exécution de la thread principale.
         */
        thread1.setPriority(Thread.MIN_PRIORITY);
        thread2.setPriority(Thread.NORM_PRIORITY);
        /*
         il est important de noter que la priorité des threads n'est pas garantie par la JVM,
         mais elle peut influencer l'ordonnancement des threads.
        Dans ce cas, nous avons défini la priorité du thread 3 à la priorité maximale (Thread.MAX_PRIORITY),
        ce qui signifie qu'il est plus susceptible d'être exécuté avant les autres threads,
         */
        thread3.setPriority(Thread.MAX_PRIORITY);
        thread1.start();
        thread2.start();
        thread3.start();
    }
}

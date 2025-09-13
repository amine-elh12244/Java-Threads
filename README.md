# Projet : Utilisation des Threads en Java

- Ce projet montre différentes façons d'utiliser les threads en Java, ainsi que les avantages et inconvénients de chaque méthode.
- Les threads sont essentiels pour la programmation concurrente, permettant d'exécuter plusieurs tâches simultanément.
- Tous les threads partagent la même mémoire (heap).
- Java fournit la classe Thread et l’interface Runnable pour créer des threads.
- 
---

## 1. Créer un Thread en héritant de la classe `Thread`

```java
class MonThread extends Thread {
    public void run() {
        System.out.println("Thread exécuté via héritage !");
    }
}

public class Main {
    public static void main(String[] args) {
        MonThread t1 = new MonThread();
        t1.start();
    }
}
```

---

## 2. Créer un Thread en implémentant l'interface `Runnable`

```java
class MonThread implements Runnable {
    public void run() {
        System.out.println("Thread exécuté via Runnable !");
    }
}

public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MonThread());
        t1.start();
    }
}
```

---

## 3. Utilisation de classes anonymes et d'expressions lambda (avec Runnable)

### Classe anonyme

```java
Thread t2 = new Thread(new Runnable() {
    public void run() {
        System.out.println("Thread via classe anonyme !");
    }
});
t2.start();
```

### Expression lambda (possible car Runnable est une interface fonctionnelle)

```java
Thread t3 = new Thread(() -> System.out.println("Thread via lambda !"));
t3.start();
```

---

## 4. Pool de threads

Un pool de threads permet de réutiliser un nombre fixe de threads pour exécuter plusieurs tâches, au lieu d'en créer un nouveau pour chaque tâche.

```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PoolDemo {
    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(3);
        for (int i = 0; i < 5; i++) {
            pool.execute(() -> System.out.println("Tâche exécutée par le pool"));
        }
        pool.shutdown();
    }
}
```

---

## 5. Zones critiques et mot-clé `synchronized`

Lorsque plusieurs threads partagent la même tâche (même instance de Runnable), il peut y avoir des accès concurrents à des ressources partagées. Il est alors nécessaire de protéger les zones critiques avec le mot-clé `synchronized` :

```java
class Compteur {
    private int valeur = 0;

    public synchronized void incrementer() {
        valeur++;
    }

    public int getValeur() {
        return valeur;
    }
}

class Tache implements Runnable {
    private Compteur compteur;

    public Tache(Compteur compteur) {
        this.compteur = compteur;
    }

    public void run() {
        for (int i = 0; i < 1000; i++) {
            compteur.incrementer();
        }
    }
}
```
Ici, plusieurs threads peuvent partager la même instance de `Tache` ou de `Compteur`.

---

## 6. Avantages et inconvénients des deux approches

| Critère                                   | Héritage de Thread                        | Implémentation de Runnable                 |
|--------------------------------------------|-------------------------------------------|--------------------------------------------|
| Héritage multiple                         | Impossible (Java = héritage simple)       | Possible (on peut étendre une autre classe)|
| Séparation tâche / thread                  | Non (la logique est dans le thread)       | Oui (la tâche est séparée du thread)       |
| Partage de la même tâche                   | Non (une tâche = un thread)               | Oui (plusieurs threads pour la même tâche) |
| Réutilisabilité                           | Faible                                    | Forte                                     |
| Utilisation de classes anonymes/lambda     | Non                                       | Oui (car Runnable = interface fonctionnelle)|
| Clarté du code                            | Simple pour des tâches très courtes       | Préféré pour des applications sérieuses    |

---

### Résumé

- **Hériter de Thread** : simple mais limité (héritage unique, couplage fort tâche/thread).
- **Implémenter Runnable** : plus flexible, adapté à la programmation moderne (lambdas, pools, partage de tâche, etc).
- **Utiliser `synchronized`** : indispensable pour protéger les zones critiques lors du partage de ressources.
- **Pool de threads** : recommandé pour la gestion efficace d'un grand nombre de tâches.

---
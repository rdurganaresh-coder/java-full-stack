<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1226 — The Dining Philosophers

### *Arrays, Hashing & Greedy · Concurrency*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1226** | 🟡 Medium | Concurrency | [`Solution1226_TheDiningPhilosophers.java`](./Solution1226_TheDiningPhilosophers.java) | [Open Problem](https://leetcode.com/problems/the-dining-philosophers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Five silent philosophers sit at a round table with bowls of spaghetti. Forks are placed between each pair of adjacent philosophers.

Each philosopher must alternately think and eat. However, a philosopher can only eat spaghetti when they have both left and right forks. Each fork can be held by only one philosopher and so a philosopher can use the fork only if it is not being used by another philosopher. After an individual philosopher finishes eating, they need to put down both forks so that the forks become available to others. A philosopher can take the fork on their right or the one on their left as they become available, but cannot start eating before getting both forks.

Eating is not limited by the remaining amounts of spaghetti or stomach space; an infinite supply and an infinite demand are assumed.

Design a discipline of behaviour (a concurrent algorithm) such that no philosopher will starve;  _i.e._ , each can forever continue to alternate between eating and thinking, assuming that no philosopher can know when others may want to eat or think.

![](./images/lc_1226_the_dining_philosophers_img1.png)

_The problem statement and the image above are taken from[wikipedia.org](https://en.wikipedia.org/wiki/Dining_philosophers_problem)_

The philosophers' ids are numbered from **0** to **4** in a **clockwise** order. Implement the function `void wantsToEat(philosopher, pickLeftFork, pickRightFork, eat, putLeftFork, putRightFork)` where:

  * `philosopher` is the id of the philosopher who wants to eat.
  * `pickLeftFork` and `pickRightFork` are functions you can call to pick the corresponding forks of that philosopher.
  * `eat` is a function you can call to let the philosopher eat once he has picked both forks.
  * `putLeftFork` and `putRightFork` are functions you can call to put down the corresponding forks of that philosopher.
  * The philosophers are assumed to be thinking as long as they are not asking to eat (the function is not being called with their number).



Five threads, each representing a philosopher, will simultaneously use one object of your class to simulate the process. The function may be called for the same philosopher more than once, even before the last call ends.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** [[3,2,1],[3,1,1],[3,0,3],[3,1,2],[3,2,2],[4,2,1],[4,1,1],[2,2,1],[2,1,1],[1,2,1],[2,0,3],[2,1,2],[2,2,2],[4,0,3],[4,1,2],[4,2,2],[1,1,1],[1,0,3],[1,1,2],[1,2,2],[0,1,1],[0,2,1],[0,0,3],[0,1,2],[0,2,2]]
    **Explanation:**
    n is the number of times each philosopher will call the function.
    The output array describes the calls you made to the functions controlling the forks and the eat function, its format is:
    output[i] = [a, b, c] (three integers)
    - a is the id of a philosopher.
    - b specifies the fork: {1 : left, 2 : right}.
    - c specifies the operation: {1 : pick, 2 : put, 3 : eat}.

**Constraints:**

  * `1 <= n <= 60`

---

## ☕ Java Solutions

### 💡 Approach 1: The dining Philosophers problem: Brute Force to Optimal Solution in JAVA — [`Solution1226_TheDiningPhilosophers.java`](./Solution1226_TheDiningPhilosophers.java)

#### 📝 Explanation

**Approach 1 - Bruteforce (global sync)**

This solution trades performance for simplicity, it's a "brute force" approach that works by eliminating concurrency entirely rather than managing it properly.

Global Synchronization: The synchronized keyword means only one philosopher can execute the entire eating sequence at a time. This eliminates the possibility of the problematic interleaving that causes deadlock.

Correctness: ✅ No deadlock possible, no starvation (assuming fair thread scheduling)
Performance: ❌ Very poor - essentially serializes all eating, so you lose all parallelism benefits

The problem is a classic concurrency control exercise meant to teach you how to:

* Avoid deadlock through clever resource management
* Maximize parallelism while preventing race conditions
* Think about proper synchronization primitives (semaphores, mutexes, condition variables)

Using synchronized on the whole method is like using a sledgehammer, it "solves" the problem but defeats the entire purpose of the question.

**Approach 2 - Resource Ordering (textbook solution)**

Resource Ordering is THE classic textbook solution for the Dining Philosophers problem! I was taught this at my OS class in college.

Instead of every philosopher following the same pattern (pick left, then right), we impose a global ordering on the forks and make everyone respect that ordering.

Philosopher 0: Fork 4 (left) and Fork 0 (right)
Philosopher 1: Fork 0 (left) and Fork 1 (right)
Philosopher 2: Fork 1 (left) and Fork 2 (right)
Philosopher 3: Fork 2 (left) and Fork 3 (right)
Philosopher 4: Fork 3 (left) and Fork 4 (right)

The Rule: Always Pick Lower-Numbered Fork First

**Approach 3 - Semaphores**

Key Insight: Allow only 4 philosophers to try eating simultaneously
 * This prevents deadlock because at least one philosopher will always
 * be able to acquire both forks.

 EXAMPLE SCENARIO:
 * P0, P1, P2, P3 acquire semaphore permits
 * P4 is blocked waiting for a permit (can't even try to eat)
 * P0, P1, P2, P3 compete for 5 forks among themselves
 * Since there are more forks (5) than philosophers trying (4), deadlock is impossible

 * When someone finishes eating, P4 can get their permit and try

 PERFORMANCE: Much better than global synchronization!
 * Multiple philosophers can eat simultaneously
 * Only limits the ATTEMPT to eat, not the eating itself

Good existing implementation: https://leetcode.com/problems/the-dining-philosophers/solutions/407358/semaphore-mutex/

**Approach 4 - Waiter/Monitor Solution**

Key Insight: A centralized "waiter" coordinates access to forks
Philosophers must ask permission before eating and notify when done

The waiter is like a centralized resource manager who:
- Knows which forks are available
- Grants permission only when both needed forks are free
- Wakes up waiting philosophers when resources become available

This demonstrates the classic Monitor Pattern:

- Mutual Exclusion: waiterLock ensures only one philosopher talks to waiter at a time
- Condition Synchronization: canEat.await() makes philosophers wait efficiently
- Signaling: canEat.signalAll() wakes up philosophers when conditions change

_Explanation source: [original post](https://leetcode.com/problems/the-dining-philosophers/solutions/7208104/)_

```java
import java.util.*;

public class Solution1226_TheDiningPhilosophers {
    public class DiningPhilosophersWaiter {
        private static final int NUM_PHILOSOPHERS = 5;
        
        // The "Waiter" - centralized coordinator
        private final ReentrantLock waiterLock = new ReentrantLock();
        private final Condition canEat = waiterLock.newCondition();
        
        // Fork states tracked by the waiter
        private enum State { THINKING, HUNGRY, EATING }
        private final State[] philosopherStates = new State[NUM_PHILOSOPHERS];
        private final boolean[] forkAvailable = new boolean[NUM_PHILOSOPHERS]; // true = available
        
        public DiningPhilosophersWaiter() {
            // Initialize all philosophers as thinking, all forks available
            for (int i = 0; i < NUM_PHILOSOPHERS; i++) {
                philosopherStates[i] = State.THINKING;
                forkAvailable[i] = true;
            }
        }
        
        public void wantsToEat(int philosopher) throws InterruptedException {
            log(philosopher, "wants to eat - asking waiter for permission");
            
            waiterLock.lock();
            try {
                // Step 1: Tell waiter we're hungry
                philosopherStates[philosopher] = State.HUNGRY;
                log(philosopher, "declared HUNGRY state to waiter");
                
                // Step 2: Wait until waiter says we can eat
                while (!canPhilosopherEat(philosopher)) {
                    log(philosopher, "waiting for waiter's permission (forks not available)");
                    canEat.await(); // Wait until waiter wakes us up
                }
                
                // Step 3: Waiter granted permission - reserve forks
                reserveForks(philosopher);
                philosopherStates[philosopher] = State.EATING;
                log(philosopher, "🍽️  PERMISSION GRANTED - starting to eat!");
                
            } finally {
                waiterLock.unlock();
            }
            
            // Step 4: Eat (outside the lock - don't hold waiter hostage!)
            try {
                Thread.sleep(2000); // Eating time
                log(philosopher, "finished eating");
            } finally {
                // Step 5: Tell waiter we're done
                finishedEating(philosopher);
            }
        }
        
        private boolean canPhilosopherEat(int philosopher) {
            int leftFork = philosopher;
            int rightFork = (philosopher + 1) % NUM_PHILOSOPHERS;
            
            // Can eat if both required forks are available
            boolean canEat = forkAvailable[leftFork] && forkAvailable[rightFork];
            
            if (canEat) {
                log(philosopher, "waiter confirms: forks " + leftFork + " and " + rightFork + " are available");
            } else {
                String leftStatus = forkAvailable[leftFork] ? "available" : "taken";
                String rightStatus = forkAvailable[rightFork] ? "available" : "taken";
                log(philosopher, "waiter says: fork " + leftFork + " is " + leftStatus + 
                                ", fork " + rightFork + " is " + rightStatus);
            }
            
            return canEat;
        }
        
        private void reserveForks(int philosopher) {
            int leftFork = philosopher;
            int rightFork = (philosopher + 1) % NUM_PHILOSOPHERS;
            
            forkAvailable[leftFork] = false;
            forkAvailable[rightFork] = false;
            
            log(philosopher, "waiter reserved forks " + leftFork + " and " + rightFork);
            showForkStatus();
        }
        
        private void finishedEating(int philosopher) {
            waiterLock.lock();
            try {
                // Release forks back to waiter
                int leftFork = philosopher;
                int rightFork = (philosopher + 1) % NUM_PHILOSOPHERS;
                
                forkAvailable[leftFork] = true;
                forkAvailable[rightFork] = true;
                philosopherStates[philosopher] = State.THINKING;
                
                log(philosopher, "returned forks " + leftFork + " and " + rightFork + " to waiter");
                showForkStatus();
                
                // Wake up all waiting philosophers - let waiter decide who can eat next
                canEat.signalAll();
                log(philosopher, "waiter checking if others can now eat...");
                
            } finally {
                waiterLock.unlock();
            }
        }
        
        private void showForkStatus() {
            StringBuilder status = new StringBuilder("WAITER: Fork status [");
            for (int i = 0; i < NUM_PHILOSOPHERS; i++) {
                status.append(i).append(":").append(forkAvailable[i] ? "✓" : "✗");
                if (i < NUM_PHILOSOPHERS - 1) status.append(", ");
            }
            status.append("]");
            System.out.println("    " + status);
        }
        
        private void log(int philosopher, String action) {
            String timestamp = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss.SSS"));
            System.out.printf("[%s] Philosopher %d: %s%n", timestamp, philosopher, action);
        }
        
        // Philosopher thread
        static class Philosopher extends Thread {
            private final int id;
            private final DiningPhilosophersWaiter table;
            private int mealsEaten = 0;
            
            public Philosopher(int id, DiningPhilosophersWaiter table) {
                super("Philosopher-" + id);
                this.id = id;
                this.table = table;
            }
            
            @Override
            public void run() {
                try {
                    while (mealsEaten < 3) { // Each philosopher eats 3 times
                        // Think
                        table.log(id, "💭 thinking for " + String.format("%.1f", 1 + Math.random() * 2) + " seconds");
                        Thread.sleep((long) (1000 + Math.random() * 2000));
                        
                        // Try to eat
                        table.wantsToEat(id);
                        mealsEaten++;
                        
                        table.log(id, "completed meal #" + mealsEaten + "/3");
                    }
                    table.log(id, "Finished all meals and leaving!");
                } catch (InterruptedException e) {
                    table.log(id, "was interrupted");
                    Thread.currentThread().interrupt();
                }
            }
        }
        
        public static void main(String[] args) throws InterruptedException {
            System.out.println("=== Dining Philosophers Problem - Waiter/Monitor Solution ===");
            System.out.println("Key: A centralized 'waiter' coordinates all fork access");
            System.out.println("Philosophers must ask permission and the waiter prevents conflicts!\n");
            
            DiningPhilosophersWaiter table = new DiningPhilosophersWaiter();
            Philosopher[] philosophers = new Philosopher[NUM_PHILOSOPHERS];
            
            // Start all philosopher threads
            for (int i = 0; i < NUM_PHILOSOPHERS; i++) {
                philosophers[i] = new Philosopher(i, table);
                philosophers[i].start();
            }
            
            // Wait for all philosophers to finish
            for (Philosopher philosopher : philosophers) {
                philosopher.join();
            }
            
            System.out.println("All philosophers finished eating! No deadlock occurred!");
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1226_TheDiningPhilosophersTest.java`](../../../../../../test/java/leetcode/arrays/lc_1226_the_dining_philosophers/java/Solution1226_TheDiningPhilosophersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

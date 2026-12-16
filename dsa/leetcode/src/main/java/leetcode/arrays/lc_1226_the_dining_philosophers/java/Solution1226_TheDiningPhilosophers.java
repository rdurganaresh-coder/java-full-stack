package leetcode.arrays.lc_1226_the_dining_philosophers.java;

// Problem: The Dining Philosophers
// Approach 1/1: The dining Philosophers problem: Brute Force to Optimal Solution in JAVA
// Source: https://leetcode.com/problems/the-dining-philosophers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1226 - The Dining Philosophers (Medium)
 *
 * Five silent philosophers sit at a round table with bowls of spaghetti. Forks are placed between each pair
 * of adjacent philosophers.
 *
 * Each philosopher must alternately think and eat. However, a philosopher can only eat spaghetti when they
 * have both left and right forks. Each fork can be held by only one philosopher and so a philosopher can
 * use the fork only if it is not being used by another philosopher. After an individual philosopher
 * finishes eating, they need to put down both forks so that the forks become available to others. A
 * philosopher can take the fork on their right or the one on their left as they become available, but
 * cannot start eating before getting both forks.
 *
 * Eating is not limited by the remaining amounts of spaghetti or stomach space; an infinite supply and an
 * infinite demand are assumed.
 *
 * Design a discipline of behaviour (a concurrent algorithm) such that no philosopher will starve; i.e.,
 * each can forever continue to alternate between eating and thinking, assuming that no philosopher can know
 * when others may want to eat or think.
 *
 * The problem statement and the image above are taken from wikipedia.org
 *
 * The philosophers' ids are numbered from 0 to 4 in a clockwise order. Implement the function void
 * wantsToEat(philosopher, pickLeftFork, pickRightFork, eat, putLeftFork, putRightFork) where:
 *
 * - philosopher is the id of the philosopher who wants to eat.
 *
 * - pickLeftFork and pickRightFork are functions you can call to pick the corresponding forks of that
 * philosopher.
 *
 * - eat is a function you can call to let the philosopher eat once he has picked both forks.
 *
 * - putLeftFork and putRightFork are functions you can call to put down the corresponding forks of that
 * philosopher.
 *
 * - The philosophers are assumed to be thinking as long as they are not asking to eat (the function is not
 * being called with their number).
 *
 * Five threads, each representing a philosopher, will simultaneously use one object of your class to
 * simulate the process. The function may be called for the same philosopher more than once, even before the
 * last call ends.
 *
 * Example 1:
 *
 * Input: n = 1
 * Output: [[3,2,1],[3,1,1],[3,0,3],[3,1,2],[3,2,2],[4,2,1],[4,1,1],[2,2,1],[2,1,1],[1,2,1],[2,0,3],[2,1,2],
 * [2,2,2],[4,0,3],[4,1,2],[4,2,2],[1,1,1],[1,0,3],[1,1,2],[1,2,2],[0,1,1],[0,2,1],[0,0,3],[0,1,2],[0,2,2]]
 * Explanation:
 * n is the number of times each philosopher will call the function.
 * The output array describes the calls you made to the functions controlling the forks and the eat
 * function, its format is:
 * output[i] = [a, b, c] (three integers)
 * - a is the id of a philosopher.
 * - b specifies the fork: {1 : left, 2 : right}.
 * - c specifies the operation: {1 : pick, 2 : put, 3 : eat}.
 *
 * Constraints:
 *
 * - 1 <= n <= 60
 */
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

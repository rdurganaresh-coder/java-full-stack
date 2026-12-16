[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1226 — The Dining Philosophers (Python)

## 📖 Problem Statement

Five silent philosophers sit at a round table with bowls of spaghetti. Forks are placed between each pair of adjacent philosophers.

Each philosopher must alternately think and eat. However, a philosopher can only eat spaghetti when they have both left and right forks. Each fork can be held by only one philosopher and so a philosopher can use the fork only if it is not being used by another philosopher. After an individual philosopher finishes eating, they need to put down both forks so that the forks become available to others. A philosopher can take the fork on their right or the one on their left as they become available, but cannot start eating before getting both forks.

Eating is not limited by the remaining amounts of spaghetti or stomach space; an infinite supply and an infinite demand are assumed.

Design a discipline of behaviour (a concurrent algorithm) such that no philosopher will starve;  _i.e._ , each can forever continue to alternate between eating and thinking, assuming that no philosopher can know when others may want to eat or think.

![](../java/images/lc_1226_the_dining_philosophers_img1.png)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1226_TheDiningPhilosophers_Approach1_test.py`](../../../../../../test/python/arrays/lc_1226_the_dining_philosophers/Solution1226_TheDiningPhilosophers_Approach1_test.py) · [`Solution1226_TheDiningPhilosophers_Approach2_test.py`](../../../../../../test/python/arrays/lc_1226_the_dining_philosophers/Solution1226_TheDiningPhilosophers_Approach2_test.py)

### 🐍 Python 1: Easiest Solution | O(1) Complexity | Python — [`Solution1226_TheDiningPhilosophers_Approach1.py`](./Solution1226_TheDiningPhilosophers_Approach1.py)

#### 📝 Explanation

**Dining Philosophers Solution Explanation**

**🔑 Why it Works**

1. **Forks as Locks (`self.l`)**
   - Each philosopher needs two forks: one on their left and one on their right.
   - These forks are modeled as `Lock()` objects, so only one philosopher can hold a fork at a time.

2. **Semaphore with value 4 (`self.b`)**
   - Without the semaphore, there is a risk of **deadlock**: all 5 philosophers pick up their left fork, and then everyone waits forever for the right fork.
   - By introducing a semaphore with capacity 4, at most **4 philosophers can attempt to eat simultaneously**.
   - This guarantees that **at least 1 philosopher is not eating and thus leaves both forks free**, breaking the possibility of circular waiting.

3. **Order of actions inside the context manager**
   - `with self.l[left], self.l[right]` ensures both forks are acquired before eating.
   - Context managers guarantee the locks are released properly after eating.
   - The calls to `pickLeftFork`, `pickRightFork`, `eat`, `putRightFork`, and `putLeftFork` are just the simulated actions.

✅ Correctness is guaranteed by:
- **Mutual exclusion** (locks on forks).
- **Deadlock prevention** (semaphore limit).
- **No starvation** (philosophers eventually acquire forks).

---

**⚡ Time Complexity Analysis**

For each philosopher attempting to eat:

1. **Acquire semaphore (`with self.b`)** → `O(1)`
2. **Acquire two locks (`with self.l[left], self.l[right]`)** → `O(1)` in expectation
3. **Eat and release locks** → `O(1)`

➡️ **Total per philosopher attempt = `O(1)`**

---

**⏳ Concurrency Aspect**

- At most **4 philosophers can attempt concurrently** because of the semaphore.
- Locks ensure only one philosopher can hold a fork at a time.

So effectively:
- **Per philosopher attempt**: `O(1)`
- **For N philosophers in parallel**: `O(N)` total work, spread over concurrent execution.

_Explanation source: [original post](https://leetcode.com/problems/the-dining-philosophers/solutions/7213810/)_

```python
from threading import Lock, Semaphore
class DiningPhilosophers:

    def __init__(self):
        self.l=[Lock() for _ in range(5)]
        self.b=Semaphore(4)

    def wantsToEat(self,
                   philosopher: int,
                   pickLeftFork: 'Callable[[], None]',
                   pickRightFork: 'Callable[[], None]',
                   eat: 'Callable[[], None]',
                   putLeftFork: 'Callable[[], None]',
                   putRightFork: 'Callable[[], None]') -> None:
        with self.b:
            left,right=philosopher,(philosopher+1)%5
            with self.l[left], self.l[right]:
                pickLeftFork()
                pickRightFork()
                eat()
                putRightFork()
                putLeftFork()
```

### 🐍 Python 2: Dining Philosophers Without Deadlock — [`Solution1226_TheDiningPhilosophers_Approach2.py`](./Solution1226_TheDiningPhilosophers_Approach2.py)

#### 📝 Explanation

**Intuition**

This is a well-known concurrency pitfall. Each philosopher needs two forks to eat, but if everyone follows the same simple rule — for example, always picking up the left fork first — things can go wrong pretty quickly.

Here’s a typical deadlock scenario:

* each philosopher grabs their left fork,
* then everyone tries to pick up the right one,
* but that fork is already taken by a neighbor.

At that point, nobody can move forward — the system just freezes.

To prevent this, we need to break the cycle of waiting.

---

**Approach**

The fix is straightforward once you think about it:

> Always acquire the forks in a consistent global order.

Instead of treating forks as “left” and “right”, we:

* look at their indices,
* and always pick up the lower-numbered fork first, followed by the higher-numbered one.

This removes the possibility of circular waiting.

**Steps**

1. Represent each fork as a `Lock`.
2. For philosopher `i`:

   * left fork = `i`
   * right fork = `(i + 1) % 5`
3. Decide the order:

   * `first = min(left, right)`
   * `second = max(left, right)`
4. Acquire the locks in that order (e.g., with nested `with` blocks).
5. Once both locks are held:

   * pick up the forks,
   * eat,
   * then put them down.

This approach avoids deadlocks and keeps the code easy to follow.

---

**Complexity**

* **Time complexity:** `O(1)` — each call does a fixed amount of work
* **Space complexity:** `O(1)` — we only use five locks

---

_Explanation source: [original post](https://leetcode.com/problems/the-dining-philosophers/solutions/7931354/)_

```python
from threading import Lock
from typing import Callable


class DiningPhilosophers:
    def __init__(self):
        self.forks = [Lock() for _ in range(5)]

    def wantsToEat(
        self,
        philosopher: int,
        pickLeftFork: 'Callable[[], None]',
        pickRightFork: 'Callable[[], None]',
        eat: 'Callable[[], None]',
        putLeftFork: 'Callable[[], None]',
        putRightFork: 'Callable[[], None]'
    ) -> None:

        left = philosopher
        right = (philosopher + 1) % 5

        first = min(left, right)
        second = max(left, right)

        with self.forks[first]:
            with self.forks[second]:
                pickLeftFork()
                pickRightFork()
                eat()
                putLeftFork()
                putRightFork()
```

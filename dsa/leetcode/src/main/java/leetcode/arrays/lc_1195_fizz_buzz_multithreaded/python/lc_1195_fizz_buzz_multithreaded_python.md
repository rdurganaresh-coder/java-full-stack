[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1195 — Fizz Buzz Multithreaded (Python)

## 📖 Problem Statement

You have the four functions:

  * `printFizz` that prints the word `"fizz"` to the console,
  * `printBuzz` that prints the word `"buzz"` to the console,
  * `printFizzBuzz` that prints the word `"fizzbuzz"` to the console, and
  * `printNumber` that prints a given integer to the console.



You are given an instance of the class `FizzBuzz` that has four functions: `fizz`, `buzz`, `fizzbuzz` and `number`. The same instance of `FizzBuzz` will be passed to four different threads:

  * **Thread A:** calls `fizz()` that should output the word `"fizz"`.
  * **Thread B:** calls `buzz()` that should output the word `"buzz"`.
  * **Thread C:** calls `fizzbuzz()` that should output the word `"fizzbuzz"`.
  * **Thread D:** calls `number()` that should only output the integers.



Modify the given class to output the series `[1, 2, "fizz", 4, "buzz", ...]` where the `i^th` token (**1-indexed**) of the series is:

  * `"fizzbuzz"` if `i` is divisible by `3` and `5`,
  * `"fizz"` if `i` is divisible by `3` and not `5`,
  * `"buzz"` if `i` is divisible by `5` and not `3`, or
  * `i` if `i` is not divisible by `3` or `5`.



Implement the `FizzBuzz` class:

  * `FizzBuzz(int n)` Initializes the object with the number `n` that represents the length of the sequence that should be printed.
  * `void fizz(printFizz)` Calls `printFizz` to output `"fizz"`.
  * `void buzz(printBuzz)` Calls `printBuzz` to output `"buzz"`.
  * `void fizzbuzz(printFizzBuzz)` Calls `printFizzBuzz` to output `"fizzbuzz"`.
  * `void number(printNumber)` Calls `printnumber` to output the numbers.



**Example 1:**
    
    
    **Input:** n = 15
    **Output:** [1,2,"fizz",4,"buzz","fizz",7,8,"fizz","buzz",11,"fizz",13,14,"fizzbuzz"]
    

**Example 2:**
    
    
    **Input:** n = 5
    **Output:** [1,2,"fizz",4,"buzz"]
    

**Constraints:**

  * `1 <= n <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1195_FizzBuzzMultithreaded_test.py`](../../../../../../test/python/arrays/lc_1195_fizz_buzz_multithreaded/Solution1195_FizzBuzzMultithreaded_test.py)

### 🐍 Python 1: DEAD SIMPLE Condition based Python solution (36ms) — [`Solution1195_FizzBuzzMultithreaded.py`](./Solution1195_FizzBuzzMultithreaded.py)

#### 📝 Explanation

**Intuition**

The output is a single, strictly ordered sequence, but four separate threads
each produce part of it. The key observation is that the token at position `i`
is fully determined by `i` alone (its divisibility by 3 and 5), so every index
has exactly one "owning" thread. That turns the whole thing into a turn-taking
problem: keep one shared counter, and at each step let only the owning thread
print while the other three wait. The FizzBuzz logic itself is trivial — the
real problem is the coordination.

**Approach**

Maintain a single shared index `cur` (1..n) guarded by one `Condition`.
All four threads run the same loop: wait while it isn't this thread's turn;
once it is, print, advance `cur`, and `notify_all()` so the next owner can wake.

"Whose turn it is" is decided by `cur`'s divisibility. The four predicates —
`÷3 and not ÷5` (fizz), `÷5 and not ÷3` (buzz), `÷15` (fizzbuzz), and
`neither` (number) — are mutually exclusive and cover every integer, so for any
value of `cur` exactly one thread proceeds and the other three stay parked.
Nothing is skipped or printed twice.

Two concurrency details matter:

- **`wait()` lives inside a `while`, not an `if`.** A thread can be woken while
  it still isn't its turn, so it must re-check its predicate against the current
  `cur` rather than assume the world changed in its favor.
- **`notify_all()`, not `notify()`.** With one condition variable shared by four
  different predicates, `notify()` could wake a thread whose condition is still
  false — it goes back to sleep, and the thread that *should* run is never woken
  (a lost wakeup, which deadlocks). `notify_all()` wakes everyone; exactly one
  finds its condition true and the rest sleep again.

Termination: each wait loop also exits when `cur > n`, and a thread does a final
`notify_all()` before returning so the remaining threads wake, see that the
sequence is finished, and return too.

Total work is O(n) prints, serialized by the lock; auxiliary space is O(1).

_Explanation source: [original post](https://leetcode.com/problems/fizz-buzz-multithreaded/solutions/8367212/)_

```python
from threading import Condition

class FizzBuzz:
    def __init__(self, n: int):
        self.n = n
        self.cur = 1                 # index currently being printed (1-indexed)
        self.cv = Condition()

    def fizz(self, printFizz: 'Callable[[], None]') -> None:
        with self.cv:
            while True:
                while self.cur <= self.n and not (self.cur % 3 == 0 and self.cur % 5 != 0):
                    self.cv.wait()
                if self.cur > self.n:
                    self.cv.notify_all(); return
                printFizz()
                self.cur += 1
                self.cv.notify_all()

    def buzz(self, printBuzz: 'Callable[[], None]') -> None:
        with self.cv:
            while True:
                while self.cur <= self.n and not (self.cur % 5 == 0 and self.cur % 3 != 0):
                    self.cv.wait()
                if self.cur > self.n:
                    self.cv.notify_all(); return
                printBuzz()
                self.cur += 1
                self.cv.notify_all()

    def fizzbuzz(self, printFizzBuzz: 'Callable[[], None]') -> None:
        with self.cv:
            while True:
                while self.cur <= self.n and self.cur % 15 != 0:
                    self.cv.wait()
                if self.cur > self.n:
                    self.cv.notify_all(); return
                printFizzBuzz()
                self.cur += 1
                self.cv.notify_all()

    def number(self, printNumber: 'Callable[[int], None]') -> None:
        with self.cv:
            while True:
                while self.cur <= self.n and (self.cur % 3 == 0 or self.cur % 5 == 0):
                    self.cv.wait()
                if self.cur > self.n:
                    self.cv.notify_all(); return
                printNumber(self.cur)
                self.cur += 1
                self.cv.notify_all()
```

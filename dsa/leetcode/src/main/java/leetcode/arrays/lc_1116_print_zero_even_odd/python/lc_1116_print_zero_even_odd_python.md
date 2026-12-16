[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1116 — Print Zero Even Odd (Python)

## 📖 Problem Statement

You have a function `printNumber` that can be called with an integer parameter and prints it to the console.

  * For example, calling `printNumber(7)` prints `7` to the console.



You are given an instance of the class `ZeroEvenOdd` that has three functions: `zero`, `even`, and `odd`. The same instance of `ZeroEvenOdd` will be passed to three different threads:

  * **Thread A:** calls `zero()` that should only output `0`'s.
  * **Thread B:** calls `even()` that should only output even numbers.
  * **Thread C:** calls `odd()` that should only output odd numbers.



Modify the given class to output the series `"010203040506..."` where the length of the series must be `2n`.

Implement the `ZeroEvenOdd` class:

  * `ZeroEvenOdd(int n)` Initializes the object with the number `n` that represents the numbers that should be printed.
  * `void zero(printNumber)` Calls `printNumber` to output one zero.
  * `void even(printNumber)` Calls `printNumber` to output one even number.
  * `void odd(printNumber)` Calls `printNumber` to output one odd number.



**Example 1:**
    
    
    **Input:** n = 2
    **Output:** "0102"
    **Explanation:** There are three threads being fired asynchronously.
    One of them calls zero(), the other calls even(), and the last one calls odd().
    "0102" is the correct output.
    

**Example 2:**
    
    
    **Input:** n = 5
    **Output:** "0102030405"
    

**Constraints:**

  * `1 <= n <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1116_PrintZeroEvenOdd_test.py`](../../../../../../test/python/arrays/lc_1116_print_zero_even_odd/Solution1116_PrintZeroEvenOdd_test.py)

### 🐍 Python 1: Three semaphore solution — [`Solution1116_PrintZeroEvenOdd.py`](./Solution1116_PrintZeroEvenOdd.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/print-zero-even-odd/solutions/7148194/)_

```python
import threading
from typing import Callable

class ZeroEvenOdd:
    def __init__(self, n):
        self.n = n
        self.zero_sem = threading.Semaphore(1)  # zero önce başlasın
        self.even_sem = threading.Semaphore(0)
        self.odd_sem = threading.Semaphore(0)

    # printNumber(x) outputs "x", where x is an integer.
    def zero(self, printNumber: 'Callable[[int], None]') -> None:
        for i in range(1, self.n+1):
            self.zero_sem.acquire()
            printNumber(0)
            if i % 2 == 0:
                self.even_sem.release()
            else:
                self.odd_sem.release()

    def even(self, printNumber: 'Callable[[int], None]') -> None:
        for i in range(2, self.n+1, 2):
            self.even_sem.acquire()
            printNumber(i)
            self.zero_sem.release()

    def odd(self, printNumber: 'Callable[[int], None]') -> None:
        for i in range(1, self.n+1, 2):
            self.odd_sem.acquire()
            printNumber(i)
            self.zero_sem.release()
```

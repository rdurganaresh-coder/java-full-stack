<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1116 — Print Zero Even Odd

### *Arrays, Hashing & Greedy · Concurrency*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1116** | 🟡 Medium | Concurrency | [`Solution1116_PrintZeroEvenOdd.java`](./Solution1116_PrintZeroEvenOdd.java) | [Open Problem](https://leetcode.com/problems/print-zero-even-odd/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: 100% Efficient — [`Solution1116_PrintZeroEvenOdd.java`](./Solution1116_PrintZeroEvenOdd.java)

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

_Explanation source: [original post](https://leetcode.com/problems/print-zero-even-odd/solutions/7496531/)_

```java
import java.util.*;

public class Solution1116_PrintZeroEvenOdd {
    import java.util.concurrent.Semaphore;
    class ZeroEvenOdd {
        private int n;
        private Semaphore zero = new Semaphore(1);
        private Semaphore odd = new Semaphore(0);
        private Semaphore even = new Semaphore(0);
        public ZeroEvenOdd(int n) {
            this.n = n;
        }
        public void zero(IntConsumer printNumber) throws InterruptedException {
            for (int i = 1; i <= n; i++) {
                zero.acquire();
                printNumber.accept(0);
                if (i % 2 == 1)
                    odd.release();
                else
                    even.release();
            }
        }
        public void odd(IntConsumer printNumber) throws InterruptedException {
            for (int i = 1; i <= n; i += 2) {
                odd.acquire();
                printNumber.accept(i);
                zero.release();
            }
        }
        public void even(IntConsumer printNumber) throws InterruptedException {
            for (int i = 2; i <= n; i += 2) {
                even.acquire();
                printNumber.accept(i);
                zero.release();
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1116_PrintZeroEvenOddTest.java`](../../../../../../test/java/leetcode/arrays/lc_1116_print_zero_even_odd/java/Solution1116_PrintZeroEvenOddTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

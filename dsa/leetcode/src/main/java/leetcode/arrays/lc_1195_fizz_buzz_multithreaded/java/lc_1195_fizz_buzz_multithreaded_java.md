<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1195 — Fizz Buzz Multithreaded

### *Arrays, Hashing & Greedy · Concurrency*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1195** | 🟡 Medium | Concurrency | [`Solution1195_FizzBuzzMultithreaded.java`](./Solution1195_FizzBuzzMultithreaded.java) | [Open Problem](https://leetcode.com/problems/fizz-buzz-multithreaded/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1195_FizzBuzzMultithreaded.java`](./Solution1195_FizzBuzzMultithreaded.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Four separate threads is supposed to operate on thie FizzBuzz class. We need to guard the block of code that has the logic to decide if the number is multiple of 3&5, 3|5 or none.

**Approach 1 - Using Object Lock**

Using two instance variables, `n` which is the the last number, `i` which is the currrent number to be printed.
Each time `i` is incremented, check if it is divisible by 3, 5 according to the functions requireemnts. <br>
Await the thread if condition does not satisfy, else increment and notify.

**Approach 2 - Using Semaphore**

The main logic remains same as above. <br>
In place of object lock, here we make use of `Semaphore`.
We take 3 semaphores, `fizzSem`, `buzzSem`, `fizzBuzzSem` and `numSem`. <br>
Based on what is the next value of `currentNum` we release the required semaphore to continue. <br>
Lastly we need to make sure that the program doesn\'t goes on bounded wait, for that we need to release all the semaphores if any acquired. <br>

This is achieved in `else` part of `release()` function.

_Explanation source: [original post](https://leetcode.com/problems/fizz-buzz-multithreaded/solutions/3084050/)_

```java
import java.util.*;

public class Solution1195_FizzBuzzMultithreaded {
    class FizzBuzz {
        private int n;
    
        public FizzBuzz(int n) {
            this.n = n;
        }
    
        // printFizz.run() outputs "fizz".
        public void fizz(Runnable printFizz) throws InterruptedException {
            
        }
    
        // printBuzz.run() outputs "buzz".
        public void buzz(Runnable printBuzz) throws InterruptedException {
            
        }
    
        // printFizzBuzz.run() outputs "fizzbuzz".
        public void fizzbuzz(Runnable printFizzBuzz) throws InterruptedException {
            
        }
    
        // printNumber.accept(x) outputs "x", where x is an integer.
        public void number(IntConsumer printNumber) throws InterruptedException {
            
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1195_FizzBuzzMultithreadedTest.java`](../../../../../../test/java/leetcode/arrays/lc_1195_fizz_buzz_multithreaded/java/Solution1195_FizzBuzzMultithreadedTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

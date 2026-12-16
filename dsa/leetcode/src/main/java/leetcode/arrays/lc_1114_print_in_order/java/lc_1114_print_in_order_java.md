<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1114 — Print in Order

### *Arrays, Hashing & Greedy · Concurrency*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1114** | 🟢 Easy | Concurrency | [`Solution1114_PrintInOrder.java`](./Solution1114_PrintInOrder.java) | [Open Problem](https://leetcode.com/problems/print-in-order/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Suppose we have a class:
    
    
    public class Foo {
      public void first() { print("first"); }
      public void second() { print("second"); }
      public void third() { print("third"); }
    }
    

The same instance of `Foo` will be passed to three different threads. Thread A will call `first()`, thread B will call `second()`, and thread C will call `third()`. Design a mechanism and modify the program to ensure that `second()` is executed after `first()`, and `third()` is executed after `second()`.

**Note:**

We do not know how the threads will be scheduled in the operating system, even though the numbers in the input seem to imply the ordering. The input format you see is mainly to ensure our tests' comprehensiveness.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** "firstsecondthird"
    **Explanation:** There are three threads being fired asynchronously. The input [1,2,3] means thread A calls first(), thread B calls second(), and thread C calls third(). "firstsecondthird" is the correct output.
    

**Example 2:**
    
    
    **Input:** nums = [1,3,2]
    **Output:** "firstsecondthird"
    **Explanation:** The input [1,3,2] means thread A calls first(), thread B calls third(), and thread C calls second(). "firstsecondthird" is the correct output.
    

**Constraints:**

  * `nums` is a permutation of `[1, 2, 3]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Java | JS | Python | Go | C++ A simple explanation — [`Solution1114_PrintInOrder.java`](./Solution1114_PrintInOrder.java)

#### 📝 Explanation

**Intuition**

**Imagine three runners (Thread A, Thread B, Thread C) who have to cross the finish line in a certain order: first runner A, then runner B, then Runner C. But we have no guarantee that they will start running in the correct order.**

> **Important:** When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

**Don't forget to subscribe to my social media!**

[https://x.com/_dima853]()
[https://dev.to/dima853]()
[www.reddit.com/u/dima853]()

---

- **Runner A**(Thread A, method first()): The simplest case. He just runs (prints “first") and **opens** the gate for **runner B** (releases **secondSemaphore**).
- **Runner B** (Thread B, second() method): He cannot start **running** until runner **A** **crosses** the finish line and **opens** the gate for him. He stands at the closed gate (secondSemaphore.acquire()) and waits until it is opened. Once runner **A** has finished, the gate **opens**, **runner B** runs (prints “second”) and **opens** the gate for **runner C**.
- **Runner C** (Thread C, method third()): He cannot start **running** until runners **A** and **B** **cross** the finish line and open the gate for him. He stands at the closed gate (thirdSemaphore.acquire()) and **waits** until it is opened. Once runners **A** and **B** have finished,

**Approach**

**Imagine that a semaphore is a permission counter.**

---

**acquire():** The thread is trying to get permission. If the counter is > 0, the counter decreases and the stream passes. If the counter is 0, the thread waits until someone else gives permission.

**release():** The stream grants permission. The counter is incremented. If someone is waiting for permission, they get it and continue working.
In the “Print in Order” task:

---

**Semaphores are used** so that the second and third threads wait until the first and second threads “give” them permission to execute. This guarantees the printing order.

**Complexity**

- Time complexity: $$O(1)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/print-in-order/solutions/6677128/)_

```java
import java.util.*;

public class Solution1114_PrintInOrder {
    import java.util.concurrent.Semaphore;
    
    class Foo {
    
        private Semaphore secondSemaphore;
        private Semaphore thirdSemaphore;
    
        public Foo() {
            secondSemaphore = new Semaphore(0); 
            thirdSemaphore = new Semaphore(0);  
        }
    
        public void first(Runnable printFirst) throws InterruptedException {
    
            printFirst.run();
            secondSemaphore.release(); 
        }
    
        public void second(Runnable printSecond) throws InterruptedException {
            secondSemaphore.acquire();
    
            printSecond.run();
            thirdSemaphore.release();
        }
    
        public void third(Runnable printThird) throws InterruptedException {
            thirdSemaphore.acquire();
    
            printThird.run();
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1114_PrintInOrderTest.java`](../../../../../../test/java/leetcode/arrays/lc_1114_print_in_order/java/Solution1114_PrintInOrderTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

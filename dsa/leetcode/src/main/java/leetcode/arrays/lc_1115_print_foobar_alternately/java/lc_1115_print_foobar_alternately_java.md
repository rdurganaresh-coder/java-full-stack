<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1115 — Print FooBar Alternately

### *Arrays, Hashing & Greedy · Concurrency*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1115** | 🟡 Medium | Concurrency | [`Solution1115_PrintFoobarAlternately.java`](./Solution1115_PrintFoobarAlternately.java) | [Open Problem](https://leetcode.com/problems/print-foobar-alternately/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Suppose you are given the following code:
    
    
    class FooBar {
      public void foo() {
        for (int i = 0; i < n; i++) {
          print("foo");
        }
      }
    
      public void bar() {
        for (int i = 0; i < n; i++) {
          print("bar");
        }
      }
    }
    

The same instance of `FooBar` will be passed to two different threads:

  * thread `A` will call `foo()`, while
  * thread `B` will call `bar()`.



Modify the given program to output `"foobar"` `n` times.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** "foobar"
    **Explanation:** There are two threads being fired asynchronously. One of them calls foo(), while the other calls bar().
    "foobar" is being output 1 time.
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** "foobarfoobar"
    **Explanation:** "foobar" is being output 2 times.
    

**Constraints:**

  * `1 <= n <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: 100% Efficient — [`Solution1115_PrintFoobarAlternately.java`](./Solution1115_PrintFoobarAlternately.java)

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

_Explanation source: [original post](https://leetcode.com/problems/print-foobar-alternately/solutions/7496503/)_

```java
import java.util.*;

public class Solution1115_PrintFoobarAlternately {
    import java.util.concurrent.Semaphore;
    class FooBar {
        private int n;
        private Semaphore foo = new Semaphore(1); 
        private Semaphore bar = new Semaphore(0);
        public FooBar(int n) {
            this.n = n;
        }
        public void foo(Runnable printFoo) throws InterruptedException {
            for (int i = 0; i < n; i++) {
                foo.acquire();
                printFoo.run();
                bar.release();
            }
        }
        public void bar(Runnable printBar) throws InterruptedException {
            for (int i = 0; i < n; i++) {
                bar.acquire();
                printBar.run();
                foo.release();
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1115_PrintFoobarAlternatelyTest.java`](../../../../../../test/java/leetcode/arrays/lc_1115_print_foobar_alternately/java/Solution1115_PrintFoobarAlternatelyTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

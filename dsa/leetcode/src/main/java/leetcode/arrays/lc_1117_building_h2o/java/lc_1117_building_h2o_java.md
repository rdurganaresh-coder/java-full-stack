<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1117 — Building H2O

### *Arrays, Hashing & Greedy · Concurrency*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1117** | 🟡 Medium | Concurrency | [`Solution1117_BuildingH2o.java`](./Solution1117_BuildingH2o.java) | [Open Problem](https://leetcode.com/problems/building-h2o/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are two kinds of threads: `oxygen` and `hydrogen`. Your goal is to group these threads to form water molecules.

There is a barrier where each thread has to wait until a complete molecule can be formed. Hydrogen and oxygen threads will be given `releaseHydrogen` and `releaseOxygen` methods respectively, which will allow them to pass the barrier. These threads should pass the barrier in groups of three, and they must immediately bond with each other to form a water molecule. You must guarantee that all the threads from one molecule bond before any other threads from the next molecule do.

In other words:

  * If an oxygen thread arrives at the barrier when no hydrogen threads are present, it must wait for two hydrogen threads.
  * If a hydrogen thread arrives at the barrier when no other threads are present, it must wait for an oxygen thread and another hydrogen thread.



We do not have to worry about matching the threads up explicitly; the threads do not necessarily know which other threads they are paired up with. The key is that threads pass the barriers in complete sets; thus, if we examine the sequence of threads that bind and divide them into groups of three, each group should contain one oxygen and two hydrogen threads.

Write synchronization code for oxygen and hydrogen molecules that enforces these constraints.

**Example 1:**
    
    
    **Input:** water = "HOH"
    **Output:** "HHO"
    **Explanation:** "HOH" and "OHH" are also valid answers.
    

**Example 2:**
    
    
    **Input:** water = "OOHHHH"
    **Output:** "HHOHHO"
    **Explanation:** "HOHHHO", "OHHHHO", "HHOHOH", "HOHHOH", "OHHHOH", "HHOOHH", "HOHOHH" and "OHHOHH" are also valid answers.
    

**Constraints:**

  * `3 * n == water.length`
  * `1 <= n <= 20`
  * `water[i]` is either `'H'` or `'O'`.
  * There will be exactly `2 * n` `'H'` in `water`.
  * There will be exactly `n` `'O'` in `water`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1117_BuildingH2o.java`](./Solution1117_BuildingH2o.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Initially, hydrogen semaphore has 2 permits and oxygen semaphore has 0 permits. So, 2 hydrogen threads can acquire 1 hydrogen permit each. Each hydrogen thread would then release 1 oxygen permit.

When there\'s 2 oxygen permits, that is, 2 hydrogen threads have finished execution, oxygen thread will acquire 2 oxygen permits and release 2 hydrogen permits, and the cycle continues.

_Explanation source: [original post](https://leetcode.com/problems/building-h2o/solutions/336798/)_

```java
import java.util.*;

public class Solution1117_BuildingH2o {
    class H2O {
    
        public H2O() {
            
        }
    
        public void hydrogen(Runnable releaseHydrogen) throws InterruptedException {
    		
            // releaseHydrogen.run() outputs "H". Do not change or remove this line.
            releaseHydrogen.run();
        }
    
        public void oxygen(Runnable releaseOxygen) throws InterruptedException {
            
            // releaseOxygen.run() outputs "O". Do not change or remove this line.
    		releaseOxygen.run();
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1117_BuildingH2oTest.java`](../../../../../../test/java/leetcode/arrays/lc_1117_building_h2o/java/Solution1117_BuildingH2oTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

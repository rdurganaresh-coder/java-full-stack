<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #528 — Random Pick with Weight

### *Binary Search · Array, Math, Binary Search, Prefix Sum, Randomized*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#528** | 🟡 Medium | Array, Math, Binary Search, Prefix Sum, Randomized | [`Solution0528_RandomPickWithWeight.java`](./Solution0528_RandomPickWithWeight.java) | [Open Problem](https://leetcode.com/problems/random-pick-with-weight/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of positive integers `w` where `w[i]` describes the **weight** of the `i^th` index.

You need to implement the function `pickIndex()`, which **randomly** picks an index in the range `[0, w.length - 1]` (**inclusive**) and returns it. The **probability** of picking an index `i` is `w[i] / sum(w)`.

  * For example, if `w = [1, 3]`, the probability of picking index `0` is `1 / (1 + 3) = 0.25` (i.e., `25%`), and the probability of picking index `1` is `3 / (1 + 3) = 0.75` (i.e., `75%`).



**Example 1:**
    
    
    **Input**
    ["Solution","pickIndex"]
    [[[1]],[]]
    **Output**
    [null,0]
    
    **Explanation**
    Solution solution = new Solution([1]);
    solution.pickIndex(); // return 0. The only option is to return 0 since there is only one element in w.
    

**Example 2:**
    
    
    **Input**
    ["Solution","pickIndex","pickIndex","pickIndex","pickIndex","pickIndex"]
    [[[1,3]],[],[],[],[],[]]
    **Output**
    [null,1,1,1,1,0]
    
    **Explanation**
    Solution solution = new Solution([1, 3]);
    solution.pickIndex(); // return 1. It is returning the second element (index = 1) that has a probability of 3/4.
    solution.pickIndex(); // return 1
    solution.pickIndex(); // return 1
    solution.pickIndex(); // return 1
    solution.pickIndex(); // return 0. It is returning the first element (index = 0) that has a probability of 1/4.
    
    Since this is a randomization problem, multiple answers are allowed.
    All of the following outputs can be considered correct:
    [null,1,1,1,1,0]
    [null,1,1,1,1,1]
    [null,1,1,1,0,0]
    [null,1,1,1,0,1]
    [null,1,0,1,0,0]
    ......
    and so on.
    

**Constraints:**

  * `1 <= w.length <= 10^4`
  * `1 <= w[i] <= 10^5`
  * `pickIndex` will be called at most `10^4` times.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0528_RandomPickWithWeight.java`](./Solution0528_RandomPickWithWeight.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Easiest, add each index to an arraylist for each weight -- note memory limit exceeds. Then pick a random value from the arraylist.

Next solution, let\'s keep a running total of the weight. Then draw a random number based on the total. Find the first element\'s value in an index, that is below this weight (this is the premise for the harder optimized solution -- try to understand this, then the optimized isn\'t hard) -- slow but passes

 Optimized -- use binary search to find the index. Also made the calculations of the cumulative value run in place, which isn\'t necessary but is a little bit cleaner

_Explanation source: [original post](https://leetcode.com/problems/random-pick-with-weight/solutions/671874/)_

```java
import java.util.*;

public class Solution0528_RandomPickWithWeight {

    public Solution0528_RandomPickWithWeight(int[] w) {
        
    }
    
    public int pickIndex() {
        
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution0528_RandomPickWithWeight(w);
 * int param_1 = obj.pickIndex();
 */
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0528_RandomPickWithWeightTest.java`](../../../../../../test/java/leetcode/binary_search/lc_0528_random_pick_with_weight/java/Solution0528_RandomPickWithWeightTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

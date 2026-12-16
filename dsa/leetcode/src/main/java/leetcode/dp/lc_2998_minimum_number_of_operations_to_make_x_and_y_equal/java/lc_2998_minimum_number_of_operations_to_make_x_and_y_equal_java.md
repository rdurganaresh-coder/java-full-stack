<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2998 — Minimum Number of Operations to Make X and Y Equal

### *Dynamic Programming · Dynamic Programming, Breadth-First Search, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2998** | 🟡 Medium | Dynamic Programming, Breadth-First Search, Memoization | [`Solution2998_MinimumNumberOfOperationsToMakeXAndYEqual.java`](./Solution2998_MinimumNumberOfOperationsToMakeXAndYEqual.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-make-x-and-y-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integers `x` and `y`.

In one operation, you can do one of the four following operations:

  1. Divide `x` by `11` if `x` is a multiple of `11`.
  2. Divide `x` by `5` if `x` is a multiple of `5`.
  3. Decrement `x` by `1`.
  4. Increment `x` by `1`.



Return _the**minimum** number of operations required to make _ `x` _and_ `y` equal.

**Example 1:**
    
    
    **Input:** x = 26, y = 1
    **Output:** 3
    **Explanation:** We can make 26 equal to 1 by applying the following operations: 
    1. Decrement x by 1
    2. Divide x by 5
    3. Divide x by 5
    It can be shown that 3 is the minimum number of operations required to make 26 equal to 1.
    

**Example 2:**
    
    
    **Input:** x = 54, y = 2
    **Output:** 4
    **Explanation:** We can make 54 equal to 2 by applying the following operations: 
    1. Increment x by 1
    2. Divide x by 11 
    3. Divide x by 5
    4. Increment x by 1
    It can be shown that 4 is the minimum number of operations required to make 54 equal to 2.
    

**Example 3:**
    
    
    **Input:** x = 25, y = 30
    **Output:** 5
    **Explanation:** We can make 25 equal to 30 by applying the following operations: 
    1. Increment x by 1
    2. Increment x by 1
    3. Increment x by 1
    4. Increment x by 1
    5. Increment x by 1
    It can be shown that 5 is the minimum number of operations required to make 25 equal to 30.
    

**Constraints:**

  * `1 <= x, y <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2998_MinimumNumberOfOperationsToMakeXAndYEqual.java`](./Solution2998_MinimumNumberOfOperationsToMakeXAndYEqual.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

We need to check for 5 ways in our recursive calls :
1. Just abs diff of x & y can be ans. So initialise res = abs(x - y)
2. We may go to multiple of 5 which is smaller than x. This can be achieved by just subtracting x%5 from x and divide x by 5. Here total operations = x%5 ( this many time decreament )  + 1( for division by 5).
3. We may go to multiple of 5 which is larger than x. This can be achieved by just adding (5 - x%5) to x and then divid x by 5. Here total operations = 5 - x%5 ( this many time increment )  + 1( for division by 5).
4. We may go to multiple of 11 which is smaller than x. This can be achieved by just subtracting x%11 from x and divide x by 11. Here total operations = x%11 ( this many time decreament )  + 1( for division by 11).
5. We may go to multiple of 11 which is larger than x. This can be achieved by just adding (11 - x%11) to x and then divid x by 11. Here total operations = 11 - x%11 ( this many time increment )  + 1( for division by 11).
- With considereing above cases we need to write recursive code to find the min operations.

**Complexity**

- Time : O(N)
- Space : O(N)

**C++**

**Java**

---

<b>Here is an article of my last interview experience - A Journey to FAANG Company, I recomand you to go through this to know which all resources I have used & how I cracked interview at Amazon:
https://leetcode.com/discuss/interview-experience/3171859/Journey-to-a-FAANG-Company-Amazon-or-SDE2-(L5)-or-Bangalore-or-Oct-2022-Accepted

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-x-and-y-equal/solutions/4518333/)_

```java
import java.util.*;

public class Solution2998_MinimumNumberOfOperationsToMakeXAndYEqual {
    public int minimumOperationsToMakeEqual(int x, int y) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2998_MinimumNumberOfOperationsToMakeXAndYEqualTest.java`](../../../../../../test/java/leetcode/dp/lc_2998_minimum_number_of_operations_to_make_x_and_y_equal/java/Solution2998_MinimumNumberOfOperationsToMakeXAndYEqualTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

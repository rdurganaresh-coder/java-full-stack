<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2513 — Minimize the Maximum of Two Arrays

### *Binary Search · Math, Binary Search, Number Theory, Least Common Multiple, Inclusion-Exclusion Principle*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2513** | 🟡 Medium | Math, Binary Search, Number Theory, Least Common Multiple, Inclusion-Exclusion Principle | [`Solution2513_MinimizeTheMaximumOfTwoArrays.java`](./Solution2513_MinimizeTheMaximumOfTwoArrays.java) | [Open Problem](https://leetcode.com/problems/minimize-the-maximum-of-two-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We have two arrays `arr1` and `arr2` which are initially empty. You need to add positive integers to them such that they satisfy all the following conditions:

  * `arr1` contains `uniqueCnt1` **distinct** positive integers, each of which is **not divisible** by `divisor1`.
  * `arr2` contains `uniqueCnt2` **distinct** positive integers, each of which is **not divisible** by `divisor2`.
  * **No** integer is present in both `arr1` and `arr2`.



Given `divisor1`, `divisor2`, `uniqueCnt1`, and `uniqueCnt2`, return _the**minimum possible maximum** integer that can be present in either array_.

**Example 1:**
    
    
    **Input:** divisor1 = 2, divisor2 = 7, uniqueCnt1 = 1, uniqueCnt2 = 3
    **Output:** 4
    **Explanation:** 
    We can distribute the first 4 natural numbers into arr1 and arr2.
    arr1 = [1] and arr2 = [2,3,4].
    We can see that both arrays satisfy all the conditions.
    Since the maximum value is 4, we return it.
    

**Example 2:**
    
    
    **Input:** divisor1 = 3, divisor2 = 5, uniqueCnt1 = 2, uniqueCnt2 = 1
    **Output:** 3
    **Explanation:** 
    Here arr1 = [1,2], and arr2 = [3] satisfy all conditions.
    Since the maximum value is 3, we return it.

**Example 3:**
    
    
    **Input:** divisor1 = 2, divisor2 = 4, uniqueCnt1 = 8, uniqueCnt2 = 2
    **Output:** 15
    **Explanation:** 
    Here, the final possible arrays can be arr1 = [1,3,5,7,9,11,13,15], and arr2 = [2,6].
    It can be shown that it is not possible to obtain a lower maximum satisfying all conditions. 
    

**Constraints:**

  * `2 <= divisor1, divisor2 <= 10^5`
  * `1 <= uniqueCnt1, uniqueCnt2 < 10^9`
  * `2 <= uniqueCnt1 + uniqueCnt2 <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2513_MinimizeTheMaximumOfTwoArrays.java`](./Solution2513_MinimizeTheMaximumOfTwoArrays.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Please pull this [commit](https://github.com/gaosanyong/leetcode/commit/3ffc910c12ff8c84890fb15351216a0fa85dc3ac) for solutions of biweekly 94.

**Intuition**
Here, we can use binary search to look for the tightest upper bound. Given a value `x`, the condition for `x` to be a valid upper bound is that
1) there is enough number between 1 to `x` that are not divisible by `divisor1`;
2) there is enough number between 1 to `x` that are not divisible by `divisor2`;
3) in the overlapping area, if some numbers are allocated to cover `uniqueCnt1` they cannot be used to cover `uniqueCnt2`.

**C++**

**Java**

**Python3**

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-maximum-of-two-arrays/solutions/2946621/)_

```java
import java.util.*;

public class Solution2513_MinimizeTheMaximumOfTwoArrays {
    public int minimizeSet(int divisor1, int divisor2, int uniqueCnt1, int uniqueCnt2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2513_MinimizeTheMaximumOfTwoArraysTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2513_minimize_the_maximum_of_two_arrays/java/Solution2513_MinimizeTheMaximumOfTwoArraysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

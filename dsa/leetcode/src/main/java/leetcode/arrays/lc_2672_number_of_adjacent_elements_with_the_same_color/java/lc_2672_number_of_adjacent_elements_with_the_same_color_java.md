<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2672 — Number of Adjacent Elements With the Same Color

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2672** | 🟡 Medium | Array | [`Solution2672_NumberOfAdjacentElementsWithTheSameColor.java`](./Solution2672_NumberOfAdjacentElementsWithTheSameColor.java) | [Open Problem](https://leetcode.com/problems/number-of-adjacent-elements-with-the-same-color/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` representing an array `colors` of length `n` where all elements are set to 0's meaning **uncolored**. You are also given a 2D integer array `queries` where `queries[i] = [index_i, color_i]`. For the `i^th` **query** :

  * Set `colors[index_i]` to `color_i`.
  * Count the number of adjacent pairs in `colors` which have the same color (regardless of `color_i`).



Return an array `answer` of the same length as `queries` where `answer[i]` is the answer to the `i^th` query.

**Example 1:**

**Input:** n = 4, queries = [[0,2],[1,2],[3,1],[1,1],[2,1]]

**Output:** [0,1,1,0,2]

**Explanation:**

  * Initially array colors = [0,0,0,0], where 0 denotes uncolored elements of the array.
  * After the 1^st query colors = [2,0,0,0]. The count of adjacent pairs with the same color is 0.
  * After the 2^nd query colors = [2,2,0,0]. The count of adjacent pairs with the same color is 1.
  * After the 3^rd query colors = [2,2,0,1]. The count of adjacent pairs with the same color is 1.
  * After the 4^th query colors = [2,1,0,1]. The count of adjacent pairs with the same color is 0.
  * After the 5^th query colors = [2,1,1,1]. The count of adjacent pairs with the same color is 2.



**Example 2:**

**Input:** n = 1, queries = [[0,100000]]

**Output:** [0]

**Explanation:**

After the 1^st query colors = [100000]. The count of adjacent pairs with the same color is 0.

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `0 <= index_i <= n - 1`
  * `1 <= color_i <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2672_NumberOfAdjacentElementsWithTheSameColor.java`](./Solution2672_NumberOfAdjacentElementsWithTheSameColor.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Create the nums array and track the count of adjacent numbers that are same

**Approach**

* Create the array `nums`
* For each query first check if the values at `index - 1` or `index + 1` are the same as `nums[index]`. If any of them are equal, **decrement** the counter
* Update the value of `nums[index]`
* Now check if values at `index - 1` or `index + 1` are the same as `nums[index]`. If any of them are equal, **increment** the counter

**Complexity**

- Time complexity: O(n)

- Space complexity: O(n)

**Shorter Version**

**Python3**:

**C++**:

_Explanation source: [original post](https://leetcode.com/problems/number-of-adjacent-elements-with-the-same-color/solutions/3494883/)_

```java
import java.util.*;

public class Solution2672_NumberOfAdjacentElementsWithTheSameColor {
    public int[] colorTheArray(int n, int[][] queries) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2672_NumberOfAdjacentElementsWithTheSameColorTest.java`](../../../../../../test/java/leetcode/arrays/lc_2672_number_of_adjacent_elements_with_the_same_color/java/Solution2672_NumberOfAdjacentElementsWithTheSameColorTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

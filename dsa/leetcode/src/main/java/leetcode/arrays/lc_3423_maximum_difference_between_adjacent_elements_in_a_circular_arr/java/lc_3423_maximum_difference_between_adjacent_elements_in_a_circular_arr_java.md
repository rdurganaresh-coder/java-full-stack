<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3423 — Maximum Difference Between Adjacent Elements in a Circular Array

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3423** | 🟢 Easy | Array | [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach1.java`](./Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach1.java) · [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2.java`](./Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2.java) · [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3.java`](./Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-difference-between-adjacent-elements-in-a-circular-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **circular** array `nums`, find the **maximum** absolute difference between adjacent elements.

**Note** : In a circular array, the first and last elements are adjacent.

**Example 1:**

**Input:** nums = [1,2,4]

**Output:** 3

**Explanation:**

Because `nums` is circular, `nums[0]` and `nums[2]` are adjacent. They have the maximum absolute difference of `|4 - 1| = 3`.

**Example 2:**

**Input:** nums = [-5,-10,-5]

**Output:** 5

**Explanation:**

The adjacent elements `nums[0]` and `nums[1]` have the maximum absolute difference of `|-5 - (-10)| = 5`.

**Constraints:**

  * `2 <= nums.length <= 100`
  * `-100 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach1.java`](./Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach1.java)

```java
import java.util.*;

public class Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach1 {

    public int maxAdjacentDistance(int[] nums) {
        int n = nums.length;
        int res = Math.abs(nums[0] - nums[n - 1]);
        for (int i = 0; i < n - 1; ++i) {
            res = Math.max(res, Math.abs(nums[i] - nums[i + 1]));
        }
        return res;
    }
}
```

### 💡 Approach 2: Using Brute Force |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2.java`](./Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2.java)

#### 📝 Explanation

**🚀 Using Brute Force**

- Simply traverse through all the elements and **track the maximum difference** between adjacent elements in a variable `maxi`.
- Return `maxi` at the end.
---
**🛠️ Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-adjacent-elements-in-a-circular-array/solutions/6833454/)_

```java
import java.util.*;

public class Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2 {
    public int maxAdjacentDistance(int[] nums) {
        int maxi = 0;
        for (int i = 0; i < nums.length - 1; i++)
            maxi = Math.max(maxi, Math.abs(nums[i + 1] - nums[i]));
        maxi = Math.max(maxi, Math.abs(nums[nums.length - 1] - nums[0]));
        return maxi;
    }
}
```

### 💡 Approach 3: CPP / JAVA / PYTHON ||🫅Array ||👍100% beats ||😊easy to understand — [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3.java`](./Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3.java)

#### 📝 Explanation

**Intuition**

The goal is to find the maximum absolute difference between any two adjacent elements in the array. A straightforward way is to compare every adjacent pair and compute their absolute differences. We also consider the absolute difference between the first and last element, assuming a circular connection.

---
**Approach**

- Traverse the array from index `0` to `n-2` and compute the absolute difference between each `nums[i]` and `nums[i+1]`.
- Additionally, compare the first and last elements, i.e., `abs(nums[0] - nums[n-1])`.
- Keep updating a `maxa` variable that holds the maximum value encountered during the traversal.
- Finally, return `maxa` as the result.

---
**Complexity**

- **Time complexity:** $$O(n)$$ — where `n` is the size of the array. We scan through the array once.
- **Space complexity:** $$O(1)$$ — only a constant amount of extra space is used.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-adjacent-elements-in-a-circular-array/solutions/6834237/)_

```java
import java.util.*;

public class Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3 {
    public int maxAdjacentDistance(int[] nums) {
        int n = nums.length;
        int maxa = Math.abs(nums[0] - nums[n - 1]);
        for (int i = 0; i < n - 1; i++) {
            maxa = Math.max(maxa, Math.abs(nums[i] - nums[i + 1]));
        }
        return maxa;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3423_maximum_difference_between_adjacent_elements_in_a_circular_arr/java/Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach1Test.java)
- [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3423_maximum_difference_between_adjacent_elements_in_a_circular_arr/java/Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2Test.java)
- [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3423_maximum_difference_between_adjacent_elements_in_a_circular_arr/java/Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

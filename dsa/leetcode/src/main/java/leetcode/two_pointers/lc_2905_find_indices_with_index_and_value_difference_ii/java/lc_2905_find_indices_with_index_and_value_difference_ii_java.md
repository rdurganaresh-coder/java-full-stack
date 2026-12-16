<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2905 — Find Indices With Index and Value Difference II

### *Sliding Window & Two Pointers · Array, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2905** | 🟡 Medium | Array, Two Pointers | [`Solution2905_FindIndicesWithIndexAndValueDifferenceIi.java`](./Solution2905_FindIndicesWithIndexAndValueDifferenceIi.java) | [Open Problem](https://leetcode.com/problems/find-indices-with-index-and-value-difference-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` having length `n`, an integer `indexDifference`, and an integer `valueDifference`.

Your task is to find **two** indices `i` and `j`, both in the range `[0, n - 1]`, that satisfy the following conditions:

  * `abs(i - j) >= indexDifference`, and
  * `abs(nums[i] - nums[j]) >= valueDifference`



Return _an integer array_ `answer`, _where_ `answer = [i, j]` _if there are two such indices_ , _and_ `answer = [-1, -1]` _otherwise_. If there are multiple choices for the two indices, return _any of them_.

**Note:** `i` and `j` may be **equal**.

**Example 1:**
    
    
    **Input:** nums = [5,1,4,1], indexDifference = 2, valueDifference = 4
    **Output:** [0,3]
    **Explanation:** In this example, i = 0 and j = 3 can be selected.
    abs(0 - 3) >= 2 and abs(nums[0] - nums[3]) >= 4.
    Hence, a valid answer is [0,3].
    [3,0] is also a valid answer.
    

**Example 2:**
    
    
    **Input:** nums = [2,1], indexDifference = 0, valueDifference = 0
    **Output:** [0,0]
    **Explanation:** In this example, i = 0 and j = 0 can be selected.
    abs(0 - 0) >= 0 and abs(nums[0] - nums[0]) >= 0.
    Hence, a valid answer is [0,0].
    Other valid answers are [0,1], [1,0], and [1,1].
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3], indexDifference = 2, valueDifference = 4
    **Output:** [-1,-1]
    **Explanation:** In this example, it can be shown that it is impossible to find two indices that satisfy both conditions.
    Hence, [-1,-1] is returned.

**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`
  * `0 <= indexDifference <= 10^5`
  * `0 <= valueDifference <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2905_FindIndicesWithIndexAndValueDifferenceIi.java`](./Solution2905_FindIndicesWithIndexAndValueDifferenceIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The brute force solution is two `for` loop to check all pairs.

If index difference `d = 1`,
it will be more straight forward,
we can iterate the array `A`,
and keep minimum and maximum in the prefix of `A`.
<br>

**Explanation**

For `d > 1`, we can do the same thing.
`mini` is the index of minimum element in the prefix of `A`.
`maxi` is the index of maximum element in the prefix of `A`.

Iterate `A[i]` from `A[d]` to `A[n - 1]`,
We compare `A[i - d]` with `A[mini]` and `A[maxi]`,
and update `mini` and `maxi`.

Then check if `A[i]` has enough value difference from `A[mini]` and `A[maxi]`.
If so, we return the pair.

Finally, if we find nothing, we return `[-1, -1]`.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/find-indices-with-index-and-value-difference-ii/solutions/4169743/)_

```java
import java.util.*;

public class Solution2905_FindIndicesWithIndexAndValueDifferenceIi {
    public int[] findIndices(int[] nums, int indexDifference, int valueDifference) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2905_FindIndicesWithIndexAndValueDifferenceIiTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2905_find_indices_with_index_and_value_difference_ii/java/Solution2905_FindIndicesWithIndexAndValueDifferenceIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2826 — Sorting Three Groups

### *Dynamic Programming · Array, Binary Search, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2826** | 🟡 Medium | Array, Binary Search, Dynamic Programming | [`Solution2826_SortingThreeGroups.java`](./Solution2826_SortingThreeGroups.java) | [Open Problem](https://leetcode.com/problems/sorting-three-groups/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. Each element in `nums` is 1, 2 or 3. In each operation, you can remove an element from `nums`. Return the **minimum** number of operations to make `nums` **non-decreasing**.

**Example 1:**

**Input:** nums = [2,1,3,2,1]

**Output:** 3

**Explanation:**

One of the optimal solutions is to remove `nums[0]`, `nums[2]` and `nums[3]`.

**Example 2:**

**Input:** nums = [1,3,2,1,3,3]

**Output:** 2

**Explanation:**

One of the optimal solutions is to remove `nums[1]` and `nums[2]`.

**Example 3:**

**Input:** nums = [2,2,2,2,3,3]

**Output:** 0

**Explanation:**

`nums` is already non-decreasing.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 3`



**Follow-up:** Can you come up with an algorithm that runs in `O(n)` time complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2826_SortingThreeGroups.java`](./Solution2826_SortingThreeGroups.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Solution 1: Brute Force**

The question asks us to make `A[i]` increasing from 1 to 3.
We assume:
from `A[0]` to `A[i - 1]` are 0s
from `A[i]` to `A[j - 1]` are 1s
from `A[j]` to `A[n - 1]` are 2s.

Brute force `i` and `j`,
and count the number of operation,
return the minimum.

Time `O(n^3)`, Space `O(1)`.

The `for` loops for `i` and `j` are `O(n^2)`
The `for` loop for `k` is `O(n)`,
and can be improved to `O(1)` by pre calculating the prefix count of `1,2,3`.
So the total can be improved Time `O(n^2)` Space `O(1)`

Brute force with O(1) space is at least expected.

**C++**

<br>

**Solution 2: DP**

To improve from `O(n^2)` to `O(n)`,
Let\'s solve it by `dp`.

Use `a` presents the operation to make sequence all 1s
Use `b` presents the operation to make sequence incresing from 1 to 2
Use `c` presents the operation to make sequence incresing from 1 to 3

Time `O(kn)`, Space `O(k)`, where `k = 3`.

**Java**

**C++**

**Python**

<br>

**Solution 3: DP**

`dp[k]` means the number of operation we need,
to make `A` increasing from `1` to `k`.

Initial all `dp[k]` as `n`, since at most `n` elements.

Iterate each `a` in `A`,
and we update `dp[a]--`,
since one more `a` in the array,
we save one operation.

Then update `dp[k] = min(dp[k], dp[k - 1])`,
because sequence from `1` to `k - 1` is a special kind of
sequence from `1` to `k`,
but missing `k` in the sequence.

Finally return `dp[3]`.

Time `O(kn)`, Space `O(k)`, where `k = 3`.
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/sorting-three-groups/solutions/3932395/)_

```java
import java.util.*;

public class Solution2826_SortingThreeGroups {
    public int minimumOperations(List<Integer> nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2826_SortingThreeGroupsTest.java`](../../../../../../test/java/leetcode/dp/lc_2826_sorting_three_groups/java/Solution2826_SortingThreeGroupsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

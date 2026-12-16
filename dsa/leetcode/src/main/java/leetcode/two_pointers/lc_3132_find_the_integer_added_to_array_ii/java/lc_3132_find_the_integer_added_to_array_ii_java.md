<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3132 — Find the Integer Added to Array II

### *Sliding Window & Two Pointers · Array, Two Pointers, Sorting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3132** | 🟡 Medium | Array, Two Pointers, Sorting, Enumeration | [`Solution3132_FindTheIntegerAddedToArrayIi.java`](./Solution3132_FindTheIntegerAddedToArrayIi.java) | [Open Problem](https://leetcode.com/problems/find-the-integer-added-to-array-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2`.

We say that `nums2` is reachable from `nums1` with an integer `x` if there exist two elements in `nums1` that, when removed, and `x` is added to all the remaining elements of `nums1` (or subtracted in the case of a negative `x`), the resulting array becomes equal to `nums2`. Two arrays are considered **equal** when they contain the same integers with the same frequencies.

Return the **minimum** possible integer `x` that makes `nums2` reachable from `nums1`.

It is guaranteed that `nums2` is reachable from `nums1` with at least one `x`.

**Example 1:**

**Input:** nums1 = [4,20,16,12,8], nums2 = [14,18,10]

**Output:** -2

**Explanation:**

After removing elements at indices `[0,4]` and adding -2, `nums1` becomes `[18,14,10]`.

**Example 2:**

**Input:** nums1 = [3,5,5,3], nums2 = [7,7]

**Output:** 2

**Explanation:**

After removing elements at indices `[0,3]` and adding 2, `nums1` becomes `[7,7]`.

**Constraints:**

  * `3 <= nums1.length <= 200`
  * `nums2.length == nums1.length - 2`
  * `0 <= nums1[i], nums2[i] <= 1000`
  * It is guaranteed that `nums2` is reachable from `nums1` with at least one `x`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3132_FindTheIntegerAddedToArrayIi.java`](./Solution3132_FindTheIntegerAddedToArrayIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Sort both the arrays to match the smallest number
Since only 2 elements are deleted from `nums1`, Its guaranteed that `nums2[0]` must match with one of `nums1[0]` ,`nums1[1]` and `nums1[2]`.
Hence the possible differences we can have are
1. `nums2[0]`-`nums1[0]`
2. `nums2[0]`-`nums1[1]`
3. `nums2[0]`-`nums1[2]`

**Approach**

- Sort both `nums1` and `nums2`.
- Computed the 3 possible `diffs` as per intuition.
- Iterate through these 3 possible `diffs` we have computed  and check whether all elements have same diff with maximum of 2 elements not satisfying the `diff`.
- Return the minimum of the valid `diff`

**Complexity**

- Time complexity:
$$O(sorting)$$

- Space complexity:
$$O(sorting)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-integer-added-to-array-ii/solutions/5082113/)_

```java
import java.util.*;

public class Solution3132_FindTheIntegerAddedToArrayIi {
    public int minimumAddedInteger(int[] nums1, int[] nums2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3132_FindTheIntegerAddedToArrayIiTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_3132_find_the_integer_added_to_array_ii/java/Solution3132_FindTheIntegerAddedToArrayIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

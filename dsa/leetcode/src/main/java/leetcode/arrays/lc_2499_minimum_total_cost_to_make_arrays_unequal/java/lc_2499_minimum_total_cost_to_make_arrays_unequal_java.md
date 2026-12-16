<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2499 — Minimum Total Cost to Make Arrays Unequal

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2499** | 🔴 Hard | Array, Hash Table, Greedy, Counting | [`Solution2499_MinimumTotalCostToMakeArraysUnequal.java`](./Solution2499_MinimumTotalCostToMakeArraysUnequal.java) | [Open Problem](https://leetcode.com/problems/minimum-total-cost-to-make-arrays-unequal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `nums1` and `nums2`, of equal length `n`.

In one operation, you can swap the values of any two indices of `nums1`. The **cost** of this operation is the **sum** of the indices.

Find the **minimum** total cost of performing the given operation **any** number of times such that `nums1[i] != nums2[i]` for all `0 <= i <= n - 1` after performing all the operations.

Return _the**minimum total cost** such that _`nums1` and `nums2` _satisfy the above condition_. In case it is not possible, return `-1`.

**Example 1:**
    
    
    **Input:** nums1 = [1,2,3,4,5], nums2 = [1,2,3,4,5]
    **Output:** 10
    **Explanation:** 
    One of the ways we can perform the operations is:
    - Swap values at indices 0 and 3, incurring cost = 0 + 3 = 3. Now, nums1 = [4,2,3,1,5]
    - Swap values at indices 1 and 2, incurring cost = 1 + 2 = 3. Now, nums1 = [4,3,2,1,5].
    - Swap values at indices 0 and 4, incurring cost = 0 + 4 = 4. Now, nums1 =[5,3,2,1,4].
    We can see that for each index i, nums1[i] != nums2[i]. The cost required here is 10.
    Note that there are other ways to swap values, but it can be proven that it is not possible to obtain a cost less than 10.
    

**Example 2:**
    
    
    **Input:** nums1 = [2,2,2,1,3], nums2 = [1,2,2,3,3]
    **Output:** 10
    **Explanation:** 
    One of the ways we can perform the operations is:
    - Swap values at indices 2 and 3, incurring cost = 2 + 3 = 5. Now, nums1 = [2,2,1,2,3].
    - Swap values at indices 1 and 4, incurring cost = 1 + 4 = 5. Now, nums1 = [2,3,1,2,2].
    The total cost needed here is 10, which is the minimum possible.
    

**Example 3:**
    
    
    **Input:** nums1 = [1,2,2], nums2 = [1,2,2]
    **Output:** -1
    **Explanation:** 
    It can be shown that it is not possible to satisfy the given conditions irrespective of the number of operations we perform.
    Hence, we return -1.
    

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `1 <= n <= 10^5`
  * `1 <= nums1[i], nums2[i] <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2499_MinimumTotalCostToMakeArraysUnequal.java`](./Solution2499_MinimumTotalCostToMakeArraysUnequal.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

> **I know almost nothing about English, pointing out the mistakes in my article would be much appreciated.**

> **In addition, I\'m too weak, please be critical of my ideas.**

> **Vote welcome if this solution helped.**
---
**Intuition**

1. Define "internally" as indexes $i$ satisfy $$a[i] = b[i]$$. It seems that swap internally should be done as much as possible, but there is no guarantee that internal swapping is always possible.
2. Every time an internal pair $i,j$ which $$i \
e j$$ is found, an internal swap can be completed. So if we can swap internally for whole array, the $$ S = {\\sum_{a[i]=b[i]}^{} i} $$ will be the result.
3. In which condition we must swap externally? Obviously only if the number of internal swaps is insufficient.
4. Why not sufficient? An obvious case is that there is a value occurs more than half of the inner. In mathematics, that is, **the majority is more than a half**.
5. Another case is the internal number is odd, so it must remain one index. Fortunately, **we have the freedom to choose any index as the remainder, the other indexes will always matchable**.
6. How to choose? Since the chosen index will swap externally, we strongly want it can swap with `0`. Is it guaranteed to find such an index? The answer is "Yes".
7. Because the majority is less than half, there are **at least 3 different value inside**. So we can always find a $$i$$ which satisfy $$a[i] \
e a[0]$$ and $$ a[i] \
e b[0]$$. Choose this $$i$$ as the remainder, we can still maintain the result as $$S$$.
8. Finally, if we are forced to do external swaps, we should choose the smallest possible indexes.

**Approach**

Through the above analysis, the problem becomes:
1. How to find the majority?
2. If the majority is greater than half, which external indexes can be included for swapping?

Solve these questions sequentially:

1.  It\'s a classical problem: [LeetCode 169](https://leetcode.com/problems/majority-element/), can be solved in $O(1)$ space complexity with [Boyer\u2013Moore majority vote algorithm](https://en.wikipedia.org/wiki/Boyer%E2%80%93Moore_majority_vote_algorithm).
2. First, the newly included $$j$$ must be external. Secondly, the newly included $$a[j]$$ and $$b[j]$$ can\'t be majority, otherwise there will be an equal situation after the swap. Finally enumerate from small to large until the number is sufficient.

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-total-cost-to-make-arrays-unequal/solutions/2988658/)_

```java
import java.util.*;

public class Solution2499_MinimumTotalCostToMakeArraysUnequal {
    public long minimumTotalCost(int[] nums1, int[] nums2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2499_MinimumTotalCostToMakeArraysUnequalTest.java`](../../../../../../test/java/leetcode/arrays/lc_2499_minimum_total_cost_to_make_arrays_unequal/java/Solution2499_MinimumTotalCostToMakeArraysUnequalTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

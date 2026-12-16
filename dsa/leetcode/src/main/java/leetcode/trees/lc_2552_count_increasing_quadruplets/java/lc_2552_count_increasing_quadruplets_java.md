<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2552 — Count Increasing Quadruplets

### *Trees & Tries · Array, Dynamic Programming, Binary Indexed Tree, Enumeration, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2552** | 🔴 Hard | Array, Dynamic Programming, Binary Indexed Tree, Enumeration, Prefix Sum | [`Solution2552_CountIncreasingQuadruplets.java`](./Solution2552_CountIncreasingQuadruplets.java) | [Open Problem](https://leetcode.com/problems/count-increasing-quadruplets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** integer array `nums` of size `n` containing all numbers from `1` to `n`, return _the number of increasing quadruplets_.

A quadruplet `(i, j, k, l)` is increasing if:

  * `0 <= i < j < k < l < n`, and
  * `nums[i] < nums[k] < nums[j] < nums[l]`.



**Example 1:**
    
    
    **Input:** nums = [1,3,2,4,5]
    **Output:** 2
    **Explanation:** 
    - When i = 0, j = 1, k = 2, and l = 3, nums[i] < nums[k] < nums[j] < nums[l].
    - When i = 0, j = 1, k = 2, and l = 4, nums[i] < nums[k] < nums[j] < nums[l]. 
    There are no other quadruplets, so we return 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 0
    **Explanation:** There exists only one quadruplet with i = 0, j = 1, k = 2, l = 3, but since nums[j] < nums[k], we return 0.
    

**Constraints:**

  * `4 <= nums.length <= 4000`
  * `1 <= nums[i] <= nums.length`
  * All the integers of `nums` are **unique**. `nums` is a permutation.

---

## ☕ Java Solutions

### 💡 Approach 1: [C++|Java|Python3] Cleanest Code with Clarification O(n^2) — [`Solution2552_CountIncreasingQuadruplets.java`](./Solution2552_CountIncreasingQuadruplets.java)

#### 📝 Explanation

**Intuition**

The crux of this problem is to identify and count increasing quadruplets. To simplify the problem, let's break it down to count the **132 triplets** first, then leverage them to count **1324 quadruplets**.

1. **132 Triplet**: A triplet (i, j, k) that satisfies the condition `i < j < k` and `nums[i] < nums[k] < nums[j]`.

2. **1324 Quadruplet**: A quadruplet (i, j, k, l) that meets the criteria `i < j < k < l` and `nums[i] < nums[k] < nums[j] < nums[l]`.

**Approach**

We maintain an array `cnt` where `cnt[j]` stores the **count** of 132 triplets that using the current index number as the role `3` (index `j`) to construct 132 triplets. (*For example: if we have an array [1, 3, 2], there is only one 132 triplets in the list, the cnt array should looks like [0, 1, 0].*)

Assume we have already constructed a `cnt` for a prefix subarray of the `nums` array, we can introduce a new value `l` in `num` immidiately after the prefix, then iterate all previous stored `cnt[j]` (132 pattern counts); if `nums[l] > nums[j]`, they can form valid 1324 quadruplet patterns, thus we add `cnt[j]` into total 1324 counts.

To finalize our approach, we will iteratively introduce a new value `l` and works on the prefix array before it to count 1324 patterns. While iterating the index `j`, we also update `cnt[j]` by keeping track of the amount of numbers smaller than the current new value (`l`) in front of `j`, defined as `previous_small`. If `nums[l] < nums[j]`, the new value (`l`) is a potential `k` for `j` to form 132 triplets, and `previous_small` is the number of unique 132 triplets they can form together, so add `previous_small` to `cnt[j]`.

Note that in code, $i$ is actually `j`, $j$ is actually `l`, relate to above explanation.

**Complexity**

- Time complexity: $O(n^2)$

- Space complexity: $O(n)$

**Lets do some Simulation**

**Please Vote Up if this helps ;D**

_Explanation source: [original post](https://leetcode.com/problems/count-increasing-quadruplets/solutions/3111697/)_

```java
import java.util.*;

public class Solution2552_CountIncreasingQuadruplets {
    public long countQuadruplets(int[] nums) {
        int n = nums.length;
        long[] cnt = new long[n];
        long ans = 0;
        for (int j = 0; j < n; j++) {
            int prev_small = 0;
            for (int i = 0; i < j; i++) {
                if (nums[j] > nums[i]) {
                    prev_small++;
                    ans += cnt[i];
                } else if (nums[j] < nums[i]) {
                    cnt[i] += prev_small;
                }
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2552_CountIncreasingQuadrupletsTest.java`](../../../../../../test/java/leetcode/trees/lc_2552_count_increasing_quadruplets/java/Solution2552_CountIncreasingQuadrupletsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

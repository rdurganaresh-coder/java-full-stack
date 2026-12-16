<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #910 — Smallest Range II

### *Bit Manipulation & Math · Array, Math, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#910** | 🟡 Medium | Array, Math, Greedy, Sorting | [`Solution0910_SmallestRangeIi_Approach1.java`](./Solution0910_SmallestRangeIi_Approach1.java) · [`Solution0910_SmallestRangeIi_Approach2.java`](./Solution0910_SmallestRangeIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/smallest-range-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

For each index `i` where `0 <= i < nums.length`, change `nums[i]` to be either `nums[i] + k` or `nums[i] - k`.

The **score** of `nums` is the difference between the maximum and minimum elements in `nums`.

Return _the minimum**score** of _`nums` _after changing the values at each index_.

**Example 1:**
    
    
    **Input:** nums = [1], k = 0
    **Output:** 0
    **Explanation:** The score is max(nums) - min(nums) = 1 - 1 = 0.
    

**Example 2:**
    
    
    **Input:** nums = [0,10], k = 2
    **Output:** 6
    **Explanation:** Change nums to be [2, 8]. The score is max(nums) - min(nums) = 8 - 2 = 6.
    

**Example 3:**
    
    
    **Input:** nums = [1,3,6], k = 3
    **Output:** 3
    **Explanation:** Change nums to be [4, 6, 3]. The score is max(nums) - min(nums) = 6 - 3 = 3.
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `0 <= nums[i] <= 10^4`
  * `0 <= k <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0910_SmallestRangeIi_Approach1.java`](./Solution0910_SmallestRangeIi_Approach1.java)

```java
import java.util.*;

public class Solution0910_SmallestRangeIi_Approach1 {
    public int smallestRangeII(int[] A, int K) {
        int N = A.length;
        Arrays.sort(A);
        int ans = A[N-1] - A[0];

        for (int i = 0; i < A.length - 1; ++i) {
            int a = A[i], b = A[i+1];
            int high = Math.max(A[N-1] - K, a + K);
            int low = Math.min(A[0] + K, b - K);
            ans = Math.min(ans, high - low);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Beats 100% || MOST OPTIMAL SOLUTION || C++ || Python || JAVA — [`Solution0910_SmallestRangeIi_Approach2.java`](./Solution0910_SmallestRangeIi_Approach2.java)

#### 📝 Explanation

`Approach`:
1) `Base Case` → If `nums` has only one element, return `0` (Constraints 1 se shuru ho rahe hai).
2. sort `nums` → sorting helps in making `optimal +k and -k`.
3. `res` nikalo → The difference (`nums[n-1] - nums[0]`).
(res matlab result).
4. Iterate from `0` to `n-2`:
   - Compute the **maximum** possible value: `max(nums[n-1] - k, nums[i] + k)`.
   -  Compute the **minimum** possible value: `min(nums[0] + k, nums[i+1] - k)`.

**Time Complexity** → `O(N log N)`.

_Explanation source: [original post](https://leetcode.com/problems/smallest-range-ii/solutions/6349799/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution0910_SmallestRangeIi_Approach2 {
    public int smallestRangeII(int[] nums, int k) {
        int n = nums.length;
        if (n == 1) return 0;

        Arrays.sort(nums);
        int res = nums[n - 1] - nums[0]; // Initial max - min difference

        for (int i = 0; i < n - 1; i++) {
            int maxi = Math.max(nums[n - 1] - k, nums[i] + k);
            int mini = Math.min(nums[0] + k, nums[i + 1] - k);
            res = Math.min(res, maxi - mini);
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0910_SmallestRangeIi_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0910_smallest_range_ii/java/Solution0910_SmallestRangeIi_Approach1Test.java)
- [`Solution0910_SmallestRangeIi_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0910_smallest_range_ii/java/Solution0910_SmallestRangeIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2902 — Count of Sub-Multisets With Bounded Sum

### *Dynamic Programming · Array, Hash Table, Dynamic Programming, Sliding Window, Knapsack Problem, Multiple Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2902** | 🔴 Hard | Array, Hash Table, Dynamic Programming, Sliding Window, Knapsack Problem, Multiple Knapsack | [`Solution2902_CountOfSubMultisetsWithBoundedSum.java`](./Solution2902_CountOfSubMultisetsWithBoundedSum.java) | [Open Problem](https://leetcode.com/problems/count-of-sub-multisets-with-bounded-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of non-negative integers, and two integers `l` and `r`.

Return _the**count of sub-multisets** within_ `nums` _where the sum of elements in each subset falls within the inclusive range of_ `[l, r]`.

Since the answer may be large, return it modulo `10^9 + 7`.

A **sub-multiset** is an **unordered** collection of elements of the array in which a given value `x` can occur `0, 1, ..., occ[x]` times, where `occ[x]` is the number of occurrences of `x` in the array.

**Note** that:

  * Two **sub-multisets** are the same if sorting both sub-multisets results in identical multisets.
  * The sum of an **empty** multiset is `0`.



**Example 1:**
    
    
    **Input:** nums = [1,2,2,3], l = 6, r = 6
    **Output:** 1
    **Explanation:** The only subset of nums that has a sum of 6 is {1, 2, 3}.
    

**Example 2:**
    
    
    **Input:** nums = [2,1,4,2,7], l = 1, r = 5
    **Output:** 7
    **Explanation:** The subsets of nums that have a sum within the range [1, 5] are {1}, {2}, {4}, {2, 2}, {1, 2}, {1, 4}, and {1, 2, 2}.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,1,3,5,2], l = 3, r = 5
    **Output:** 9
    **Explanation:** The subsets of nums that have a sum within the range [3, 5] are {3}, {5}, {1, 2}, {1, 3}, {2, 2}, {2, 3}, {1, 1, 2}, {1, 1, 3}, and {1, 2, 2}.

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `0 <= nums[i] <= 2 * 10^4`
  * Sum of `nums` does not exceed `2 * 10^4`.
  * `0 <= l <= r <= 2 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: ☕ Java solution — [`Solution2902_CountOfSubMultisetsWithBoundedSum.java`](./Solution2902_CountOfSubMultisetsWithBoundedSum.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

This problem is similar to knapsack, so DP seems like a good approach.

**Approach**

We can try to approach this like a modified knapsack problem, where we take special care to account for duplicate elements. We can take care of duplicate elements by keeping a map from elements to their frequencies, then accounting for this while updating our cache.

However, this will TLE.

A key observation is to notice how the bounds state that $$\\mathrm{sum(nums)}\\le 2\\cdot 10^4$$. This means the number of distinct elements in $$\\mathrm{nums}$$ is limited. At best, we can have $1+2+\\dots+x\\le \\mathrm{sum(nums)}\\implies x\\le O(\\sqrt{\\mathrm{sum(nums)}})$ distinct elements. We can use this to our advantage.

Consider adding or not adding some element `num`, and let `cache[i]` be the number of ways to obtain a sum of `i`. One downside of our DP is that it is slow to update `cache[i] = cache[i] + cache[i - num] + cache[i - 2 * num] + ... + cache[i - freq * num]`, especially if `freq` is large (i.e. when the number of distinct elements is small).

However, we can speed this up by preprocessing with a prefix sum. This speeds up cases where the number of distinct elements is small, which is precisely what we want.

**Complexity**

- Time complexity: $$O(r\\cdot \\min(n, \\sqrt{\\mathrm{sum(nums)}}))$$, where $$n=\\mathrm{len(nums)}$$

- Space complexity: $$O(r + \\min(n, \\sqrt{\\mathrm{sum(nums)}}))$$

_Explanation source: [original post](https://leetcode.com/problems/count-of-sub-multisets-with-bounded-sum/solutions/4168064/)_

```java
import java.util.*;

public class Solution2902_CountOfSubMultisetsWithBoundedSum {
    private static final int MOD = (int) 1e9 + 7;

    public int countSubMultisets(List<Integer> nums, int l, int r) {
        int[] numsArray = nums.stream().mapToInt(Integer::intValue).toArray();
        return countSubMultisets(numsArray, l, r);
    }

    private int countSubMultisets(int[] nums, int l, int r) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        long[] dp = new long[r + 1];
        dp[0] = 1;

        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            int num = entry.getKey();
            int count = entry.getValue();

            if (num == 0) {
                dp[0] = (dp[0] + count) % MOD;
                continue;
            }

            long[] prefix = Arrays.copyOf(dp, dp.length);
            for (int i = num; i <= r; i++) {
                prefix[i] = (prefix[i] + prefix[i - num]) % MOD;
            }

            for (int j = r; j >= 1; j--) {
                int k = j - num * (count + 1);
                if (k < 0) {
                    dp[j] = prefix[j];
                } else {
                    dp[j] = (prefix[j] - prefix[k] + MOD) % MOD;
                }
            }
        }

        long result = 0;
        for (int i = l; i <= r; i++) {
            result = (result + dp[i]) % MOD;
        }
        return (int) result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2902_CountOfSubMultisetsWithBoundedSumTest.java`](../../../../../../test/java/leetcode/dp/lc_2902_count_of_sub_multisets_with_bounded_sum/java/Solution2902_CountOfSubMultisetsWithBoundedSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1879 — Minimum XOR Sum of Two Arrays

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation, Bitmask, Hungarian Algorithm, Bipartite Graph, Successive Shortest Path Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1879** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Bitmask, Hungarian Algorithm, Bipartite Graph, Successive Shortest Path Algorithm | [`Solution1879_MinimumXorSumOfTwoArrays.java`](./Solution1879_MinimumXorSumOfTwoArrays.java) | [Open Problem](https://leetcode.com/problems/minimum-xor-sum-of-two-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2` of length `n`.

The **XOR sum** of the two integer arrays is `(nums1[0] XOR nums2[0]) + (nums1[1] XOR nums2[1]) + ... + (nums1[n - 1] XOR nums2[n - 1])` (**0-indexed**).

  * For example, the **XOR sum** of `[1,2,3]` and `[3,2,1]` is equal to `(1 XOR 3) + (2 XOR 2) + (3 XOR 1) = 2 + 0 + 2 = 4`.



Rearrange the elements of `nums2` such that the resulting **XOR sum** is **minimized**.

Return _the**XOR sum** after the rearrangement_.

**Example 1:**
    
    
    **Input:** nums1 = [1,2], nums2 = [2,3]
    **Output:** 2
    **Explanation:** Rearrange nums2 so that it becomes [3,2].
    The XOR sum is (1 XOR 3) + (2 XOR 2) = 2 + 0 = 2.

**Example 2:**
    
    
    **Input:** nums1 = [1,0,3], nums2 = [5,3,4]
    **Output:** 8
    **Explanation:** Rearrange nums2 so that it becomes [5,4,3]. 
    The XOR sum is (1 XOR 5) + (0 XOR 4) + (3 XOR 3) = 4 + 4 + 0 = 8.
    

**Constraints:**

  * `n == nums1.length`
  * `n == nums2.length`
  * `1 <= n <= 14`
  * `0 <= nums1[i], nums2[i] <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Java solution using bitmask — [`Solution1879_MinimumXorSumOfTwoArrays.java`](./Solution1879_MinimumXorSumOfTwoArrays.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

We have a tight constraint here: n <= 14. Thus, we can just try all combinations.

For each position `i` in the first array, we\'ll try all elements in the second array that haven\'t been chosen before. We can use a bit mask to represent the chosen elements.

To avoid re-computing the same subproblem, we memoise the result for each bit mask.

> Thanks [LazyCoder16](https://leetcode.com/LazyCoder16) for pointing out that we do not need to memoise for `i`.

**C++**

**Java**

**Python 3**
Note that here we are inferring `i` by counting bits in `mask`. We can pass `i` as an argument, but it will increase the size of the LRU cache.

The `min` construction is a courtesy of [lee215](https://leetcode.com/lee215).

> Note that `@cahce` was introduced in Python 3.9, and it\'s a shorthand for `@lru_cache(maxsize=None)`

_Explanation source: [original post](https://leetcode.com/problems/minimum-xor-sum-of-two-arrays/solutions/1238641/)_

```java
import java.util.*;

public class Solution1879_MinimumXorSumOfTwoArrays {
    public int minimumXORSum(int[] nums1, int[] nums2) {
        int n = nums1.length;

        int mask = 1<<n;
        int[] dp = new int[mask];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for(int i = 0;i < mask-1;i++){
            int j = Integer.bitCount(i);

            for(int k = 0;k < n;k++){
                if((i & (1<<k)) == 0){
                    dp[i | (1<<k)] = Math.min(dp[i | (1<<k)], dp[i] + (nums1[j] ^ nums2[k]));
                }
            }
        }

        return dp[mask-1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1879_MinimumXorSumOfTwoArraysTest.java`](../../../../../../test/java/leetcode/dp/lc_1879_minimum_xor_sum_of_two_arrays/java/Solution1879_MinimumXorSumOfTwoArraysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3026 — Maximum Good Subarray Sum

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3026** | 🟡 Medium | Array, Hash Table, Prefix Sum | [`Solution3026_MaximumGoodSubarraySum.java`](./Solution3026_MaximumGoodSubarraySum.java) | [Open Problem](https://leetcode.com/problems/maximum-good-subarray-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of length `n` and a **positive** integer `k`.

A subarray of `nums` is called **good** if the **absolute difference** between its first and last element is **exactly** `k`, in other words, the subarray `nums[i..j]` is good if `|nums[i] - nums[j]| == k`.

Return _the**maximum** sum of a **good** subarray of _`nums`. _If there are no good subarrays_ _, return_`0`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5,6], k = 1
    **Output:** 11
    **Explanation:** The absolute difference between the first and last element must be 1 for a good subarray. All the good subarrays are: [1,2], [2,3], [3,4], [4,5], and [5,6]. The maximum subarray sum is 11 for the subarray [5,6].
    

**Example 2:**
    
    
    **Input:** nums = [-1,3,2,4,5], k = 3
    **Output:** 11
    **Explanation:** The absolute difference between the first and last element must be 3 for a good subarray. All the good subarrays are: [-1,3,2], and [2,4,5]. The maximum subarray sum is 11 for the subarray [2,4,5].
    

**Example 3:**
    
    
    **Input:** nums = [-1,-2,-3,-4], k = 2
    **Output:** -6
    **Explanation:** The absolute difference between the first and last element must be 2 for a good subarray. All the good subarrays are: [-1,-2,-3], and [-2,-3,-4]. The maximum subarray sum is -6 for the subarray [-1,-2,-3].
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`
  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3026_MaximumGoodSubarraySum.java`](./Solution3026_MaximumGoodSubarraySum.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Kadane Algorithm**

1. Traverse `nums`, use a Map/dict to store the current **minimum** prefix sum (excluding current value `num` so that it will possibly be included in a good subarray after following prefix sum deduction) for current value `num`;
2. Update the current good subarray max sum for current value `num`; That is, check the corresponding `num + k` and `num - k`, use current prefix sum deduct the **minimum** prefix sum for `num + k` and `num - k` to get **maximum** good subarray sum respectively, and update the afore-mentioned max sum accordingly;
3. Repeat `1` and `2` till the end of the traversal.

----

**Analysis:**

Time\uFF1A`O(n)`, space: `O(# of distinct numbers in nums)`.

-----

**Q & A**

*Q*: Java code return `runtime error` for Long.MIN_VALUE during contest. Why?

*A*: The following explanation is provided by **@rhythm_varshney**:

Error when serializing long: 9223372036854775807 out of range [-(2^53-1), 2^53-1]

Got above runtime error. In network requests made while running, I can see leetcode uses Graphql for endpoint management.
*[link not copied due to the rules of leetcode, please check his [original comment](https://leetcode.com/problems/maximum-good-subarray-sum/discuss/4671729/JavaPython-3-Prefix-Sum-O(n)-code./2241064)]*

I think some handling is missed in backend. Error can we reproduced by returning long max value.

_Explanation source: [original post](https://leetcode.com/problems/maximum-good-subarray-sum/solutions/4671729/)_

```java
import java.util.*;

public class Solution3026_MaximumGoodSubarraySum {
    public long maximumSubarraySum(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3026_MaximumGoodSubarraySumTest.java`](../../../../../../test/java/leetcode/arrays/lc_3026_maximum_good_subarray_sum/java/Solution3026_MaximumGoodSubarraySumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1749 — Maximum Absolute Sum of Any Subarray

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1749** | 🟡 Medium | Array, Dynamic Programming | [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach1.java`](./Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach1.java) · [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2.java`](./Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2.java) · [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3.java`](./Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-absolute-sum-of-any-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. The **absolute sum** of a subarray `[nums_l, nums_l+1, ..., nums_r-1, nums_r]` is `abs(nums_l + nums_l+1 + ... + nums_r-1 + nums_r)`.

Return _the**maximum** absolute sum of any **(possibly empty)** subarray of _`nums`.

Note that `abs(x)` is defined as follows:

  * If `x` is a negative integer, then `abs(x) = -x`.
  * If `x` is a non-negative integer, then `abs(x) = x`.



**Example 1:**
    
    
    **Input:** nums = [1,-3,2,3,-4]
    **Output:** 5
    **Explanation:** The subarray [2,3] has absolute sum = abs(2+3) = abs(5) = 5.
    

**Example 2:**
    
    
    **Input:** nums = [2,-5,1,-4,3,-2]
    **Output:** 8
    **Explanation:** The subarray [-5,1,-4] has absolute sum = abs(-5+1-4) = abs(-8) = 8.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach1.java`](./Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Youtube**

**🚀 **Beats 100% | Maximum Absolute Sum of Any Subarray**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

We are given an integer array **nums**, and we need to find the **maximum absolute sum of any subarray**.

- A **subarray** is a contiguous part of an array.
- The **absolute sum** is the sum of the subarray taken with absolute value.
- We need to **maximize this absolute sum** over all possible subarrays.

**Example**

**Input**

**Output**

**Explanation**

The subarray `[2, 3]` has the maximum absolute sum `|2 + 3| = 5`.

---

**🚀 Approach Overview**

**🔹 **Key Observations**

1. **Kadane’s Algorithm** can be modified to solve this efficiently.
2. Instead of just tracking the **maximum subarray sum**, we also track the **minimum subarray sum**.
3. The answer is `|maxSum - minSum|`, since flipping the sign of a negative subarray maximizes the absolute sum.

**🔹 **Strategy**

1. **Iterate through the array** while maintaining:
   - `maxSum`: The maximum running sum.
   - `minSum`: The minimum running sum.
   - `sum`: A cumulative sum to track both.
2. **Update `maxSum` and `minSum` dynamically** as we traverse.
3. The **result is `abs(maxSum - minSum)`**.

---

**⏳ Complexity Analysis**

- **Time Complexity:** `O(N)` → Single pass through the array.
- **Space Complexity:** `O(1)` → Only a few variables used.

---

**📝 Code Implementation**

**🔵 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python3 Solution**

---

**🔷 C Solution**

---

**🟡 JavaScript Solution**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/maximum-absolute-sum-of-any-subarray/solutions/6468793/)_

```java
import java.util.*;

public class Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach1 {

    public int maxAbsoluteSum(int[] nums) {
        int minPrefixSum = Integer.MAX_VALUE, maxPrefixSum = Integer.MIN_VALUE;
        int prefixSum = 0, maxAbsSum = 0;

        for (int i = 0; i < nums.length; i++) {
            // Prefix sum from index 0 to i
            prefixSum += nums[i];

            // Minimum & Maximum prefix sum we have seen so far
            minPrefixSum = Math.min(minPrefixSum, prefixSum);
            maxPrefixSum = Math.max(maxPrefixSum, prefixSum);

            if (prefixSum >= 0) {
                // If the prefixSum is positive, we will get the difference between prefixSum &
                // minPrefixSum
                maxAbsSum = Math.max(
                    maxAbsSum,
                    Math.max(prefixSum, prefixSum - minPrefixSum)
                );
            } else if (prefixSum <= 0) {
                // If the prefixSum is negative, we will get the absolute difference between
                // prefixSum & maxPrefixSum
                maxAbsSum = Math.max(
                    maxAbsSum,
                    Math.max(
                        Math.abs(prefixSum),
                        Math.abs(prefixSum - maxPrefixSum)
                    )
                );
            }
        }

        return maxAbsSum;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2.java`](./Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2.java)

```java
import java.util.*;

public class Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2 {

    public int maxAbsoluteSum(int[] nums) {
        int minPrefixSum = 0, maxPrefixSum = 0;
        int prefixSum = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];

            minPrefixSum = Math.min(minPrefixSum, prefixSum);
            maxPrefixSum = Math.max(maxPrefixSum, prefixSum);
        }

        return maxPrefixSum - minPrefixSum;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3.java`](./Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3.java)

```java
import java.util.*;

public class Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3 {

    public int maxAbsoluteSum(int[] nums) {
        int positiveSum = 0, negativeSum = 0, ans = 0;
        for (int num : nums) {
            positiveSum = Math.max(0, positiveSum + num);
            negativeSum = Math.min(0, negativeSum + num);
            ans = Math.max(ans, Math.max(positiveSum, Math.abs(negativeSum)));
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1749_maximum_absolute_sum_of_any_subarray/java/Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach1Test.java)
- [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1749_maximum_absolute_sum_of_any_subarray/java/Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2Test.java)
- [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1749_maximum_absolute_sum_of_any_subarray/java/Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

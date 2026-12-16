<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #918 — Maximum Sum Circular Subarray

### *Dynamic Programming · Array, Divide and Conquer, Dynamic Programming, Queue, Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#918** | 🟡 Medium | Array, Divide and Conquer, Dynamic Programming, Queue, Monotonic Queue | [`Solution0918_MaximumSumCircularSubarray_Approach1.java`](./Solution0918_MaximumSumCircularSubarray_Approach1.java) · [`Solution0918_MaximumSumCircularSubarray_Approach2.java`](./Solution0918_MaximumSumCircularSubarray_Approach2.java) · [`Solution0918_MaximumSumCircularSubarray_Approach3.java`](./Solution0918_MaximumSumCircularSubarray_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-sum-circular-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **circular integer array** `nums` of length `n`, return _the maximum possible sum of a non-empty**subarray** of _`nums`.

A **circular array** means the end of the array connects to the beginning of the array. Formally, the next element of `nums[i]` is `nums[(i + 1) % n]` and the previous element of `nums[i]` is `nums[(i - 1 + n) % n]`.

A **subarray** may only include each element of the fixed buffer `nums` at most once. Formally, for a subarray `nums[i], nums[i + 1], ..., nums[j]`, there does not exist `i <= k1`, `k2 <= j` with `k1 % n == k2 % n`.

**Example 1:**
    
    
    **Input:** nums = [1,-2,3,-2]
    **Output:** 3
    **Explanation:** Subarray [3] has maximum sum 3.
    

**Example 2:**
    
    
    **Input:** nums = [5,-3,5]
    **Output:** 10
    **Explanation:** Subarray [5,5] has maximum sum 5 + 5 = 10.
    

**Example 3:**
    
    
    **Input:** nums = [-3,-2,-3]
    **Output:** -2
    **Explanation:** Subarray [-2] has maximum sum -2.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 3 * 10^4`
  * `-3 * 10^4 <= nums[i] <= 3 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0918_MaximumSumCircularSubarray_Approach1.java`](./Solution0918_MaximumSumCircularSubarray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Before you start with this problem, please go and solve this problem: [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/)
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

We will be using Kadane's algorithm. But not the usual way. We need to keep and handle some additional things.

Let's think first, if this wasn't a circular array:

The subarray sum can be found like the image shown above.

When, we found the maximum subarray sum, colored in blue shade. The rest of the white places will give us minimum subarray sum.

Can we think similar intuition for the circular array?

The corner case for the circular array is the above image where maximum subarray sums are splitted. So, for this case, we need the minimum subarray sum.

As we have the minimum subarray sum, we can do `totalSum-minSum` and get the maximum subarray sum from it.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-circular-subarray/solutions/3066636/)_

```java
import java.util.*;

public class Solution0918_MaximumSumCircularSubarray_Approach1 {
    // This is the solution to Maximum Subarray, which is the maximum "normal sum"
    // The algorithm is known as Kadane's algorithm
    public int maxSubArray(int[] nums) {
        int currMax = nums[0];
        int maxSum = nums[0];
    
        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];
            currMax = Math.max(num, currMax + num);
            maxSum = Math.max(maxSum, currMax);
        }
        
        return maxSum;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0918_MaximumSumCircularSubarray_Approach2.java`](./Solution0918_MaximumSumCircularSubarray_Approach2.java)

```java
import java.util.*;

public class Solution0918_MaximumSumCircularSubarray_Approach2 {
    public int maxSubarraySumCircular(int[] nums) {
        final int n = nums.length;
        final int[] rightMax = new int[n];
        rightMax[n - 1] = nums[n - 1];
        int suffixSum = nums[n - 1];

        for (int i = n - 2; i >= 0; --i) {
            suffixSum += nums[i];
            rightMax[i] = Math.max(rightMax[i + 1], suffixSum);
        }

        int maxSum = nums[0];
        int specialSum = nums[0];
        int curMax = 0;
        for (int i = 0, prefixSum = 0; i < n; ++i) {
            // This is Kadane's algorithm.
            curMax = Math.max(curMax, 0) + nums[i];
            maxSum = Math.max(maxSum, curMax);

            prefixSum += nums[i];
            if (i + 1 < n) {
                specialSum = Math.max(specialSum, prefixSum + rightMax[i + 1]);
            }
        }

        return Math.max(maxSum, specialSum);  
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0918_MaximumSumCircularSubarray_Approach3.java`](./Solution0918_MaximumSumCircularSubarray_Approach3.java)

```java
import java.util.*;

public class Solution0918_MaximumSumCircularSubarray_Approach3 {
    public int maxSubarraySumCircular(int[] nums) {
        int curMax = 0;
        int curMin = 0;
        int maxSum = nums[0];
        int minSum = nums[0];
        int totalSum = 0;
        
        for (int num: nums) {
            // Normal Kadane's
            curMax = Math.max(curMax, 0) + num;
            maxSum = Math.max(maxSum, curMax);
            
            // Kadane's but with min to find minimum subarray
            curMin = Math.min(curMin, 0) + num;
            minSum = Math.min(minSum, curMin);
            
            totalSum += num;  
        }

        if (totalSum == minSum) {
            return maxSum;
        }
        
        return Math.max(maxSum, totalSum - minSum);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0918_MaximumSumCircularSubarray_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0918_maximum_sum_circular_subarray/java/Solution0918_MaximumSumCircularSubarray_Approach1Test.java)
- [`Solution0918_MaximumSumCircularSubarray_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0918_maximum_sum_circular_subarray/java/Solution0918_MaximumSumCircularSubarray_Approach2Test.java)
- [`Solution0918_MaximumSumCircularSubarray_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0918_maximum_sum_circular_subarray/java/Solution0918_MaximumSumCircularSubarray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

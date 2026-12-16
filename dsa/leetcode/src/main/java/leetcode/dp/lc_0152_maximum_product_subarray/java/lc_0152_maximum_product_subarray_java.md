<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #152 — Maximum Product Subarray

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#152** | 🟡 Medium | Array, Dynamic Programming | [`Solution0152_MaximumProductSubarray_Approach1.java`](./Solution0152_MaximumProductSubarray_Approach1.java) · [`Solution0152_MaximumProductSubarray_Approach2.java`](./Solution0152_MaximumProductSubarray_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-product-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, find a subarray that has the largest product, and return _the product_.

The test cases are generated so that the answer will fit in a **32-bit** integer.

**Note** that the product of an array with a single element is the value of that element.

**​​​​​​​Example 1:**
    
    
    **Input:** nums = [2,3,-2,4]
    **Output:** 6
    **Explanation:** [2,3] has the largest product 6.
    

**Example 2:**
    
    
    **Input:** nums = [-2,0,-1]
    **Output:** 0
    **Explanation:** The result cannot be 2, because [-2,-1] is not a subarray.
    

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `-10 <= nums[i] <= 10`
  * The product of any subarray of `nums` is **guaranteed** to fit in a **32-bit** integer.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Keep max and min values — [`Solution0152_MaximumProductSubarray_Approach1.java`](./Solution0152_MaximumProductSubarray_Approach1.java)

#### 📝 Explanation

In this article, we will explain the solution to the LeetCode problem "152. Maximum Product Subarray." This problem requires finding the largest product of a contiguous subarray within a given array of integers.

---

**Solution Video**

**Instead of reading this post, you’ll find it much easier to understand the topic by watching my video!**

**[⭐️ 152. Maximum Product Subarray video is available from here](https://youtu.be/b_8pqvT0pdE)**

Thank you for your support!

---

**Problem Requirements**

Given an array of integers, find the contiguous subarray (containing at least one number) which has the largest product.

**Example**

**Input:**

**Output:**

**Explanation:** The subarray [2,3] has the largest product, which is 6.

**Approach to Solve the Problem**

The key to solving this problem is understanding how negative numbers and zero affect the product of a subarray. A single negative number can turn the smallest product into the largest if multiplied correctly, so we must track both the maximum and minimum products at each step.

**Code Explanation**

**Key Insights**

1. **Initialize `res` with `max(nums)`**:
   - This handles edge cases where the input contains only one number or all numbers are negative.

2. **Track `cur_max` and `cur_min`**:
   - `cur_max`: The maximum product ending at the current position.
   - `cur_min`: The minimum product ending at the current position. This is crucial because a negative number multiplied by another negative number can result in a larger positive product.

3. **Iterate Through the Array**:
   - For each element `n`, calculate the potential maximum and minimum products by considering:
     - The product of the current `cur_max` with `n`.
     - The product of the current `cur_min` with `n`.
     - The current number `n` itself (in case starting fresh is better).

4. **Update `res`**:
   - Keep track of the global maximum product seen so far.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Example Walkthrough**

Let’s walk through the example `nums = [2,3,-2,4]` step by step:

**Initialization:**

**Iteration:**
- **n = 2:**
  - temp = 2 * cur_max = 2
  - cur_max = max(2, 2, 2) = 2
  - cur_min = min(2, 2, 2) = 2
  - res = max(3, 2) = 3

- **n = 3:**
  - temp = 2 * 3 = 6
  - cur_max = max(6, 6, 3) = 6
  - cur_min = min(6, 6, 3) = 3
  - res = max(3, 6) = 6

- **n = -2:**
  - temp = 6 * -2 = -12
  - cur_max = max(-12, 3 * -2, -2) = -2
  - cur_min = min(-12, 3 * -2, -2) = -12
  - res = max(6, -2) = 6

- **n = 4:**
  - temp = -2 * 4 = -8
  - cur_max = max(-8, -12 * 4, 4) = 4
  - cur_min = min(-8, -12 * 4, 4) = -48
  - res = max(6, 4) = 6

**Final Output:**

**Visualized Example**

Input Array:

Step-by-step progression:

**Complexity Analysis**

- **Time Complexity**: **O(n)**
  - We iterate through the array once, making constant-time calculations at each step.
- **Space Complexity**: **O(1)**
  - Only a few variables are used for tracking the state.

**Conclusion**

This solution leverages the properties of positive and negative numbers, efficiently keeping track of the maximum and minimum products at each step. It is both time and space efficient, making it an ideal approach to solving this problem.

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-subarray/solutions/6750676/)_

```java
import java.util.*;

public class Solution0152_MaximumProductSubarray_Approach1 {
    public int maxProduct(int[] nums) {
        int res = Integer.MIN_VALUE;
        for (int n : nums) {
            res = Math.max(res, n);
        }

        int curMax = 1, curMin = 1;

        for (int n : nums) {
            int temp = curMax * n;
            curMax = Math.max(temp, Math.max(curMin * n, n));
            curMin = Math.min(temp, Math.min(curMin * n, n));

            res = Math.max(res, curMax);
        }

        return res;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0152_MaximumProductSubarray_Approach2.java`](./Solution0152_MaximumProductSubarray_Approach2.java)

```java
import java.util.*;

public class Solution0152_MaximumProductSubarray_Approach2 {

    public int maxProduct(int[] nums) {
        if (nums.length == 1) return nums[0];

        int res = nums[0];
        int max = 1;
        int min = 1;

        for (int n : nums) {
            int tmp = max * n;
            max = Math.max(n, Math.max(tmp, min * n));
            min = Math.min(n, Math.min(tmp, min * n));
            res = Math.max(res, max);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0152_MaximumProductSubarray_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0152_maximum_product_subarray/java/Solution0152_MaximumProductSubarray_Approach1Test.java)
- [`Solution0152_MaximumProductSubarray_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0152_maximum_product_subarray/java/Solution0152_MaximumProductSubarray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

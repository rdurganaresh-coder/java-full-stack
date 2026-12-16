<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1800 — Maximum Ascending Subarray Sum

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1800** | 🟢 Easy | Array | [`Solution1800_MaximumAscendingSubarraySum_Approach1.java`](./Solution1800_MaximumAscendingSubarraySum_Approach1.java) · [`Solution1800_MaximumAscendingSubarraySum_Approach2.java`](./Solution1800_MaximumAscendingSubarraySum_Approach2.java) · [`Solution1800_MaximumAscendingSubarraySum_Approach3.java`](./Solution1800_MaximumAscendingSubarraySum_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-ascending-subarray-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of positive integers `nums`, return the **maximum** possible sum of an strictly increasing subarray in __`nums`.

A subarray is defined as a contiguous sequence of numbers in an array.

**Example 1:**
    
    
    **Input:** nums = [10,20,30,5,10,50]
    **Output:** 65
    **Explanation:**[5,10,50] is the ascending subarray with the maximum sum of 65.
    

**Example 2:**
    
    
    **Input:** nums = [10,20,30,40,50]
    **Output:** 150
    **Explanation:**[10,20,30,40,50] is the ascending subarray with the maximum sum of 150.
    

**Example 3:**
    
    
    **Input:** nums = [12,17,15,13,10,11,12]
    **Output:** 33
    **Explanation:**[10,11,12] is the ascending subarray with the maximum sum of 33.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1800_MaximumAscendingSubarraySum_Approach1.java`](./Solution1800_MaximumAscendingSubarraySum_Approach1.java)

```java
import java.util.*;

public class Solution1800_MaximumAscendingSubarraySum_Approach1 {

    public int maxAscendingSum(int[] nums) {
        int maxSum = 0;

        // Outer loop to start from each element in the array
        for (int startIdx = 0; startIdx < nums.length; startIdx++) {
            int currentSubarraySum = nums[startIdx];

            // Inner loop to check the next elements forming an ascending subarray
            for (
                int endIdx = startIdx + 1;
                endIdx < nums.length && nums[endIdx] > nums[endIdx - 1];
                endIdx++
            ) {
                currentSubarraySum += nums[endIdx];
            }

            // Update maxSum if we find a larger ascending subarray sum
            maxSum = Math.max(maxSum, currentSubarraySum);
        }

        return maxSum;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1800_MaximumAscendingSubarraySum_Approach2.java`](./Solution1800_MaximumAscendingSubarraySum_Approach2.java)

```java
import java.util.*;

public class Solution1800_MaximumAscendingSubarraySum_Approach2 {

    public int maxAscendingSum(int[] nums) {
        int maxSum = 0;
        int currentSubarraySum = nums[0];

        // Loop through the array starting from the second element
        for (int currentIdx = 1; currentIdx < nums.length; ++currentIdx) {
            if (nums[currentIdx] <= nums[currentIdx - 1]) {
                // If the current element is not greater than the previous one,
                // update maxSum
                maxSum = Math.max(maxSum, currentSubarraySum);
                // Reset the sum for the next ascending subarray
                currentSubarraySum = 0;
            }
            currentSubarraySum += nums[currentIdx];
        }

        // Final check after the loop ends to account for the last ascending
        // subarray
        return Math.max(maxSum, currentSubarraySum);
    }
}
```

### 💡 Approach 3: 3 line Solution | Explained | Example Walk-through | 100% BEATS — [`Solution1800_MaximumAscendingSubarraySum_Approach3.java`](./Solution1800_MaximumAscendingSubarraySum_Approach3.java)

#### 📝 Explanation

**Intuition**

We iterate through the array once, **extending** the current subarray sum when each number is greater than its predecessor and **resetting** it otherwise. This observation leads to a clean, \( O(n) \) solution with minimal code.

---

**Example Walk-through with Table**

**Given Input:**

| **Index (i)** | **nums[i]** | **Check:** \( nums[i] > nums[i-1] \) | **currentSum** Update          | **maxSum** Update         | **Comment**                    |
|---------------|-------------|---------------------------------------------------|--------------------------------|---------------------------|--------------------------------|
| 0             | 10          | *Initialization*                                  | `currentSum = 10`              | `maxSum = 10`             | Start with the first element.  |
| 1             | 20          | ✅ \(20 > 10\)                                   | `10 + 20 = 30`                 | `max(10, 30) = 30`         | Ascending sequence continues.  |
| 2             | 30          | ✅ \(30 > 20\)                                   | `30 + 30 = 60`                 | `max(30, 60) = 60`         | Still ascending.               |
| 3             | 5           | ❌ \(5 \le 30\)                                  | `currentSum = 5`               | `max(60, 5) = 60`          | Reset due to break in order.   |
| 4             | 10          | ✅ \(10 > 5\)                                    | `5 + 10 = 15`                  | `max(60, 15) = 60`         | New ascending sequence.        |
| 5             | 50          | ✅ \(50 > 10\)                                   | `15 + 50 = 65`                 | `max(60, 65) = 65`         | Ascending sequence continues.  |

**Final Answer:**

---

**Complexity Analysis**

- **Time Complexity:** \( O(n) \) — Single pass through the array.
- **Space Complexity:** \( O(1) \) — Constant extra space.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-ascending-subarray-sum/solutions/6370664/)_

```java
import java.util.*;

public class Solution1800_MaximumAscendingSubarraySum_Approach3 {
    public int maxAscendingSum(int[] nums) {
        int curr = nums[0], ans = nums[0];
        for (int i = 1; i < nums.length; i++) {
            curr = nums[i] > nums[i - 1] ? curr + nums[i] : nums[i];
            ans = Math.max(ans, curr);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1800_MaximumAscendingSubarraySum_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1800_maximum_ascending_subarray_sum/java/Solution1800_MaximumAscendingSubarraySum_Approach1Test.java)
- [`Solution1800_MaximumAscendingSubarraySum_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1800_maximum_ascending_subarray_sum/java/Solution1800_MaximumAscendingSubarraySum_Approach2Test.java)
- [`Solution1800_MaximumAscendingSubarraySum_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1800_maximum_ascending_subarray_sum/java/Solution1800_MaximumAscendingSubarraySum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

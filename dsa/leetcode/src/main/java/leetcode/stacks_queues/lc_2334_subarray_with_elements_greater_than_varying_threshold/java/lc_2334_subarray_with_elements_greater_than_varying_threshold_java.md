<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2334 — Subarray With Elements Greater Than Varying Threshold

### *Stacks & Queues · Array, Stack, Union-Find, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2334** | 🔴 Hard | Array, Stack, Union-Find, Monotonic Stack | [`Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold.java`](./Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold.java) | [Open Problem](https://leetcode.com/problems/subarray-with-elements-greater-than-varying-threshold/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `threshold`.

Find any subarray of `nums` of length `k` such that **every** element in the subarray is **greater** than `threshold / k`.

Return _the**size** of **any** such subarray_. If there is no such subarray, return `-1`.

A **subarray** is a contiguous non-empty sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,3,4,3,1], threshold = 6
    **Output:** 3
    **Explanation:** The subarray [3,4,3] has a size of 3, and every element is greater than 6 / 3 = 2.
    Note that this is the only valid subarray.
    

**Example 2:**
    
    
    **Input:** nums = [6,5,6,5,8], threshold = 7
    **Output:** 1
    **Explanation:** The subarray [8] has a size of 1, and 8 > 7 / 1 = 7. So 1 is returned.
    Note that the subarray [6,5] has a size of 2, and every element is greater than 7 / 2 = 3.5. 
    Similarly, the subarrays [6,5,6], [6,5,6,5], [6,5,6,5,8] also satisfy the given conditions.
    Therefore, 2, 3, 4, or 5 may also be returned.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i], threshold <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Optimal Monotonic Stacks Solution O(N) Runtime and Memory — [`Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold.java`](./Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold.java)

#### 📝 Explanation

**Intuition**

Instead of checking every subarray, treat each element as the minimum element of some subarray(which can be our answer).

For each element nums[i], we find the largest range where it remains the minimum using a monotonic increasing stack.

Let len = length of largest range where nums[i] is minimum, We then check the condition

nums[i] > threshold / len

In the 2nd solution we check this condition for all the subarray where nums[i] is minimum, but here we only find the largest subarray length where nums[i] is minimum and check the condition.

Why only check for largest len?

For smaller subarrays, len decreases → threshold / len increases → the condition becomes harder to satisfy.

Therefore, if the condition fails for the largest range, it will fail for all smaller subarrays.

This ensures we only need one check per element.

**Approach**

Use a monotonic increasing stack to track indices.

When a smaller element appears, pop elements from the stack.

The popped element becomes the minimum of a range.

Compute the length of that range.

Check if it satisfies the condition.

**Complexity**

- Time complexity:
O(N)

- Space complexity:
O(N)

_Explanation source: [original post](https://leetcode.com/problems/subarray-with-elements-greater-than-varying-threshold/solutions/7712260/)_

```java
import java.util.*;

public class Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold {
    public int validSubarraySize(int[] nums, int threshold) {
        int n=nums.length;
        Deque<Integer> stack=new ArrayDeque<>();
        for(int i=0;i<=n;i++){
            while(!stack.isEmpty() && (i==n || nums[i]<nums[stack.peek()])){
                int num = nums[stack.pop()];
                int len = stack.isEmpty() ? i : i-stack.peek()-1;
                if(num > threshold/len) return len;
            }
            stack.push(i);
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2334_SubarrayWithElementsGreaterThanVaryingThresholdTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2334_subarray_with_elements_greater_than_varying_threshold/java/Solution2334_SubarrayWithElementsGreaterThanVaryingThresholdTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

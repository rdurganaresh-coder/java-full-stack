<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1283 — Find the Smallest Divisor Given a Threshold

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1283** | 🟡 Medium | Array, Binary Search | [`Solution1283_FindTheSmallestDivisorGivenAThreshold.java`](./Solution1283_FindTheSmallestDivisorGivenAThreshold.java) | [Open Problem](https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums` and an integer `threshold`, we will choose a positive integer `divisor`, divide all the array by it, and sum the division's result. Find the **smallest** `divisor` such that the result mentioned above is less than or equal to `threshold`.

Each result of the division is rounded to the nearest integer greater than or equal to that element. (For example: `7/3 = 3` and `10/2 = 5`).

The test cases are generated so that there will be an answer.

**Example 1:**
    
    
    **Input:** nums = [1,2,5,9], threshold = 6
    **Output:** 5
    **Explanation:** We can get a sum to 17 (1+2+5+9) if the divisor is 1. 
    If the divisor is 4 we can get a sum of 7 (1+1+2+3) and if the divisor is 5 the sum will be 5 (1+1+1+2). 
    

**Example 2:**
    
    
    **Input:** nums = [44,22,33,11,1], threshold = 5
    **Output:** 44
    

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `1 <= nums[i] <= 10^6`
  * `nums.length <= threshold <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Understanding The Optimal Way 🚀✅| JAVA 🍵| PYTHON🐍 | C++ ©️| JAVASCRIPT — [`Solution1283_FindTheSmallestDivisorGivenAThreshold.java`](./Solution1283_FindTheSmallestDivisorGivenAThreshold.java)

#### 📝 Explanation

**Intuition**

> To find the smallest divisor such that the sum of the ceiling divisions of all elements in the array by this divisor is less than or equal to a given threshold, we can use binary search. This approach efficiently narrows down the possible divisors by leveraging the fact that the sum decreases as the divisor increases.

---

**Approach**

> 1. Binary Search Setup: The smallest possible divisor is 1, and the largest possible divisor is the maximum element in the array (since dividing by a larger value than the maximum element will result in a sum equal to the number of elements, which is within the threshold).
> 2. Ceiling Division: For each candidate divisor during the binary search, compute the sum of the ceiling divisions using the formula `(num + divisor - 1) / divisor.`
> 3.  Adjust Search Range: If the sum is within the threshold, check smaller divisors. Otherwise, check larger divisors.
> 4. Termination: The loop ends when the smallest valid divisor is found.

---

**Complexity**

> - `Time complexity: O(nlog max_num)`
> where $$n$$ is the number of elements in the array and $$maxnum$$ is the maximum element. Each binary search step (logarithmic in the range of numbers) involves a linear scan of the array.
> -  ` Space complexity: O(1)`
>  as we use constant extra space.

---

---

**Walkthrough Examples**

> ### Example 1:
> - ***Input***: `nums = [1,2,5,9]`, `threshold = 6`
> - Binary search between 1 and 9. The smallest valid divisor is 5, resulting in a sum of $$1+1+1+2 = 5 ≤ 6.$$
> ### Example 2:
> - ***Input***: `nums = [44,22,33,11,1]`, `threshold = 5`
> - The maximum element is 44. When using 44 as the divisor, each element contributes 1 to the sum, totaling 5, which meets the threshold.

---
**Real-World Examples**

> - Shipping Containers: Determine the smallest container capacity to ship all boxes without exceeding a container count limit.
> - Class Grouping: Find the maximum group size to divide students into groups such that the total number of groups does not exceed a limit.
> - Resource Allocation: Allocate tasks to servers with a capacity limit to ensure the total number of servers used is within a budget.

---

**UpVote Please**

------------

_Explanation source: [original post](https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/solutions/6685996/)_

```java
import java.util.*;

public class Solution1283_FindTheSmallestDivisorGivenAThreshold {
    public int smallestDivisor(int[] nums, int threshold) {
        int maxNum = 0;
        for (int num : nums) {
            if (num > maxNum) {
                maxNum = num;
            }
        }
        
        int low = 1;
        int high = maxNum;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int sum = 0;
            for (int num : nums) {
                sum += (num + mid - 1) / mid;
                if (sum > threshold) {
                    break;
                }
            }
            
            if (sum <= threshold) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        
        return low;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1283_FindTheSmallestDivisorGivenAThresholdTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1283_find_the_smallest_divisor_given_a_threshold/java/Solution1283_FindTheSmallestDivisorGivenAThresholdTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

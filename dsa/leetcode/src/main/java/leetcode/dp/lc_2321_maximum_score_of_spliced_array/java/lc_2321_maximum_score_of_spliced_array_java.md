<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2321 — Maximum Score Of Spliced Array

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2321** | 🔴 Hard | Array, Dynamic Programming | [`Solution2321_MaximumScoreOfSplicedArray.java`](./Solution2321_MaximumScoreOfSplicedArray.java) | [Open Problem](https://leetcode.com/problems/maximum-score-of-spliced-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `nums1` and `nums2`, both of length `n`.

You can choose two integers `left` and `right` where `0 <= left <= right < n` and **swap** the subarray `nums1[left...right]` with the subarray `nums2[left...right]`.

  * For example, if `nums1 = [1,2,3,4,5]` and `nums2 = [11,12,13,14,15]` and you choose `left = 1` and `right = 2`, `nums1` becomes `[1,**_12,13_** ,4,5]` and `nums2` becomes `[11,**_2,3_** ,14,15]`.



You may choose to apply the mentioned operation **once** or not do anything.

The **score** of the arrays is the **maximum** of `sum(nums1)` and `sum(nums2)`, where `sum(arr)` is the sum of all the elements in the array `arr`.

Return _the**maximum possible score**_.

A **subarray** is a contiguous sequence of elements within an array. `arr[left...right]` denotes the subarray that contains the elements of `nums` between indices `left` and `right` (**inclusive**).

**Example 1:**
    
    
    **Input:** nums1 = [60,60,60], nums2 = [10,90,10]
    **Output:** 210
    **Explanation:** Choosing left = 1 and right = 1, we have nums1 = [60,_**90**_ ,60] and nums2 = [10,_**60**_ ,10].
    The score is max(sum(nums1), sum(nums2)) = max(210, 80) = 210.

**Example 2:**
    
    
    **Input:** nums1 = [20,40,20,70,30], nums2 = [50,20,50,40,20]
    **Output:** 220
    **Explanation:** Choosing left = 3, right = 4, we have nums1 = [20,40,20,_**40,20**_] and nums2 = [50,20,50,_**70,30**_].
    The score is max(sum(nums1), sum(nums2)) = max(140, 220) = 220.
    

**Example 3:**
    
    
    **Input:** nums1 = [7,11,13], nums2 = [1,1,1]
    **Output:** 31
    **Explanation:** We choose not to swap any subarray.
    The score is max(sum(nums1), sum(nums2)) = max(31, 3) = 31.
    

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `1 <= n <= 10^5`
  * `1 <= nums1[i], nums2[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Maximum Score Of Spliced Array | Time: O(n) | Space: O(1) — [`Solution2321_MaximumScoreOfSplicedArray.java`](./Solution2321_MaximumScoreOfSplicedArray.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
What happens when the subarray is replaced? The score is changed.

If nums1[i..j] is expected to be replaced with nums2[i..j], then

If nums2[i..j] is expected to be replaced with nums1[i..j], then

Since the score needs to be maximum, This means that we need to find the maximum value of

and

**Approach**

<!-- Describe your approach to solving the problem. -->
We need to find maximum subarray sum of

and

which is similar to the [Maximum Subarray Problem](https://leetcode.com/problems/maximum-subarray/)

Apart from this, we also need to find the Sum of all elements of nums1 and nums2.

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-score-of-spliced-array/solutions/6858770/)_

```java
import java.util.*;

public class Solution2321_MaximumScoreOfSplicedArray {
    public int maximumsSplicedArray(int[] nums1, int[] nums2) {
        int n = nums1.length;
        long res=0;
        long totalSum1=0,totalSum2=0;
        for (int i=0; i<n; i++) {
            totalSum1 += nums1[i];
            totalSum2 += nums2[i];
        }

        // Solving max sub array problem
        res = getMaxPrefixSum(n, nums1, nums2, totalSum2);
        res = Long.max(res, getMaxPrefixSum(n, nums2, nums1, totalSum1));
        return (int) res;
    }

    long getMaxPrefixSum(int n, int[] nums1, int[] nums2, long totalSum) {
        int newEle;
        long prefixSum=0;
        long maxSum = 0;
        for (int i=0; i<n; i++) {
            newEle = nums1[i]-nums2[i];
            if (prefixSum+newEle<0) {
                prefixSum = 0;
            } else {
                prefixSum += newEle;
                maxSum = Long.max(maxSum, prefixSum);
            }
        }
        return totalSum + maxSum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2321_MaximumScoreOfSplicedArrayTest.java`](../../../../../../test/java/leetcode/dp/lc_2321_maximum_score_of_spliced_array/java/Solution2321_MaximumScoreOfSplicedArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

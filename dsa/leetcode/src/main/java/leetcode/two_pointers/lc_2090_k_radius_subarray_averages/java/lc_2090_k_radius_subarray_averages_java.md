<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2090 — K Radius Subarray Averages

### *Sliding Window & Two Pointers · Array, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2090** | 🟡 Medium | Array, Sliding Window | [`Solution2090_KRadiusSubarrayAverages.java`](./Solution2090_KRadiusSubarrayAverages.java) | [Open Problem](https://leetcode.com/problems/k-radius-subarray-averages/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of `n` integers, and an integer `k`.

The **k-radius average** for a subarray of `nums` **centered** at some index `i` with the **radius** `k` is the average of **all** elements in `nums` between the indices `i - k` and `i + k` (**inclusive**). If there are less than `k` elements before **or** after the index `i`, then the **k-radius average** is `-1`.

Build and return _an array_`avgs` _of length_`n` _where_`avgs[i]`_is the**k-radius average** for the subarray centered at index _`i`.

The **average** of `x` elements is the sum of the `x` elements divided by `x`, using **integer division**. The integer division truncates toward zero, which means losing its fractional part.

  * For example, the average of four elements `2`, `3`, `1`, and `5` is `(2 + 3 + 1 + 5) / 4 = 11 / 4 = 2.75`, which truncates to `2`.



**Example 1:**

![](./images/lc_2090_k_radius_subarray_averages_img1.png)
    
    
    **Input:** nums = [7,4,3,9,1,8,5,2,6], k = 3
    **Output:** [-1,-1,-1,5,4,4,-1,-1,-1]
    **Explanation:**
    - avg[0], avg[1], and avg[2] are -1 because there are less than k elements **before** each index.
    - The sum of the subarray centered at index 3 with radius 3 is: 7 + 4 + 3 + 9 + 1 + 8 + 5 = 37.
      Using **integer division** , avg[3] = 37 / 7 = 5.
    - For the subarray centered at index 4, avg[4] = (4 + 3 + 9 + 1 + 8 + 5 + 2) / 7 = 4.
    - For the subarray centered at index 5, avg[5] = (3 + 9 + 1 + 8 + 5 + 2 + 6) / 7 = 4.
    - avg[6], avg[7], and avg[8] are -1 because there are less than k elements **after** each index.
    

**Example 2:**
    
    
    **Input:** nums = [100000], k = 0
    **Output:** [100000]
    **Explanation:**
    - The sum of the subarray centered at index 0 with radius 0 is: 100000.
      avg[0] = 100000 / 1 = 100000.
    

**Example 3:**
    
    
    **Input:** nums = [8], k = 100000
    **Output:** [-1]
    **Explanation:** 
    - avg[0] is -1 because there are less than k elements before and after index 0.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `0 <= nums[i], k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2090_KRadiusSubarrayAverages.java`](./Solution2090_KRadiusSubarrayAverages.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The problem aims to calculate the averages of subarrays within a given array, where each subarray has a fixed radius of `k` (i.e., a subarray of length `2k + 1`). The goal is to efficiently compute these averages for each subarray.

**Approach 1: Prefix Sum**

1. First, it checks if the size of the input list `nums` is too small to form a valid subarray. If it is, the code returns a list of -1s as there are not enough numbers to calculate the averages.
2. If the input list is large enough, the code proceeds to calculate the averages. It creates a new list called `ans` with the same size as `nums` and fills it with -1s. This list will store the calculated averages.
3. The code then creates another list called `prefixSum` to help efficiently calculate the sum of subarrays. This list will store the cumulative sums of the numbers in `nums`.
4. It goes through each number in `nums` and calculates the cumulative sum up to that point. It does this by adding the current number to the sum of all previous numbers. The cumulative sums are stored in the `prefixSum` list.
5. Next, the code enters a loop that goes through the indices of `nums`, starting from `k` and ending at `n - k - 1`, where `n` is the size of `nums`. These indices represent the starting positions of the subarrays for which we want to calculate the averages.
6. For each index `i`, the code calculates the sum of the subarray by subtracting the prefix sum at index `i - k` from the prefix sum at index `i + k + 1`. This gives us the sum of all the numbers within the subarray.
7. After obtaining the sum of the subarray, the code divides it by the size of the subarray (`2k + 1`) to calculate the average. This average represents the average value of the numbers within the subarray.
8. The code stores the calculated average in the `ans` list at the corresponding index `i`. This way, each element in the `ans` list represents the average value of the subarray starting at that index.
9. Once the loop completes, the code has calculated the averages for all valid subarrays. It returns the `ans` list, which contains the computed averages.
**Approach 2: Sliding Window**

1. It starts by initializing variables, such as the size of the input list `nums` (`n`), the window size (`2k + 1`), a variable `windowSum` to track the sum of the current window, and a list called `result` to store the calculated averages.
2. It checks if the size of the input list `nums` is too small to form a valid subarray. If it is, the code returns the initialized `result` list filled with -1s.
3. The code enters a loop that iterates over each index `i` in the list `nums`.
4. Inside the loop, it updates the `windowSum` by adding the current number `nums[i]` to it. This step represents adding the new number to the current window.
5. The code checks if the current index `i` minus the window size (`i - windowSize`) is greater than or equal to zero. If this condition is met, it means the current window has moved beyond the first window (starting at index 0). In this case, the code subtracts the number at `nums[i - windowSize]` from the `windowSum` to remove it from the window. This step represents removing the number that is no longer part of the window.
6. The code checks if the current index `i` is greater than or equal to `windowSize - 1`. If this condition is met, it means the current window has reached the desired size. In this case, the code calculates the average of the window by dividing the `windowSum` by the window size (`windowSum / windowSize`). It then stores the calculated average in the `result` list at the corresponding index `i - k`, where `k` represents half the window size. This step represents storing the average value in the `result` list.
7. Once the loop completes, the code has calculated the averages for all valid subarrays. It returns the `result` list, which contains the computed averages.

_Explanation source: [original post](https://leetcode.com/problems/k-radius-subarray-averages/solutions/3659283/)_

```java
import java.util.*;

public class Solution2090_KRadiusSubarrayAverages {
    public int[] getAverages(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2090_KRadiusSubarrayAveragesTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2090_k_radius_subarray_averages/java/Solution2090_KRadiusSubarrayAveragesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

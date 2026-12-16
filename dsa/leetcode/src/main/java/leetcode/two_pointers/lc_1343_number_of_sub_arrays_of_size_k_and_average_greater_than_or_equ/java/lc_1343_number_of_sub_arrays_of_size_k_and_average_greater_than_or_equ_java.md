<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1343 — Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold

### *Sliding Window & Two Pointers · Array, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1343** | 🟡 Medium | Array, Sliding Window | [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1.java`](./Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1.java) · [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach2.java`](./Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach2.java) · [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach3.java`](./Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr` and two integers `k` and `threshold`, return _the number of sub-arrays of size_`k` _and average greater than or equal to_`threshold`.

**Example 1:**
    
    
    **Input:** arr = [2,2,2,2,5,5,5,8], k = 3, threshold = 4
    **Output:** 3
    **Explanation:** Sub-arrays [2,5,5],[5,5,5] and [5,5,8] have averages 4, 5 and 6 respectively. All other sub-arrays of size 3 have averages less than 4 (the threshold).
    

**Example 2:**
    
    
    **Input:** arr = [11,13,17,23,29,31,7,5,2,3], k = 3, threshold = 5
    **Output:** 6
    **Explanation:** The first 6 sub-arrays of size 3 have averages greater than 5. Note that averages are not integers.
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i] <= 10^4`
  * `1 <= k <= arr.length`
  * `0 <= threshold <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Sliding Window Solution in Java — [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1.java`](./Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1.java)

#### 📝 Explanation

**Intuition**

We need to count subarrays of size k whose average ≥ threshold.

Instead of computing average every time:

Multiply both sides by k:

👉 So we just check:

- If subarray sum ≥ threshold * k
**Approach**

1. Compute required minimum sum:

2. Use a sliding window of size k:
   - Calculate sum of first k elements.
   - If sum ≥ num, increment result.
3. Slide the window:
   - Remove outgoing element
   - Add incoming element
   - Check condition again
4. Return total count.
**Complexity**

- Time complexity:
$$O(n)$$
   - Single pass through the array
- Space complexity:
$$O(1)$$
   - Only variables used, no extra space

_Explanation source: [original post](https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/solutions/7780026/)_

```java
import java.util.*;

public class Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1 {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int res = 0;
        int num = threshold*k;
        int sum = 0;
        for(int i=0;i<k;i++)
            sum += arr[i];
        if(sum >= num)
            res++;
        for(int i=k;i<arr.length;i++)
        {
            sum -= arr[i-k];
            sum += arr[i];
            if(sum >= num)
                res++;
        }
        return res;
    }
}
```

### 💡 Approach 2: Sliding Window – Fixed Size Subarray Sum — [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach2.java`](./Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach2.java)

#### 📝 Explanation

**Intuition**

We need to count `subarrays` of fixed size k whose average is greater than or equal to the given threshold.
Calculating the average for every subarray from scratch would be inefficient. Since all subarrays have the same size k, we can instead maintain the sum of a sliding window of size k and update it efficiently while traversing the array.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Compute the `sum of the first k elements` to form the initial window.
2. Calculate the average of this window and check whether it is greater than or equal to the threshold.
3. Slide the window one step at a time:
    - `Remove the leftmost element` of the previous window.
    - Add the new rightmost element.
4. After each slide, compute the average of the current window and compare it with the threshold.
5. Count all windows that satisfy the condition.

This sliding window approach avoids recalculating sums repeatedly and processes the array in a single pass

**Complexity**

- **Time complexity:   𝑂(𝑛)**

Each element is added to and removed from the window exactly once.

- **Space complexity:    𝑂(1)**

Only a few variables are used regardless of input size.

_Explanation source: [original post](https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/solutions/7459982/)_

```java
import java.util.*;

public class Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach2 {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum = 0;
        int count = 0;
        int target = k * threshold;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        if (sum >= target) count++;

        for (int i = k; i < arr.length; i++) {
            sum += arr[i];
            sum -= arr[i - k];

            if (sum >= target) count++;
        }

        return count;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach3.java`](./Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach3.java)

```java
import java.util.*;

public class Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach3 {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int res = 0, currSum = 0;

        for (int i = 0; i < k - 1; i++) {
            currSum += arr[i];
        }

        for (int l = 0; l < arr.length - k + 1; l++) {
            currSum += arr[l + k - 1];
            if ((currSum / k) >= threshold) {
                res++;
            }
            currSum -= arr[l];
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1343_number_of_sub_arrays_of_size_k_and_average_greater_than_or_equ/java/Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1Test.java)
- [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1343_number_of_sub_arrays_of_size_k_and_average_greater_than_or_equ/java/Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach2Test.java)
- [`Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1343_number_of_sub_arrays_of_size_k_and_average_greater_than_or_equ/java/Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

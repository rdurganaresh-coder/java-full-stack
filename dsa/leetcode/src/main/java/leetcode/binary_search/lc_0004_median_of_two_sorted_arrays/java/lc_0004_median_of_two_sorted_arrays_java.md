<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #4 — Median of Two Sorted Arrays

### *Binary Search · Array, Binary Search, Divide and Conquer*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#4** | 🔴 Hard | Array, Binary Search, Divide and Conquer | [`Solution0004_MedianOfTwoSortedArrays_Approach1.java`](./Solution0004_MedianOfTwoSortedArrays_Approach1.java) · [`Solution0004_MedianOfTwoSortedArrays_Approach2.java`](./Solution0004_MedianOfTwoSortedArrays_Approach2.java) · [`Solution0004_MedianOfTwoSortedArrays_Approach3.java`](./Solution0004_MedianOfTwoSortedArrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/median-of-two-sorted-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two sorted arrays `nums1` and `nums2` of size `m` and `n` respectively, return **the median** of the two sorted arrays.

The overall run time complexity should be `O(log (m+n))`.

**Example 1:**
    
    
    **Input:** nums1 = [1,3], nums2 = [2]
    **Output:** 2.00000
    **Explanation:** merged array = [1,2,3] and median is 2.
    

**Example 2:**
    
    
    **Input:** nums1 = [1,2], nums2 = [3,4]
    **Output:** 2.50000
    **Explanation:** merged array = [1,2,3,4] and median is (2 + 3) / 2 = 2.5.
    

**Constraints:**

  * `nums1.length == m`
  * `nums2.length == n`
  * `0 <= m <= 1000`
  * `0 <= n <= 1000`
  * `1 <= m + n <= 2000`
  * `-10^6 <= nums1[i], nums2[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0004_MedianOfTwoSortedArrays_Approach1.java`](./Solution0004_MedianOfTwoSortedArrays_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Understanding**

In simpler terms, you need to **find the middle value of the combined**, sorted array formed by merging nums1 and nums2. If the combined **array has an even number** of elements, you should return the average of the two middle values. **If it has an odd number of elements, you should return the middle value itself.**
<!-- Describe your first thoughts on how to solve this problem. -->
**Hint**

**I would recommend you, don\'t jump directly on solution.**
**Approach 1: Merge and Sort**

- **Create a new array** with a size equal to the total number of elements in both input arrays.
- **Insert elements** from both input arrays into the new array.
- **Sort the new array.**
- **Find and return the median of the sorted array.**

**Time Complexity**
- In the worst case TC is **O((n + m) * log(n + m))**.

**Space Complexity**
 - **O(n + m)**, where \u2018n\u2019 and \u2018m\u2019 are the sizes of the arrays.
**Approach 2: Two-Pointer Method**

- **Initialize two pointers**, i and j, both initially set to 0.
- **Move the pointer** that corresponds to the **smaller value forward at each step.**
- Continue moving the pointers **until you have processed half of the total number of elements.**
- Calculate and **return the median** based on the values pointed to by i and j.

**Time Complexity**
- **O(n + m)**, where \u2018n\u2019 & \u2018m\u2019 are the sizes of the two arrays.

**Space Complexity**
 - **O(1)**.

**Approach 3: Binary Search**

- **Use binary search to partition the smaller of the two input arrays into two parts.**
- Find the partition of the **larger array such that the sum of elements on the left side of the partition in both arrays is half of the total elements.**
- Check if this partition **is valid by verifying** if the largest number on the left side is smaller than the smallest number on the right side.
- **If the partition is valid,** calculate and return the median.

**Time Complexity**
- **O(logm/logn)**

**Space Complexity**
 - **O(1)**

---

**SMALL REQUEST : If you found this post even remotely helpful, be kind enough to smash a upvote. I will be grateful.I will be motivated\uD83D\uDE0A\uD83D\uDE0A**

---

<!-- Describe your approach to solving the problem. -->
**Code Brute Force- Merge and Sort**

**Code for Two-Pointer Method**

**Code for Binary Search**

**SMALL REQUEST : If you found this post even remotely helpful, be kind enough to smash a upvote. I will be grateful.I will be motivated\uD83D\uDE0A\uD83D\uDE0A**

_Explanation source: [original post](https://leetcode.com/problems/median-of-two-sorted-arrays/solutions/4070500/)_

```java
import java.util.*;

public class Solution0004_MedianOfTwoSortedArrays_Approach1 {
    private int p1 = 0, p2 = 0;

    // Get the smaller value between nums1[p1] and nums2[p2] and move the pointer forwards.

    private int getMin(int[] nums1, int[] nums2) {
        if (p1 < nums1.length && p2 < nums2.length) {
            return nums1[p1] < nums2[p2] ? nums1[p1++] : nums2[p2++];
        } else if (p1 < nums1.length) {
            return nums1[p1++];
        } else if (p2 < nums2.length) {
            return nums2[p2++];
        }
        return -1;
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        if ((m + n) % 2 == 0) {
            for (int i = 0; i < (m + n) / 2 - 1; ++i) {
                int tmp = getMin(nums1, nums2);
            }
            return (double) (getMin(nums1, nums2) + getMin(nums1, nums2)) / 2;
        } else {
            for (int i = 0; i < (m + n) / 2; ++i) {
                int tmp = getMin(nums1, nums2);
            }
            return getMin(nums1, nums2);
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0004_MedianOfTwoSortedArrays_Approach2.java`](./Solution0004_MedianOfTwoSortedArrays_Approach2.java)

```java
import java.util.*;

public class Solution0004_MedianOfTwoSortedArrays_Approach2 {
    public double findMedianSortedArrays(int[] A, int[] B) {
        int na = A.length, nb = B.length;
        int n = na + nb;
        if ((na + nb) % 2 == 1) {
            return solve(A, B, n / 2, 0, na - 1, 0, nb - 1);
        } else {
            return (
                (double) (solve(A, B, n / 2, 0, na - 1, 0, nb - 1) +
                    solve(A, B, n / 2 - 1, 0, na - 1, 0, nb - 1)) /
                2
            );
        }
    }

    public int solve(
        int[] A,
        int[] B,
        int k,
        int aStart,
        int aEnd,
        int bStart,
        int bEnd
    ) {
        // If the segment of on array is empty, it means we have passed all
        // its element, just return the corresponding element in the other array.
        if (aEnd < aStart) {
            return B[k - aStart];
        }
        if (bEnd < bStart) {
            return A[k - bStart];
        }

        // Get the middle indexes and middle values of A and B.
        int aIndex = (aStart + aEnd) / 2, bIndex = (bStart + bEnd) / 2;
        int aValue = A[aIndex], bValue = B[bIndex];

        // If k is in the right half of A + B, remove the smaller left half.
        if (aIndex + bIndex < k) {
            if (aValue > bValue) {
                return solve(A, B, k, aStart, aEnd, bIndex + 1, bEnd);
            } else {
                return solve(A, B, k, aIndex + 1, aEnd, bStart, bEnd);
            }
        }
        // Otherwise, remove the larger right half.
        else {
            if (aValue > bValue) {
                return solve(A, B, k, aStart, aIndex - 1, bStart, bEnd);
            } else {
                return solve(A, B, k, aStart, aEnd, bStart, bIndex - 1);
            }
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0004_MedianOfTwoSortedArrays_Approach3.java`](./Solution0004_MedianOfTwoSortedArrays_Approach3.java)

```java
import java.util.*;

public class Solution0004_MedianOfTwoSortedArrays_Approach3 {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length, n = nums2.length;
        int left = 0, right = m;

        while (left <= right) {
            int partitionA = (left + right) / 2;
            int partitionB = (m + n + 1) / 2 - partitionA;

            int maxLeftA = (partitionA == 0)
                ? Integer.MIN_VALUE
                : nums1[partitionA - 1];
            int minRightA = (partitionA == m)
                ? Integer.MAX_VALUE
                : nums1[partitionA];
            int maxLeftB = (partitionB == 0)
                ? Integer.MIN_VALUE
                : nums2[partitionB - 1];
            int minRightB = (partitionB == n)
                ? Integer.MAX_VALUE
                : nums2[partitionB];

            if (maxLeftA <= minRightB && maxLeftB <= minRightA) {
                if ((m + n) % 2 == 0) {
                    return (
                        (Math.max(maxLeftA, maxLeftB) +
                            Math.min(minRightA, minRightB)) /
                        2.0
                    );
                } else {
                    return Math.max(maxLeftA, maxLeftB);
                }
            } else if (maxLeftA > minRightB) {
                right = partitionA - 1;
            } else {
                left = partitionA + 1;
            }
        }
        return 0.0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0004_MedianOfTwoSortedArrays_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0004_median_of_two_sorted_arrays/java/Solution0004_MedianOfTwoSortedArrays_Approach1Test.java)
- [`Solution0004_MedianOfTwoSortedArrays_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0004_median_of_two_sorted_arrays/java/Solution0004_MedianOfTwoSortedArrays_Approach2Test.java)
- [`Solution0004_MedianOfTwoSortedArrays_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0004_median_of_two_sorted_arrays/java/Solution0004_MedianOfTwoSortedArrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

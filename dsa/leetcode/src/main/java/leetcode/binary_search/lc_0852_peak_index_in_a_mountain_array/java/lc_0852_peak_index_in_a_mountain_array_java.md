<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #852 — Peak Index in a Mountain Array

### *Binary Search · Array, Binary Search, Ternary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#852** | 🟡 Medium | Array, Binary Search, Ternary Search | [`Solution0852_PeakIndexInAMountainArray_Approach1.java`](./Solution0852_PeakIndexInAMountainArray_Approach1.java) · [`Solution0852_PeakIndexInAMountainArray_Approach2.java`](./Solution0852_PeakIndexInAMountainArray_Approach2.java) · [`Solution0852_PeakIndexInAMountainArray_Approach3.java`](./Solution0852_PeakIndexInAMountainArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/peak-index-in-a-mountain-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer **mountain** array `arr` of length `n` where the values increase to a **peak element** and then decrease.

Return the index of the peak element.

Your task is to solve it in `O(log(n))` time complexity.

**Example 1:**

**Input:** arr = [0,1,0]

**Output:** 1

**Example 2:**

**Input:** arr = [0,2,1,0]

**Output:** 1

**Example 3:**

**Input:** arr = [0,10,5,2]

**Output:** 1

**Constraints:**

  * `3 <= arr.length <= 10^5`
  * `0 <= arr[i] <= 10^6`
  * `arr` is **guaranteed** to be a mountain array.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0852_PeakIndexInAMountainArray_Approach1.java`](./Solution0852_PeakIndexInAMountainArray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition Approach**

- **Described** **in** **code** segments each line by line with comments
-
line is used to disable synchronization between C and C++ standard streams (cin and cout).
This can lead to faster I/O performance.

-
line unties the cin from cout. This also helps in faster input reading.

**Complexity**

- Time complexity:

- Space complexity:

_Explanation source: [original post](https://leetcode.com/problems/peak-index-in-a-mountain-array/solutions/3815266/)_

```java
import java.util.*;

public class Solution0852_PeakIndexInAMountainArray_Approach1 {
    public int peakIndexInMountainArray(int[] arr) {
        int i = 0;
        while (arr[i] < arr[i + 1]) {
            i++;
        }
        return i;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0852_PeakIndexInAMountainArray_Approach2.java`](./Solution0852_PeakIndexInAMountainArray_Approach2.java)

```java
import java.util.*;

public class Solution0852_PeakIndexInAMountainArray_Approach2 {
    public int peakIndexInMountainArray(int[] arr) {
        int l = 0, r = arr.length - 1, mid;
        while (l < r) {
            mid = (l + r) / 2;
            if (arr[mid] < arr[mid + 1])
                l = mid + 1;
            else
                r = mid;
        }
        return l;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0852_PeakIndexInAMountainArray_Approach3.java`](./Solution0852_PeakIndexInAMountainArray_Approach3.java)

```java
import java.util.*;

public class Solution0852_PeakIndexInAMountainArray_Approach3 {

    public int peakIndexInMountainArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        int res = -1;

        while (left <= right) {
            int mid = left + (right - left + 1) / 2;

            if (arr[mid - 1] <= arr[mid]) {
                left = mid + 1;
                res = mid;
            } else {
                right = mid - 1;
            }
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0852_PeakIndexInAMountainArray_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0852_peak_index_in_a_mountain_array/java/Solution0852_PeakIndexInAMountainArray_Approach1Test.java)
- [`Solution0852_PeakIndexInAMountainArray_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0852_peak_index_in_a_mountain_array/java/Solution0852_PeakIndexInAMountainArray_Approach2Test.java)
- [`Solution0852_PeakIndexInAMountainArray_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0852_peak_index_in_a_mountain_array/java/Solution0852_PeakIndexInAMountainArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

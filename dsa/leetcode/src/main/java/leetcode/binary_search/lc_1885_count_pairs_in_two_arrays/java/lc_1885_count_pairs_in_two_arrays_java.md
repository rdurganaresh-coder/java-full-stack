<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1885 — Count Pairs in Two Arrays

### *Binary Search · Array, Two Pointers, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1885** | 🟡 Medium | Array, Two Pointers, Binary Search, Sorting | [`Solution1885_CountPairsInTwoArrays_Approach1.java`](./Solution1885_CountPairsInTwoArrays_Approach1.java) · [`Solution1885_CountPairsInTwoArrays_Approach2.java`](./Solution1885_CountPairsInTwoArrays_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-pairs-in-two-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/count-pairs-in-two-arrays/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1885_CountPairsInTwoArrays_Approach1.java`](./Solution1885_CountPairsInTwoArrays_Approach1.java)

```java
import java.util.*;

public class Solution1885_CountPairsInTwoArrays_Approach1 {
    public long countPairs(int[] nums1, int[] nums2) {
        int N = nums1.length;  // nums2 is the same length

        // Difference[i] stores nums1[i] - nums2[i]
        long[] difference = new long[N];
        for (int i = 0; i < N; i++) {
            difference[i] = nums1[i] - nums2[i];
        }
        Arrays.sort(difference);

        // Count the number of valid pairs
        long result = 0;
        for (int i = 0; i < N; i++) {
            // All indices j following i make a valid pair
            if (difference[i] > 0) {
                result += N - i - 1;
            } else {
                // Binary search to find the first index j
                // that makes a valid pair with i
                int left = i + 1;
                int right = N - 1;
                while (left <= right) {
                    int mid = left + (right - left) / 2;
                    // If difference[mid] is a valid pair, search in left half
                    if (difference[i] + difference[mid] > 0) {
                        right = mid - 1;
                    // If difference[mid] does not make a valid pair, search in right half
                    } else {
                        left = mid + 1;
                    }
                }
                // After the search left points to the first index j that makes
                // a valid pair with i so we count that and all following indices
                result += N - left;
            }
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1885_CountPairsInTwoArrays_Approach2.java`](./Solution1885_CountPairsInTwoArrays_Approach2.java)

```java
import java.util.*;

public class Solution1885_CountPairsInTwoArrays_Approach2 {
    public long countPairs(int[] nums1, int[] nums2) {
        int N = nums1.length; // nums2 is the same length

        // Difference[i] stores nums1[i] - nums2[i]
        long[] difference = new long[N];
        for (int i = 0; i < N; i++) {
            difference[i] = nums1[i] - nums2[i];
        }
        Arrays.sort(difference);

        // Count the number of valid pairs
        long result = 0;
        int left = 0;
        int right = N - 1;
        while (left < right) {
            // Left makes a valid pair with right
            // Right also makes a valid pair with the indices between the pointers
            if (difference[left] + difference[right] > 0) {
                result += right - left;
                right--;
            // Left and right are not a valid pair
            } else {
                left++;
            }
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1885_CountPairsInTwoArrays_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1885_count_pairs_in_two_arrays/java/Solution1885_CountPairsInTwoArrays_Approach1Test.java)
- [`Solution1885_CountPairsInTwoArrays_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1885_count_pairs_in_two_arrays/java/Solution1885_CountPairsInTwoArrays_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

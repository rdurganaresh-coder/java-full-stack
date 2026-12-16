<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1940 — Longest Common Subsequence Between Sorted Arrays

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1940** | 🟡 Medium | Array, Hash Table, Counting | [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach1.java`](./Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach1.java) · [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach2.java`](./Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach2.java) · [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach3.java`](./Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-common-subsequence-between-sorted-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/longest-common-subsequence-between-sorted-arrays/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach1.java`](./Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach1.java)

```java
import java.util.*;

public class Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach1 {

    public List<Integer> longestCommonSubsequence(int[][] arrays) {
        Map<Integer, Integer> frequencies = new HashMap<>();
        List<Integer> longestCommonSubseq = new ArrayList<>();

        // Count the frequency of each number across all arrays
        for (int[] array : arrays) {
            for (int num : array) {
                frequencies.put(num, frequencies.getOrDefault(num, 0) + 1);
                // If the number appears in all arrays, add it to the result
                if (frequencies.get(num) == arrays.length) {
                    longestCommonSubseq.add(num);
                }
            }
        }

        return longestCommonSubseq;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach2.java`](./Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach2.java)

```java
import java.util.*;

public class Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach2 {

    public List<Integer> longestCommonSubsequence(int[][] arrays) {
        List<Integer> longestCommonSubseq = new ArrayList<>();
        for (int num : arrays[0]) {
            longestCommonSubseq.add(num);
        }

        // Iterate through the rest of the arrays and
        // If the common subsequence is empty, return immediately
        // Else update the longest common subsequence
        for (int i = 1; i < arrays.length; i++) {
            if (longestCommonSubseq.isEmpty()) {
                return longestCommonSubseq;
            }
            longestCommonSubseq = longestSeq(longestCommonSubseq, arrays[i]);
        }

        return longestCommonSubseq;
    }

    private List<Integer> longestSeq(List<Integer> nums1, int[] nums2) {
        List<Integer> longestCommonSeq = new ArrayList<>();
        int first = 0;
        int second = 0;

        // Traverse through both arrays with two pointers
        // Increment the pointer with a smaller value at that index
        // When the values are equal, add to the longest common subsequence
        while (first < nums1.size() && second < nums2.length) {
            if (nums1.get(first) < nums2[second]) {
                first++;
            } else if (nums1.get(first) > nums2[second]) {
                second++;
            } else {
                longestCommonSeq.add(nums1.get(first));
                first++;
                second++;
            }
        }
        return longestCommonSeq;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach3.java`](./Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach3.java)

```java
import java.util.*;

public class Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach3 {

    public List<Integer> longestCommonSubsequence(int[][] arrays) {
        int[] shortestArray = arrays[0];
        for (int[] array : arrays) {
            if (array.length < shortestArray.length) {
                shortestArray = array;
            }
        }

        List<Integer> longestCommonSubseq = new ArrayList<>();
        for (int num : shortestArray) {
            longestCommonSubseq.add(num);
        }

        for (int[] array : arrays) {
            // There are no elements that are common to all of the arrays
            if (longestCommonSubseq.isEmpty()) {
                return longestCommonSubseq;
            }

            // Remove any elements from the longest common subsequence
            // that are not in current array
            List<Integer> uncommon = new ArrayList<>();
            for (Integer num : longestCommonSubseq) {
                if (!binarySearch(num, array)) uncommon.add(num);
            }
            for (Integer num : uncommon) {
                longestCommonSubseq.remove(num);
            }
        }

        return longestCommonSubseq;
    }

    private boolean binarySearch(int target, int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > target) {
                right = mid - 1;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                return true;
            }
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1940_longest_common_subsequence_between_sorted_arrays/java/Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach1Test.java)
- [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1940_longest_common_subsequence_between_sorted_arrays/java/Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach2Test.java)
- [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1940_longest_common_subsequence_between_sorted_arrays/java/Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

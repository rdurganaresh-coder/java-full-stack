<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1852 — Distinct Numbers in Each Subarray

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1852** | 🟡 Medium | Array, Hash Table, Sliding Window | [`Solution1852_DistinctNumbersInEachSubarray_Approach1.java`](./Solution1852_DistinctNumbersInEachSubarray_Approach1.java) · [`Solution1852_DistinctNumbersInEachSubarray_Approach2.java`](./Solution1852_DistinctNumbersInEachSubarray_Approach2.java) | [Open Problem](https://leetcode.com/problems/distinct-numbers-in-each-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/distinct-numbers-in-each-subarray/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1852_DistinctNumbersInEachSubarray_Approach1.java`](./Solution1852_DistinctNumbersInEachSubarray_Approach1.java)

```java
import java.util.*;

public class Solution1852_DistinctNumbersInEachSubarray_Approach1 {

    public int[] distinctNumbers(int[] nums, int k) {
        int len = nums.length;
        int[] answer = new int[len - k + 1];

        // Map to store number -> frequency count
        Map<Integer, Integer> freqMap = new HashMap<>();

        // Process first window
        for (int pos = 0; pos < k; pos++) {
            freqMap.put(nums[pos], freqMap.getOrDefault(nums[pos], 0) + 1);
        }
        answer[0] = freqMap.size();

        // Slide window and update counts
        for (int pos = k; pos < len; pos++) {
            // Remove leftmost element of previous window
            int leftNum = nums[pos - k];
            freqMap.put(leftNum, freqMap.get(leftNum) - 1);
            freqMap.remove(leftNum, 0);

            // Add rightmost element of current window
            int rightNum = nums[pos];
            freqMap.put(rightNum, freqMap.getOrDefault(rightNum, 0) + 1);

            // Store distinct count for current window
            answer[pos - k + 1] = freqMap.size();
        }

        return answer;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1852_DistinctNumbersInEachSubarray_Approach2.java`](./Solution1852_DistinctNumbersInEachSubarray_Approach2.java)

```java
import java.util.*;

public class Solution1852_DistinctNumbersInEachSubarray_Approach2 {

    public int[] distinctNumbers(int[] nums, int k) {
        // Find the maximum value in the input array
        int maxValue = 0;
        for (int num : nums) {
            if (num > maxValue) {
                maxValue = num;
            }
        }

        // Create a frequency array based on the maximum value in the input
        int[] freq = new int[maxValue + 1];
        int distinctCount = 0;
        int[] answer = new int[nums.length - k + 1];
        int ansPos = 0;

        for (int pos = 0; pos < nums.length; pos++) {
            // Add new number to window
            freq[nums[pos]]++;
            if (freq[nums[pos]] == 1) {
                distinctCount++;
            }

            // Remove number from previous window
            if (pos >= k) {
                freq[nums[pos - k]]--;
                if (freq[nums[pos - k]] == 0) {
                    distinctCount--;
                }
            }

            // Store result when window is complete
            if (pos + 1 >= k) {
                answer[ansPos++] = distinctCount;
            }
        }

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1852_DistinctNumbersInEachSubarray_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1852_distinct_numbers_in_each_subarray/java/Solution1852_DistinctNumbersInEachSubarray_Approach1Test.java)
- [`Solution1852_DistinctNumbersInEachSubarray_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1852_distinct_numbers_in_each_subarray/java/Solution1852_DistinctNumbersInEachSubarray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

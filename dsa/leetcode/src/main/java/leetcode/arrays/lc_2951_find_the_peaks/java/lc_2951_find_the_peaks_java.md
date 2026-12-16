<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2951 — Find the Peaks

### *Arrays, Hashing & Greedy · Array, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2951** | 🟢 Easy | Array, Enumeration | [`Solution2951_FindThePeaks.java`](./Solution2951_FindThePeaks.java) | [Open Problem](https://leetcode.com/problems/find-the-peaks/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `mountain`. Your task is to find all the **peaks** in the `mountain` array.

Return _an array that consists of_ indices _of**peaks** in the given array in **any order**._

**Notes:**

  * A **peak** is defined as an element that is **strictly greater** than its neighboring elements.
  * The first and last elements of the array are **not** a peak.



**Example 1:**
    
    
    **Input:** mountain = [2,4,4]
    **Output:** []
    **Explanation:** mountain[0] and mountain[2] can not be a peak because they are first and last elements of the array.
    mountain[1] also can not be a peak because it is not strictly greater than mountain[2].
    So the answer is [].
    

**Example 2:**
    
    
    **Input:** mountain = [1,4,3,8,5]
    **Output:** [1,3]
    **Explanation:** mountain[0] and mountain[4] can not be a peak because they are first and last elements of the array.
    mountain[2] also can not be a peak because it is not strictly greater than mountain[3] and mountain[1].
    But mountain [1] and mountain[3] are strictly greater than their neighboring elements.
    So the answer is [1,3].
    

**Constraints:**

  * `3 <= mountain.length <= 100`
  * `1 <= mountain[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Aaju Baju Dekh Raju | Simple O(n) Neighbor Check [15 Languages] — [`Solution2951_FindThePeaks.java`](./Solution2951_FindThePeaks.java)

#### 📝 Explanation

**Intuition**

A peak in an array is strictly greater than both its immediate left and right neighbors. Because the first and last elements lack two neighbors, they can never be peaks. Scanning only the interior elements from index `1` to `n - 2` and checking both neighbors directly finds all valid peak indices.

**Approach**

1. Initialize an empty dynamic array/list to store the indices of the peaks.
2. Iterate through the array starting from index `1` up to `length - 2`.
3. For each index `i`, check if `mountain[i] > mountain[i - 1]` and `mountain[i] > mountain[i + 1]`.
4. If both conditions hold, append `i` to the result list.
5. Return the result list after the loop finishes.

**Complexity**

- Time complexity:
$$O(n)$$
— We perform a single linear pass through the array of size $n$, doing constant-time comparisons at each step.

- Space complexity:
$$O(1)$$
— Excluding the output list required to return the answer, only a few scalar variables are used. (If counting the output list, worst-case space is $$O(n)$$).

_Explanation source: [original post](https://leetcode.com/problems/find-the-peaks/solutions/8627828/)_

```java
import java.util.*;

public class Solution2951_FindThePeaks {
    public List<Integer> findPeaks(int[] mountain) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i < mountain.length - 1; i++) {
            if (mountain[i] > mountain[i + 1] && mountain[i] > mountain[i - 1]) {
                list.add(i);
            }
        }
        return list;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2951_FindThePeaksTest.java`](../../../../../../test/java/leetcode/arrays/lc_2951_find_the_peaks/java/Solution2951_FindThePeaksTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1502 — Can Make Arithmetic Progression From Sequence

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1502** | 🟢 Easy | Array, Sorting | [`Solution1502_CanMakeArithmeticProgressionFromSequence.java`](./Solution1502_CanMakeArithmeticProgressionFromSequence.java) | [Open Problem](https://leetcode.com/problems/can-make-arithmetic-progression-from-sequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A sequence of numbers is called an **arithmetic progression** if the difference between any two consecutive elements is the same.

Given an array of numbers `arr`, return `true` _if the array can be rearranged to form an**arithmetic progression**. Otherwise, return_ `false`.

**Example 1:**
    
    
    **Input:** arr = [3,5,1]
    **Output:** true
    **Explanation:** We can reorder the elements as [1,3,5] or [5,3,1] with differences 2 and -2 respectively, between each consecutive elements.
    

**Example 2:**
    
    
    **Input:** arr = [1,2,4]
    **Output:** false
    **Explanation:** There is no way to reorder the elements to obtain an arithmetic progression.
    

**Constraints:**

  * `2 <= arr.length <= 1000`
  * `-10^6 <= arr[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Sorting Approach | C++ | C | Java | Python | O(n log n) | 0ms — [`Solution1502_CanMakeArithmeticProgressionFromSequence.java`](./Solution1502_CanMakeArithmeticProgressionFromSequence.java)

#### 📝 Explanation

Intuition:
---------
An arithmetic progression has a constant difference between consecutive elements.
If the array is unsorted, the differences may appear inconsistent even when a valid progression exists.
Therefore, the first step is to sort the array so the numbers are in order. After sorting, we simply verify that the difference between every adjacent pair of elements is the same.

Approach
--------

Sort the array.

Traverse the array from index 1 to n-2.

Compare consecutive differences:

arr[i] - arr[i-1] and arr[i+1] - arr[i]

If any difference is not equal, return false.

If all differences are equal, return true.

Complexity
----------

Time Complexity:
----------------

Sorting takes O(n log n)

Checking differences takes O(n)

Overall:
O(n log n)

Space Complexity:
-----------------
Sorting uses recursion internally, so auxiliary space is:
O(log n)

_Explanation source: [original post](https://leetcode.com/problems/can-make-arithmetic-progression-from-sequence/solutions/7642910/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution1502_CanMakeArithmeticProgressionFromSequence {
    public boolean canMakeArithmeticProgression(int[] arr) {
        Arrays.sort(arr);

        for(int i = 1;i<arr.length-1;i++){
            if(arr[i]-arr[i-1] != arr[i+1]-arr[i]) return false;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1502_CanMakeArithmeticProgressionFromSequenceTest.java`](../../../../../../test/java/leetcode/arrays/lc_1502_can_make_arithmetic_progression_from_sequence/java/Solution1502_CanMakeArithmeticProgressionFromSequenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1471 — The k Strongest Values in an Array

### *Sliding Window & Two Pointers · Array, Two Pointers, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1471** | 🟡 Medium | Array, Two Pointers, Sorting | [`Solution1471_TheKStrongestValuesInAnArray.java`](./Solution1471_TheKStrongestValuesInAnArray.java) | [Open Problem](https://leetcode.com/problems/the-k-strongest-values-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr` and an integer `k`.

A value `arr[i]` is said to be stronger than a value `arr[j]` if `|arr[i] - m| > |arr[j] - m|` where `m` is the **centre** of the array.  
If `|arr[i] - m| == |arr[j] - m|`, then `arr[i]` is said to be stronger than `arr[j]` if `arr[i] > arr[j]`.

Return _a list of the strongest`k`_ values in the array. Return the answer **in any arbitrary order**.

The **centre** is the middle value in an ordered integer list. More formally, if the length of the list is n, the centre is the element in position `((n - 1) / 2)` in the sorted list **(0-indexed)**.

  * For `arr = [6, -3, 7, 2, 11]`, `n = 5` and the centre is obtained by sorting the array `arr = [-3, 2, 6, 7, 11]` and the centre is `arr[m]` where `m = ((5 - 1) / 2) = 2`. The centre is `6`.
  * For `arr = [-7, 22, 17, 3]`, `n = 4` and the centre is obtained by sorting the array `arr = [-7, 3, 17, 22]` and the centre is `arr[m]` where `m = ((4 - 1) / 2) = 1`. The centre is `3`.



**Example 1:**
    
    
    **Input:** arr = [1,2,3,4,5], k = 2
    **Output:** [5,1]
    **Explanation:** Centre is 3, the elements of the array sorted by the strongest are [5,1,4,2,3]. The strongest 2 elements are [5, 1]. [1, 5] is also **accepted** answer.
    Please note that although |5 - 3| == |1 - 3| but 5 is stronger than 1 because 5 > 1.
    

**Example 2:**
    
    
    **Input:** arr = [1,1,3,5,5], k = 2
    **Output:** [5,5]
    **Explanation:** Centre is 3, the elements of the array sorted by the strongest are [5,5,1,1,3]. The strongest 2 elements are [5, 5].
    

**Example 3:**
    
    
    **Input:** arr = [6,7,11,7,6,8], k = 5
    **Output:** [11,8,6,6,7]
    **Explanation:** Centre is 7, the elements of the array sorted by the strongest are [11,8,6,6,7,7].
    Any permutation of [11,8,6,6,7] is **accepted**.
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `-10^5 <= arr[i] <= 10^5`
  * `1 <= k <= arr.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1471_TheKStrongestValuesInAnArray.java`](./Solution1471_TheKStrongestValuesInAnArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

To do this question,we need to sort the array,after sorting we can find the median by using the formula given in question.
A value arr[i] is said to be stronger than a value arr[j] if |arr[i] - m| > |arr[j] - m| where m is the median of the array.
Since we need to find stronger values,we can see from the above expression that a value is strong if its distance from median is greater.For eg:the distance of median from itself is zero.
For example:
arr=[1,1,3,4,5], k = 2
The median here is 3, and our strongest 2 elements are going to be [1,5]. After sorting we can see that the elements at extreme ends have max distance from median.So we can simply check which of the elements at extreme end(start vs end) has a greater distance from median.
And to account for |arr[i] - m| == |arr[j] - m|, as given in question that arr[i] is said to be stronger than arr[j] if arr[i] > arr[j],so we can just simply consider the last element as the array is sorted and it will definitely be greater than starting element.

As the sorting takes O(nlogn)) time and the while loop will run for O(k),the total time complexity is O(nlogn)

Hope this helps someone!

_Explanation source: [original post](https://leetcode.com/problems/the-k-strongest-values-in-an-array/solutions/1190867/)_

```java
import java.util.*;

public class Solution1471_TheKStrongestValuesInAnArray {
    public int[] getStrongest(int[] arr, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1471_TheKStrongestValuesInAnArrayTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1471_the_k_strongest_values_in_an_array/java/Solution1471_TheKStrongestValuesInAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #658 — Find K Closest Elements

### *Heaps & Priority Queues · Array, Two Pointers, Binary Search, Sliding Window, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#658** | 🟡 Medium | Array, Two Pointers, Binary Search, Sliding Window, Sorting, Heap (Priority Queue) | [`Solution0658_FindKClosestElements.java`](./Solution0658_FindKClosestElements.java) | [Open Problem](https://leetcode.com/problems/find-k-closest-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **sorted** integer array `arr`, two integers `k` and `x`, return the `k` closest integers to `x` in the array. The result should also be sorted in ascending order.

An integer `a` is closer to `x` than an integer `b` if:

  * `|a - x| < |b - x|`, or
  * `|a - x| == |b - x|` and `a < b`



**Example 1:**

**Input:** arr = [1,2,3,4,5], k = 4, x = 3

**Output:** [1,2,3,4]

**Example 2:**

**Input:** arr = [1,1,2,3,4,5], k = 4, x = -1

**Output:** [1,1,2,3]

**Constraints:**

  * `1 <= k <= arr.length`
  * `1 <= arr.length <= 10^4`
  * `arr` is sorted in **ascending** order.
  * `-10^4 <= arr[i], x <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0658_FindKClosestElements.java`](./Solution0658_FindKClosestElements.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

I do my best everyday to give a clear explanation, so to help everyone improve their skills.

Thank you for reading! \uD83D\uDE04 Comment if you have any questions or feedback.

---

**Java - Two Pointers (Clean Code)**

**Java - Two Pointers (With Explanation)**

---

**Java - Binary Search (Clean Code)**

**Java - Binary Search (With Explanation)**

---

**Java - Priority Queue (Clean Code)**

**Java - Priority Queue (With Explanation)**

_Explanation source: [original post](https://leetcode.com/problems/find-k-closest-elements/solutions/2636647/)_

```java
import java.util.*;

public class Solution0658_FindKClosestElements {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int l =0;
        int r = arr.length -k;
        List<Integer> result = new ArrayList<>();
        while( l < r){
            int m = (l+r) /2;
            if(x - arr[m] > arr[m+k] -x ){ //right is closer
                l = m+1;
            }else{ //left is closer
                r =m;
            }
        }
        for(int i =l; i < l+k; i++){ //build the solution list
            result.add(arr[i]);
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0658_FindKClosestElementsTest.java`](../../../../../../test/java/leetcode/heaps/lc_0658_find_k_closest_elements/java/Solution0658_FindKClosestElementsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

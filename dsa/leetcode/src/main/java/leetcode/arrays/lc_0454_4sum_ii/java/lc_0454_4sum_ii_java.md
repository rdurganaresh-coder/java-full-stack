<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #454 — 4Sum II

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#454** | 🟡 Medium | Array, Hash Table | [`Solution0454_Problem4sumIi.java`](./Solution0454_Problem4sumIi.java) | [Open Problem](https://leetcode.com/problems/4sum-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given four integer arrays `nums1`, `nums2`, `nums3`, and `nums4` all of length `n`, return the number of tuples `(i, j, k, l)` such that:

  * `0 <= i, j, k, l < n`
  * `nums1[i] + nums2[j] + nums3[k] + nums4[l] == 0`



**Example 1:**
    
    
    **Input:** nums1 = [1,2], nums2 = [-2,-1], nums3 = [-1,2], nums4 = [0,2]
    **Output:** 2
    **Explanation:**
    The two tuples are:
    1. (0, 0, 0, 1) -> nums1[0] + nums2[0] + nums3[0] + nums4[1] = 1 + (-2) + (-1) + 2 = 0
    2. (1, 1, 0, 0) -> nums1[1] + nums2[1] + nums3[0] + nums4[0] = 2 + (-1) + (-1) + 0 = 0
    

**Example 2:**
    
    
    **Input:** nums1 = [0], nums2 = [0], nums3 = [0], nums4 = [0]
    **Output:** 1
    

**Constraints:**

  * `n == nums1.length`
  * `n == nums2.length`
  * `n == nums3.length`
  * `n == nums4.length`
  * `1 <= n <= 200`
  * `-2^28 <= nums1[i], nums2[i], nums3[i], nums4[i] <= 2^28`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0454_Problem4sumIi.java`](./Solution0454_Problem4sumIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

One **brute force approach** came in mind, let\'s iterate over all the array & form all the **possible tuples** & see how many **tuples** are having **sum zero**

ANALYSIS :- `[Time Limit Exceed]`
* **Time Complexity :- BigO(N^4)**

But, if you have solve 2-sum problem then you might have guess that we have to store some kind of data & make use of that and get access in O(1) time in data structure, so it\'s **HashMap**

Let just optimize a little bit. Just a bit,
Remove 1 loop **"l"** and we will use HashMap which will track the frequency of each number in our Array

Let me show you it in our code:-

In this solution we reduce the Time Complexity from **O(N^4) -> O(N^3)** as still we running 3 nested for loop
ANALYSIS :- `[Time Limit Exceed]`
* **Time Complexity :- BigO(N^3)**

**Now, you think why don\'t we move one more array in our HashMap and do the same logic**. I\'ll say we gonna do that exact same thing, we will take one more for loop and put it in HashMap. So, what we will do is, take **"k"** for loop and when we put in Map **"l"** already present. By that we will form all the pair of **"l n k"**

Let\'s look at it\'s code,

**Java**

**C++**

Now as you can see we have optimize it more. And the time complexity of solution has reduce from **O(N^3) -> O(N^2)**
ANALYSIS :-
* **Time Complexity :-** BigO(N^2)

* **Space Complexity :-** BigO(N^2)

**ANALYSIS, detailed EXPLANATION :-**

_Explanation source: [original post](https://leetcode.com/problems/4sum-ii/solutions/1740606/)_

```java
import java.util.*;

public class Solution0454_Problem4sumIi {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0454_Problem4sumIiTest.java`](../../../../../../test/java/leetcode/arrays/lc_0454_4sum_ii/java/Solution0454_Problem4sumIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

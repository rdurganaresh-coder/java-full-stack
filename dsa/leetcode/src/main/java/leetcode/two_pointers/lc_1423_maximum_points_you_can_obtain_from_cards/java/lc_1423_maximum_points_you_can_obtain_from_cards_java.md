<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1423 — Maximum Points You Can Obtain from Cards

### *Sliding Window & Two Pointers · Array, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1423** | 🟡 Medium | Array, Sliding Window, Prefix Sum | [`Solution1423_MaximumPointsYouCanObtainFromCards.java`](./Solution1423_MaximumPointsYouCanObtainFromCards.java) | [Open Problem](https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are several cards **arranged in a row** , and each card has an associated number of points. The points are given in the integer array `cardPoints`.

In one step, you can take one card from the beginning or from the end of the row. You have to take exactly `k` cards.

Your score is the sum of the points of the cards you have taken.

Given the integer array `cardPoints` and the integer `k`, return the _maximum score_ you can obtain.

**Example 1:**
    
    
    **Input:** cardPoints = [1,2,3,4,5,6,1], k = 3
    **Output:** 12
    **Explanation:** After the first step, your score will always be 1. However, choosing the rightmost card first will maximize your total score. The optimal strategy is to take the three cards on the right, giving a final score of 1 + 6 + 5 = 12.
    

**Example 2:**
    
    
    **Input:** cardPoints = [2,2,2], k = 2
    **Output:** 4
    **Explanation:** Regardless of which two cards you take, your score will always be 4.
    

**Example 3:**
    
    
    **Input:** cardPoints = [9,7,7,9,7,7,9], k = 7
    **Output:** 55
    **Explanation:** You have to take all the cards. Your score is the sum of points of all cards.
    

**Constraints:**

  * `1 <= cardPoints.length <= 10^5`
  * `1 <= cardPoints[i] <= 10^4`
  * `1 <= k <= cardPoints.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1423_MaximumPointsYouCanObtainFromCards.java`](./Solution1423_MaximumPointsYouCanObtainFromCards.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

Since we\'re forced to take **K** amount of cards no matter what, we can solve this problem with a **two-pointer system** with a **sliding window** approach. Instead of counting the sum of the values _between_ the two pointers, we\'ll instead be counting the sum of the values _outside_ the sliding window.

We can start by iterating through the first **K** cards of our card list (**C**) and finding the **total** points. At this point, our reverse window will be the cards from **i = K** to **j = C.length - 1**. At each iteration, we\'ll slide the window backwards, removing one card from the left side (**-C[i]**) and adding one card from the right side (**+C[j]**) each time.

We should keep track of the **best** possible result at each iteration, then **return best** once we reach the end.

 - _**Time Complexity: O(K)**_
 - _**Space Complexity: O(1)**_

---

**Javascript Code**

The best result for the code below is **80ms / 45.4MB** (beats 95% / 99%).

---

**Python Code**

The best result for the code below is **380ms / 27.5MB** (beats 100% / 87%).

---

**Java Code**

The best result for the code below is **1ms / 48.0MB** (beats 100% / 75%).

---

**C++ Code**

The best result for the code below is **44ms / 42.3MB** (beats 98% / 77%).

_Explanation source: [original post](https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/solutions/1202397/)_

```java
import java.util.*;

public class Solution1423_MaximumPointsYouCanObtainFromCards {
    public int maxScore(int[] cardPoints, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1423_MaximumPointsYouCanObtainFromCardsTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1423_maximum_points_you_can_obtain_from_cards/java/Solution1423_MaximumPointsYouCanObtainFromCardsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

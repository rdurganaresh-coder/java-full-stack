<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1478 — Allocate Mailboxes

### *Dynamic Programming · Array, Math, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1478** | 🔴 Hard | Array, Math, Dynamic Programming, Sorting | [`Solution1478_AllocateMailboxes.java`](./Solution1478_AllocateMailboxes.java) | [Open Problem](https://leetcode.com/problems/allocate-mailboxes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the array `houses` where `houses[i]` is the location of the `i^th` house along a street and an integer `k`, allocate `k` mailboxes in the street.

Return _the**minimum** total distance between each house and its nearest mailbox_.

The test cases are generated so that the answer fits in a 32-bit integer.

**Example 1:**

![](./images/lc_1478_allocate_mailboxes_img1.png)
    
    
    **Input:** houses = [1,4,8,10,20], k = 3
    **Output:** 5
    **Explanation:** Allocate mailboxes in position 3, 9 and 20.
    Minimum total distance from each house to nearest mailboxes is |3-1| + |4-3| + |9-8| + |10-9| + |20-20| = 5 
    

**Example 2:**

![](./images/lc_1478_allocate_mailboxes_img2.png)
    
    
    **Input:** houses = [2,3,5,12,18], k = 2
    **Output:** 9
    **Explanation:** Allocate mailboxes in position 3 and 14.
    Minimum total distance from each house to nearest mailboxes is |2-3| + |3-3| + |5-3| + |12-14| + |18-14| = 9.
    

**Constraints:**

  * `1 <= k <= houses.length <= 100`
  * `1 <= houses[i] <= 10^4`
  * All the integers of `houses` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1478_AllocateMailboxes.java`](./Solution1478_AllocateMailboxes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Core idea: Best way to place 1 mailbox for a set of houses is to place at the house that sits in the middle.

Why?

>Let\'s assume there are r houses to right and l houses to the left of the place where we place mailbox. Now, If you don\'t place the mailbox in the middle house but to the left of the middle(i.e. r > l). Moving one place to right will reduce distances by r and increase distance by l which will be an improvement since r > l. Hence, it\'s best we keep moving towards middle house.

For example: [6, 8, 9, 11, 15] and you have 1 mailbox.

Now if you place mailbox at 6: Cost = (8-6) + (9-6) + (11-6) + (15-6)                                 ====> 19
Now if you place mailbox at 7: Cost = (7-6) + (8-7) + (9-7) + (11-7) + (15-7)                    ====> 16
Now if you place mailbox at 8: Cost = (8-6)  + (9-8) + (11-8) + (15-8)                                ====> 13
Now if you place mailbox at 9: Cost = (9-6)  + (9-8) + (11-9) + (15-9)                                ====> 12   <---------- Middle house has lowest
Now if you place mailbox at 10: Cost = (10-6)  + (10-8) + (10-9) + (11-10) + (15-10)    ====> 13
Now if you place mailbox at 11: Cost = (11-6)  + (11-8) + (11-9) + (15-11)                      ====> 14
Now if you place mailbox at 15: Cost = (15-6)  + (15-8) + (15-9) + (15-11)                      ====> 26

9 has the lowest cost.

Now, we can recursively solve this:

At step 1: Try to place 1st mailbox in (1, 2, 3, 4 .. n) houses. After placing at the ith point, move to step 2
At step 2: Try to place 2nd mailbox in (i+1, i+2, ... n) houses.

At step k: Try to place kth mailbox remaining houses.

Possible common mistake: We will need to sort the houses since they are not given sorted in input.

Complexity: There are n * k DP states with each performing n * n operations.

Note, we can pre-compute cost for all range of houses beforehand and therefore, reducing the complexity:

Complexity: There are n * k DP states with each performing n operations.

_Explanation source: [original post](https://leetcode.com/problems/allocate-mailboxes/solutions/685321/)_

```java
import java.util.*;

public class Solution1478_AllocateMailboxes {
    public int minDistance(int[] houses, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1478_AllocateMailboxesTest.java`](../../../../../../test/java/leetcode/dp/lc_1478_allocate_mailboxes/java/Solution1478_AllocateMailboxesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

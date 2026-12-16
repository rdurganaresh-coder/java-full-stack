<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #825 — Friends Of Appropriate Ages

### *Binary Search · Array, Two Pointers, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#825** | 🟡 Medium | Array, Two Pointers, Binary Search, Sorting | [`Solution0825_FriendsOfAppropriateAges.java`](./Solution0825_FriendsOfAppropriateAges.java) | [Open Problem](https://leetcode.com/problems/friends-of-appropriate-ages/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` persons on a social media website. You are given an integer array `ages` where `ages[i]` is the age of the `i^th` person.

A Person `x` will not send a friend request to a person `y` (`x != y`) if any of the following conditions is true:

  * `age[y] <= 0.5 * age[x] + 7`
  * `age[y] > age[x]`
  * `age[y] > 100 && age[x] < 100`



Otherwise, `x` will send a friend request to `y`.

Note that if `x` sends a request to `y`, `y` will not necessarily send a request to `x`. Also, a person will not send a friend request to themself.

Return _the total number of friend requests made_.

**Example 1:**
    
    
    **Input:** ages = [16,16]
    **Output:** 2
    **Explanation:** 2 people friend request each other.
    

**Example 2:**
    
    
    **Input:** ages = [16,17,18]
    **Output:** 2
    **Explanation:** Friend requests are made 17 -> 16, 18 -> 17.
    

**Example 3:**
    
    
    **Input:** ages = [20,30,100,110,120]
    **Output:** 3
    **Explanation:** Friend requests are made 110 -> 100, 120 -> 110, 120 -> 100.
    

**Constraints:**

  * `n == ages.length`
  * `1 <= n <= 2 * 10^4`
  * `1 <= ages[i] <= 120`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0825_FriendsOfAppropriateAges.java`](./Solution0825_FriendsOfAppropriateAges.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Many posts have already mentioned the conditions can be summed up as:
> Person A will friend request B iif
> **0.5 * age[A] + 7 < age[B] <= age[A]**

So just iterate over the possible values of B\'s age.
Sum how many people there are in each age year to make calculations more efficient.

_Explanation source: [original post](https://leetcode.com/problems/friends-of-appropriate-ages/solutions/558722/)_

```java
import java.util.*;

public class Solution0825_FriendsOfAppropriateAges {
    public int numFriendRequests(int[] ages) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0825_FriendsOfAppropriateAgesTest.java`](../../../../../../test/java/leetcode/binary_search/lc_0825_friends_of_appropriate_ages/java/Solution0825_FriendsOfAppropriateAgesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

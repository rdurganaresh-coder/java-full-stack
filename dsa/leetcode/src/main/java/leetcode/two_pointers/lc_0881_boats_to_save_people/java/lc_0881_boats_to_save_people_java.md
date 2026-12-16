<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #881 — Boats to Save People

### *Sliding Window & Two Pointers · Array, Two Pointers, Greedy, Sorting, Timsort*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#881** | 🟡 Medium | Array, Two Pointers, Greedy, Sorting, Timsort | [`Solution0881_BoatsToSavePeople.java`](./Solution0881_BoatsToSavePeople.java) | [Open Problem](https://leetcode.com/problems/boats-to-save-people/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `people` where `people[i]` is the weight of the `i^th` person, and an **infinite number of boats** where each boat can carry a maximum weight of `limit`. Each boat carries at most two people at the same time, provided the sum of the weight of those people is at most `limit`.

Return _the minimum number of boats to carry every given person_.

**Example 1:**
    
    
    **Input:** people = [1,2], limit = 3
    **Output:** 1
    **Explanation:** 1 boat (1, 2)
    

**Example 2:**
    
    
    **Input:** people = [3,2,2,1], limit = 3
    **Output:** 3
    **Explanation:** 3 boats (1, 2), (2) and (3)
    

**Example 3:**
    
    
    **Input:** people = [3,5,3,4], limit = 5
    **Output:** 4
    **Explanation:** 4 boats (3), (3), (4), (5)
    

**Constraints:**

  * `1 <= people.length <= 5 * 10^4`
  * `1 <= people[i] <= limit <= 3 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0881_BoatsToSavePeople.java`](./Solution0881_BoatsToSavePeople.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

How\'s going Ladies - n - Gentlemen, today we are going to solve another cooleast problem i.e. **Boats to Save People**

So, let\'s see what problem is saying,

Let\'s take one example, inorder to understand the problem:-
**Input**: people = [7,9,3,2,8,6,4,5], limit = 10
**Output**: 5

Okay so let\'s see what the very **`Brute-Force approach`** comes in your mind after looking at this,
We have the array & use 2 pointers.
* One of them starting from **0th index** and another from **1st index**. We gonna have one count variable as well, which helps us in get the no. of count of boats.

* Sum them up & if their weight is less than or equals to limit, then increment the count otherwise increment the **1st index** pointer, until we find less then or equal to the limit
* If unable to find anyone of them, we gonna increment the count of **0th index** pointer

So, as you can see it\'s not a good way, because we are re-visiting the character which we have already visited & we are recalculating it.

In this Approach, our **Time Complexity will be O(N^2)**

<hr>
<hr>

<hr>
<hr>

I\'ll say okay, let\'s move to Optimise Approach.
So, for optimisation my **1st Step is sort the Array**

Now you ask, what\'s the benefit of doing that? Well, the benefit of sorting is, we can take one max. weight person & one min weight person in the boat/
And for that we gonna sort the array.

Using above example :-
`[7,9,3,2,8,6,4,5]`
**After Sorting**
`[2,3,4,5,6,7,8,9]`

So, for optimisation my **2nd Step will be create 2 pointer\'s**
* One will be my **left pointer** intially on the extreme left i.e. starting of the array

* One will be my **right pointer** intially on the extreme right i.e. end of the array

Let\'s talk about what we\'ll do when we face **`possibility no. 1.0`**
If that\'s the case then we only require single boat & increment the `boatCount`, `left pointer` & decrement the `right pointer`

Let\'s talk about what we\'ll do when we face **`possibility no. 2.0`**
If that\'s the case then we only one person will go in boat & increment the `boatCount` & decrement the `right pointer`

**We have talk a lot, now let\'s see it\'s visually:**

*I hope ladies - n - gentlemen approach is absolute clear,* **Let\'s code it up:**

**Java**

**C++**

ANALYSIS:
* **Time Complexity :-** BigO(NlogN)

* **Space COmplexity :-** BigO(1)

_Explanation source: [original post](https://leetcode.com/problems/boats-to-save-people/solutions/1877945/)_

```java
import java.util.*;

public class Solution0881_BoatsToSavePeople {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int boatsNeeded = 0;
        int lightIdx = 0;
        int heavyIdx = people.length-1;
        while (lightIdx <= heavyIdx) {
            if (people[lightIdx] + people[heavyIdx] <= limit) 
                lightIdx++;
            heavyIdx--;
            boatsNeeded++;
        }
        return boatsNeeded;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0881_BoatsToSavePeopleTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0881_boats_to_save_people/java/Solution0881_BoatsToSavePeopleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

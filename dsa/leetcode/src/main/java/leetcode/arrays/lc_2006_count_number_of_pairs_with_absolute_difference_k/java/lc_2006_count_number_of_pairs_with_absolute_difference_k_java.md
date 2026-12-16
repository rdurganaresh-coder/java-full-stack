<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2006 — Count Number of Pairs With Absolute Difference K

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2006** | 🟢 Easy | Array, Hash Table, Counting | [`Solution2006_CountNumberOfPairsWithAbsoluteDifferenceK.java`](./Solution2006_CountNumberOfPairsWithAbsoluteDifferenceK.java) | [Open Problem](https://leetcode.com/problems/count-number-of-pairs-with-absolute-difference-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return _the number of pairs_ `(i, j)` _where_ `i < j` _such that_ `|nums[i] - nums[j]| == k`.

The value of `|x|` is defined as:

  * `x` if `x >= 0`.
  * `-x` if `x < 0`.



**Example 1:**
    
    
    **Input:** nums = [1,2,2,1], k = 1
    **Output:** 4
    **Explanation:** The pairs with an absolute difference of 1 are:
    - [**_1_** ,**_2_** ,2,1]
    - [**_1_** ,2,**_2_** ,1]
    - [1,**_2_** ,2,**_1_**]
    - [1,2,**_2_** ,**_1_**]
    

**Example 2:**
    
    
    **Input:** nums = [1,3], k = 3
    **Output:** 0
    **Explanation:** There are no pairs with an absolute difference of 3.
    

**Example 3:**
    
    
    **Input:** nums = [3,2,1,5,4], k = 2
    **Output:** 3
    **Explanation:** The pairs with an absolute difference of 2 are:
    - [**_3_** ,2,**_1_** ,5,4]
    - [**_3_** ,2,1,**_5_** ,4]
    - [3,**_2_** ,1,5,**_4_**]
    

**Constraints:**

  * `1 <= nums.length <= 200`
  * `1 <= nums[i] <= 100`
  * `1 <= k <= 99`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2006_CountNumberOfPairsWithAbsoluteDifferenceK.java`](./Solution2006_CountNumberOfPairsWithAbsoluteDifferenceK.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**11/7/2022**: Fixed an issue with `if...else...` condition. Kudos to @ishan-agrawal and @IntiazAbir for help.

**101**
What\'s absolute difference (AD)? According to https://en.wikipedia.org/wiki/Absolute_difference, AD describes the **distance** on the real line between the points.

An example:

The AD of pair (-1,2) /* (start, end) */, going from **left to right**, is |2 - (-1)| = |3| = 3. Also going backward, from **right to left**, for another pair (2,-1) is also |-1 - 2| = |-3| = 3.

Now, back to our problem:

**Problem statement**
Copy + paste with important parts highlighted (now in **bold**!)

Return the number of pairs (i, j) **where i < j** such that **|nums[i] - nums[j]| == k.**

**Approach #1: Bruteforce**
Find all possible pairs (1...n, 1...n) and check Math.abs(nums[i] - nums[j]) == k ?

Example: [1,2]

We need to be careful here, as just by going (1...n, 1...n) we will count (1,2) and (2,1) which is double counting (https://brilliant.org/wiki/double-counting-definition/). According to the problem statement "pairs (i, j) **where i < j**", so we cannot just returt all |pair| == k.

How do we filter pairs with i < j?

Let\'s looks at provided in the definition example:

The first idea coming to your mind might be (you will see later why it\'s not the one we need):

The double loop will run in n^2 and will work and we are done. Right?
According to the constraints section: **1 <= nums.length <= 200** (4*10^4, OJ accepts it)

*Interviewer: Can you do better?*  \xAF\\_(\u30C4)_/\xAF

**Approach #1.5: Another bruteforce**
So what is wrong with the logic above? It works and was accepted by OJ.

It is not wrong, it is just not sutable for the future optimization to O(n) because it leads to nowhere in the current state. Why?

When we are going to "transition" from n^2 to n we will not have an opportunity to look for "a future" element in the array. Eventually we will have only 1 pass (1 ... n), left-to-right.

Let\'s rework approach #1.

The second idea:

It also works and is accepted by OJ. What did we improve here?
Now we do not depend on "a future" element and work only with known so far elements.

**Approach #2: from n^2 to 1-pass n**

Let\'s start with a few simple examples to demonstrate how absolute difference (AD) works:

Example: **[1,2], k=1**

Let\'s expand  for the example above:

According to "101" and when nums[i] > nums[j] we know that |2-1| = 1 expands to 2-1 = 1. k cannot be negative because the distance between (start, end) or (end, start) is always a positive value (you go forward or backward the same distance, just a different direction). So we just drop "|"s and get the following condition:

. Also in "approach 1.5" **j < i** is always true.

Let\'s test it:

Works fine. So far, so good.

Example: **[2,1], k=1**

Code above does not work for the case. Why?

Because according to our logic  we do not count the pair as a valid one. Remember **k** cannot be negative.

How to resolve the issue?
We know that the distance between |1-2| = 1 is the same as |2-1| = 1. which is .

Let\'s add the new logic and test the code for [1,2] and [2,1], k=1:

Now we have the code that works for [1,2] and [2,1].

*Interviewer: Can you do better now?!*  (\u25B0\u02D8\u25E1\u02D8\u25B0)

Remember *we will have an opportunity to look for an element from the past* ? Let\'s utilizae this oportunity for optimization:

How can we remove the inner loop  ?
We can replace it with a HashSet to reduce O(n) traversals to O(1) lookup.

What should we store in the hashset? What can we store? No nums[j], k is a constant. Left - nums[i], our variable number.

From the 3 variables in the expressions:  and  we know 2 - nums[i] and k.

How to calculate nums[j] ?

Simple math:
 and
=>
 and

So all we have to do now is to check if the new conditons above "work for us" and do "ans++".

Let\'s code it:

This one works fine for [1,2], [2,1], [1,2,1], k=1 and is O(n).

Example: **[1,1,2], k=1**

The code above works fine for pairs i < j when there are no duplicate pairs. For the example above the pairs should be: [2,1] and [2,1], but we got only [2,1]. How come? This is because we use the hashset data structure. It keeps only 1 copy of an element.

Okay. How can we keep values with duplicates count? Like (nums[i], count) ? HashMap to the rescue.
Also since now we will need to count duplicates too and thus  will need to be changed to

Let\'s code it:

**Further optimizations and code encryption:**

From the problem\'s constraints section we know that
Thus we can replace the hashmap with an array. The algo looks quite similar to the first part of **Counting Sort** algo.

As you can see, there is no *magic*.

Thanks to @Feresini for thought provoking.

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-pairs-with-absolute-difference-k/solutions/1647117/)_

```java
import java.util.*;

public class Solution2006_CountNumberOfPairsWithAbsoluteDifferenceK {
    public int countKDifference(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2006_CountNumberOfPairsWithAbsoluteDifferenceKTest.java`](../../../../../../test/java/leetcode/arrays/lc_2006_count_number_of_pairs_with_absolute_difference_k/java/Solution2006_CountNumberOfPairsWithAbsoluteDifferenceKTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

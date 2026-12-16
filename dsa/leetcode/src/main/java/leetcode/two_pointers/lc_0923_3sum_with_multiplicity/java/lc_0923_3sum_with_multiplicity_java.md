<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #923 — 3Sum With Multiplicity

### *Sliding Window & Two Pointers · Array, Hash Table, Two Pointers, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#923** | 🟡 Medium | Array, Hash Table, Two Pointers, Sorting, Counting | [`Solution0923_Problem3sumWithMultiplicity.java`](./Solution0923_Problem3sumWithMultiplicity.java) | [Open Problem](https://leetcode.com/problems/3sum-with-multiplicity/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `arr`, and an integer `target`, return the number of tuples `i, j, k` such that `i < j < k` and `arr[i] + arr[j] + arr[k] == target`.

As the answer can be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** arr = [1,1,2,2,3,3,4,4,5,5], target = 8
    **Output:** 20
    **Explanation:**
    Enumerating by the values (arr[i], arr[j], arr[k]):
    (1, 2, 5) occurs 8 times;
    (1, 3, 4) occurs 8 times;
    (2, 2, 4) occurs 2 times;
    (2, 3, 3) occurs 2 times.
    

**Example 2:**
    
    
    **Input:** arr = [1,1,2,2,2,2], target = 5
    **Output:** 12
    **Explanation:**
    arr[i] = 1, arr[j] = arr[k] = 2 occurs 12 times:
    We choose one 1 from [1,1] in 2 ways,
    and two 2s from [2,2,2,2] in 6 ways.
    

**Example 3:**
    
    
    **Input:** arr = [2,1,3], target = 6
    **Output:** 1
    **Explanation:** (1, 2, 3) occured one time in the array so we return 1.
    

**Constraints:**

  * `3 <= arr.length <= 3000`
  * `0 <= arr[i] <= 100`
  * `0 <= target <= 300`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0923_Problem3sumWithMultiplicity.java`](./Solution0923_Problem3sumWithMultiplicity.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

The naive approach here would be to attempt all permutations, but that would run up to **2.7e10** attempts. The first important thing to notice is that the range of numbers is very small at **[0,100]**. With that few number options, any large input array (**A**) will have many duplicates, which means we\'re looking at a **combinatorics** solution.

In order to use the combinatorics shortcut, however, we\'ll first have to make a **frequency map** of the numbers in **A**. We could always use a standard map for this, but since the range of numbers is so small and **0-indexed**, it makes more sense to use an **array** instead.

After we\'ve iterated through **A** and filled our number map (**nmap**) with the number frequencies, we can get down to the real work. The normal approach here would be to figure out the distinct numbers available and use nested loops to attempt every possible permutation. But rather than doing this, which would require many array calls, we can again take advantage of the fact that the number range is so small.

We can iterate through every possible permutation from **[0,100]**, regardless of wheter the numbers are in **A**. Since we\'ve made a frequency map, those numbers will be represented as **0**\'s, which will handily prevent anything from being added to our answer (**ans**) for permutations that we can\'t make, and by using simple math instead of many array calls, we can actually be more performant.

Still, there are ways to streamline this process. The basic approach will be to use a **2-pointer system** to find two of our values and then mathematically figure the third, before applying the proper permutation formula to the values.

It should be apparent that our largest value (**k**) can never go above the target (**T**), nor can it obviously go above the max value of **100**, so we can start it out at **min(T, 100)** and decrement from there. Also, since it will always represents the largest of the three values, it can never go below **T / 3**, because then the two smaller numbers would never be able to bring it up to **T**.

Moving down to the next value (**j**), we can see that it can never be larger than **k** by definition, nor can it be larger than the remaining amount of space (**rem**) left to **T**, so we should start it at **min(rem, k)**. Similar to **k**, **j** can also never go below **rem / 2**.

Once we have two of the three values, we can check for their frequencies. If any of them are **0**\'s, then it will automatically make the result of its permutation check a **0** as well. We can also potentially save some processing by checking for **0**\'s and **continuing** before applying the combinatorics formulas.

If **i == k**, then we know that **i == j == k** because **j** has to be between **i** and **k**, so we\'ll have to use the **n choose 3** formula. We should also check if any two other values are the same, then we should use **(n choose 2) * (n choose 1)**. Otherwise, we can just use the simple combinations formula.

Then it\'s important to remember to apply the **modulo** before **returning**.

---

**Implementation**

Javascript was actually faster with an approach that featured isolating the actual distinct elements, sorting them, and then running efficiently through the combinations, but the code was much longer and more complex. This method is much easier and nearly as fast. In either case, we should use a typed array here for the arraymap.

Java was oddly slower at the iteration shortcuts and actually ran faster without the added processes.

Java and C++ should use **long** for their **ans** (prior to returning it, at least), and even for **nmap**, otherwise we\'ll have to cast those values to **long** each time anyway.

---

**Javascript Code**

The best result for the code below is **68ms / 40.5MB** (beats 100% / 80%).

---

**Python Code**

The best result for the code below is **60ms / 14.2MB** (beats 100% / 92%).

---

**Java Code**

The best result for the code below is **1ms / 38.3MB** (beats 100% / 98%).

---

**C++ Code**

The best result for the code below is **4ms / 10.2MB** (beats 99% / 100%).

_Explanation source: [original post](https://leetcode.com/problems/3sum-with-multiplicity/solutions/1123830/)_

```java
import java.util.*;

public class Solution0923_Problem3sumWithMultiplicity {
    public int threeSumMulti(int[] arr, int target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0923_Problem3sumWithMultiplicityTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0923_3sum_with_multiplicity/java/Solution0923_Problem3sumWithMultiplicityTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

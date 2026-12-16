<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2150 — Find All Lonely Numbers in the Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2150** | 🟡 Medium | Array, Hash Table, Counting | [`Solution2150_FindAllLonelyNumbersInTheArray.java`](./Solution2150_FindAllLonelyNumbersInTheArray.java) | [Open Problem](https://leetcode.com/problems/find-all-lonely-numbers-in-the-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. A number `x` is **lonely** when it appears only **once** , and no **adjacent** numbers (i.e. `x + 1` and `x - 1)` appear in the array.

Return _**all** lonely numbers in _`nums`. You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** nums = [10,6,5,8]
    **Output:** [10,8]
    **Explanation:** 
    - 10 is a lonely number since it appears exactly once and 9 and 11 does not appear in nums.
    - 8 is a lonely number since it appears exactly once and 7 and 9 does not appear in nums.
    - 5 is not a lonely number since 6 appears in nums and vice versa.
    Hence, the lonely numbers in nums are [10, 8].
    Note that [8, 10] may also be returned.
    

**Example 2:**
    
    
    **Input:** nums = [1,3,5,3]
    **Output:** [1,5]
    **Explanation:** 
    - 1 is a lonely number since it appears exactly once and 0 and 2 does not appear in nums.
    - 5 is a lonely number since it appears exactly once and 4 and 6 does not appear in nums.
    - 3 is not a lonely number since it appears twice.
    Hence, the lonely numbers in nums are [1, 5].
    Note that [5, 1] may also be returned.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2150_FindAllLonelyNumbersInTheArray.java`](./Solution2150_FindAllLonelyNumbersInTheArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Complexity
Time O(n)
Space O(n)

 Iterating over the map could be better becase of the duplicates in the nums array, thanks @indianpie.

_Explanation source: [original post](https://leetcode.com/problems/find-all-lonely-numbers-in-the-array/solutions/1711428/)_

```java
import java.util.*;

public class Solution2150_FindAllLonelyNumbersInTheArray {
    public List<Integer> findLonely(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2150_FindAllLonelyNumbersInTheArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_2150_find_all_lonely_numbers_in_the_array/java/Solution2150_FindAllLonelyNumbersInTheArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

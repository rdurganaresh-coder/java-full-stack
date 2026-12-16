<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #442 — Find All Duplicates in an Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#442** | 🟡 Medium | Array, Hash Table, Sorting | [`Solution0442_FindAllDuplicatesInAnArray.java`](./Solution0442_FindAllDuplicatesInAnArray.java) | [Open Problem](https://leetcode.com/problems/find-all-duplicates-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` of length `n` where all the integers of `nums` are in the range `[1, n]` and each integer appears **at most** **twice** , return _an array of all the integers that appears**twice**_.

You must write an algorithm that runs in `O(n)` time and uses only _constant_ auxiliary space, excluding the space needed to store the output

**Example 1:**
    
    
    **Input:** nums = [4,3,2,7,8,2,3,1]
    **Output:** [2,3]
    

**Example 2:**
    
    
    **Input:** nums = [1,1,2]
    **Output:** [1]
    

**Example 3:**
    
    
    **Input:** nums = [1]
    **Output:** []
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `1 <= nums[i] <= n`
  * Each element in `nums` appears **once** or **twice**.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0442_FindAllDuplicatesInAnArray.java`](./Solution0442_FindAllDuplicatesInAnArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

"Happy Holi to all my friends! Keep coding with colorful solutions!" \uD83C\uDFA8\uD83C\uDF1F
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To solve this problem in O(n) time and constant extra space, we can utilize the fact that all integers in the array are in the range [1, n] and each integer appears once or twice. We can iterate through the array and use each element as an index to mark the corresponding element as negative. If we encounter an element that is already negative, it means we have seen it before and it\'s a duplicate.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize an empty vector ans to store the duplicates.
2. Iterate through the array nums.
3. For each element nums[i], take its absolute value x.
4. Check if nums[x-1] is negative.
5. If it is, then x is a  duplicate, so add it to ans.
6. Otherwise, mark nums[x-1] as negative.
7. Return ans.
**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(k)
       max value of k = n/2
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-all-duplicates-in-an-array/solutions/4921063/)_

```java
import java.util.*;

public class Solution0442_FindAllDuplicatesInAnArray {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> res = new ArrayList<>();

        for (int n : nums) {
            n = Math.abs(n);
            if (nums[n - 1] < 0)
                res.add(n);
            nums[n - 1] = -nums[n - 1];
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0442_FindAllDuplicatesInAnArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_0442_find_all_duplicates_in_an_array/java/Solution0442_FindAllDuplicatesInAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

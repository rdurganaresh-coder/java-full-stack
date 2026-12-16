<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2442 — Count Number of Distinct Integers After Reverse Operations

### *Bit Manipulation & Math · Array, Hash Table, Math, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2442** | 🟡 Medium | Array, Hash Table, Math, Counting | [`Solution2442_CountNumberOfDistinctIntegersAfterReverseOperations.java`](./Solution2442_CountNumberOfDistinctIntegersAfterReverseOperations.java) | [Open Problem](https://leetcode.com/problems/count-number-of-distinct-integers-after-reverse-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of **positive** integers.

You have to take each integer in the array, **reverse its digits** , and add it to the end of the array. You should apply this operation to the original integers in `nums`.

Return _the number of**distinct** integers in the final array_.

**Example 1:**
    
    
    **Input:** nums = [1,13,10,12,31]
    **Output:** 6
    **Explanation:** After including the reverse of each number, the resulting array is [1,13,10,12,31,_1,31,1,21,13_].
    The reversed integers that were added to the end of the array are underlined. Note that for the integer 10, after reversing it, it becomes 01 which is just 1.
    The number of distinct integers in this array is 6 (The numbers 1, 10, 12, 13, 21, and 31).

**Example 2:**
    
    
    **Input:** nums = [2,2,2]
    **Output:** 1
    **Explanation:** After including the reverse of each number, the resulting array is [2,2,2,_2,2,2_].
    The number of distinct integers in this array is 1 (The number 2).
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Count Number of Distinct Integers After Reverse Operations || Hash Map || Very Simple — [`Solution2442_CountNumberOfDistinctIntegersAfterReverseOperations.java`](./Solution2442_CountNumberOfDistinctIntegersAfterReverseOperations.java)

#### 📝 Explanation

The key insight is that reversing a number and adding it to the set of numbers will increase the number of distinct values. Since we only care about distinct integers, we can use a $Set$ to track them.

---
- Initialize a $Set$ to store distinct integers.
- Iterate through each number in $nums$.
- For each number:
  - Add the original number to the set.
  - Reverse its digits, convert back to number, and add that to the set.
- Return the size of the set.

---

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-distinct-integers-after-reverse-operations/solutions/7052846/)_

```java
import java.util.*;

public class Solution2442_CountNumberOfDistinctIntegersAfterReverseOperations {
    public int countDistinctIntegers(int[] nums) {
        Set<Integer> B = new HashSet<>();

        for (int c : nums) {
            int C = reverse(c);
            B.add(c);
            B.add(C);
        }

        return B.size();
    }

    private int reverse(int num) {
        int rev = 0;
        while (num > 0) {
            rev = rev * 10 + (num % 10);
            num /= 10;
        }
        return rev;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2442_CountNumberOfDistinctIntegersAfterReverseOperationsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2442_count_number_of_distinct_integers_after_reverse_operations/java/Solution2442_CountNumberOfDistinctIntegersAfterReverseOperationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

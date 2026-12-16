<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1585 — Check If String Is Transformable With Substring Sort Operations

### *Strings · String, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1585** | 🔴 Hard | String, Greedy, Sorting | [`Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations.java`](./Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations.java) | [Open Problem](https://leetcode.com/problems/check-if-string-is-transformable-with-substring-sort-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s` and `t`, transform string `s` into string `t` using the following operation any number of times:

  * Choose a **non-empty** substring in `s` and sort it in place so the characters are in **ascending order**. 
    * For example, applying the operation on the underlined substring in `"1 _4234_ "` results in `"1 _2344_ "`.



Return `true` if _it is possible to transform`s` into `t`_. Otherwise, return `false`.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "84532", t = "34852"
    **Output:** true
    **Explanation:** You can transform s into t using the following sort operations:
    "84 _53_ 2" (from index 2 to 3) -> "84 _35_ 2"
    "_843_ 52" (from index 0 to 2) -> "_348_ 52"
    

**Example 2:**
    
    
    **Input:** s = "34521", t = "23415"
    **Output:** true
    **Explanation:** You can transform s into t using the following sort operations:
    "_3452_ 1" -> "_2345_ 1"
    "234 _51_ " -> "234 _15_ "
    

**Example 3:**
    
    
    **Input:** s = "12345", t = "12435"
    **Output:** false
    

**Constraints:**

  * `s.length == t.length`
  * `1 <= s.length <= 10^5`
  * `s` and `t` consist of only digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Java solution - swapping the digits  — [`Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations.java`](./Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations.java)

#### 📝 Explanation

**Intuition**

Sorting a substring in ascending order is the same as doing adjacent swaps, where a smaller digit moves left past a larger one. The key idea: **a digit can shift left only past digits larger than itself**. To place each digit of `t`, we take the leftmost unused copy of that digit in `s`. If a smaller digit sits to its left, it blocks the move, so the answer is `false`.

**Approach**

- For each digit `0–9`, store a queue of its positions in `s`, in increasing order.
- Go through `t` from left to right. For each digit `d`:
  - If there's no unused `d` left in `s`, return `false`.
  - Take the leftmost position `idx` of `d`.
  - For every smaller digit `j < d`, if its next unused position is less than `idx`, then `d` can't move past it, so return `false`.
- If every character is placed, return `true`.

**Complexity**

- Time complexity: $$O(10 \cdot n) = O(n)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/check-if-string-is-transformable-with-substring-sort-operations/solutions/8622506/)_

```java
import java.util.*;

public class Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations {
    public boolean isTransformable(String s, String t) {
        List<List<Integer>> occ = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            occ.add(new LinkedList<>());
        }

        for (int i = 0; i < t.length(); i++) {
            occ.get(s.charAt(i) - '0').add(i);
        }

        for (int i = 0; i < s.length(); i++) {
            int target = t.charAt(i) - '0';

            if (occ.get(target).isEmpty()) return false;
            int targetIdx = occ.get(target).removeFirst();
            for (int j = 0; j < 10; j++) {
                if (!occ.get(j).isEmpty() && j < target && occ.get(j).getFirst() < targetIdx) {
                    return false;
                }
            }
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1585_CheckIfStringIsTransformableWithSubstringSortOperationsTest.java`](../../../../../../test/java/leetcode/strings/lc_1585_check_if_string_is_transformable_with_substring_sort_operation/java/Solution1585_CheckIfStringIsTransformableWithSubstringSortOperationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

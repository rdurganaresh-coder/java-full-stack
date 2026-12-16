<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2870 — Minimum Number of Operations to Make Array Empty

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2870** | 🟡 Medium | Array, Hash Table, Greedy, Counting | [`Solution2870_MinimumNumberOfOperationsToMakeArrayEmpty.java`](./Solution2870_MinimumNumberOfOperationsToMakeArrayEmpty.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-make-array-empty/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` consisting of positive integers.

There are two types of operations that you can apply on the array **any** number of times:

  * Choose **two** elements with **equal** values and **delete** them from the array.
  * Choose **three** elements with **equal** values and **delete** them from the array.



Return _the**minimum** number of operations required to make the array empty, or _`-1` _if it is not possible_.

**Example 1:**
    
    
    **Input:** nums = [2,3,3,2,2,4,2,3,4]
    **Output:** 4
    **Explanation:** We can apply the following operations to make the array empty:
    - Apply the first operation on the elements at indices 0 and 3. The resulting array is nums = [3,3,2,4,2,3,4].
    - Apply the first operation on the elements at indices 2 and 4. The resulting array is nums = [3,3,4,3,4].
    - Apply the second operation on the elements at indices 0, 1, and 3. The resulting array is nums = [4,4].
    - Apply the first operation on the elements at indices 0 and 1. The resulting array is nums = [].
    It can be shown that we cannot make the array empty in less than 4 operations.
    

**Example 2:**
    
    
    **Input:** nums = [2,1,2,2,3,3]
    **Output:** -1
    **Explanation:** It is impossible to empty the array.
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`



**Note:** This question is the same as [2244: Minimum Rounds to Complete All Tasks.](https://leetcode.com/problems/minimum-rounds-to-complete-all-tasks/description/)

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2870_MinimumNumberOfOperationsToMakeArrayEmpty.java`](./Solution2870_MinimumNumberOfOperationsToMakeArrayEmpty.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

---

**Approaches**

(Also explained in the code)

1. It uses a map `mp` to calculate the frequency of each number in nums.

1. If any number occurs only once in `nums`, it\'s impossible to achieve the desired pattern, so the function returns -1.

1. It calculates the number of moves needed to make all occurrences of each number a multiple of 3. If there are remaining occurrences (not divisible by 3), it adds one more move for each such occurrence.

1. Finally, it returns the total number of moves needed to achieve the desired pattern.

**Complexity**

- Time complexity:
   $$O(n)$$

- Space complexity:
   $$O(n)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-array-empty/solutions/4501929/)_

```java
import java.util.*;

public class Solution2870_MinimumNumberOfOperationsToMakeArrayEmpty {
    public int minOperations(int[] nums) {
        var counter = new HashMap<Integer, Integer>();
        for (int num: nums) {
            counter.put(num, counter.getOrDefault(num, 0) + 1);
        }
        int ans = 0;
        for (int c: counter.values()) {
            if (c == 1) {
                return -1;
            }
            ans += Math.ceil((double) c / 3);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2870_MinimumNumberOfOperationsToMakeArrayEmptyTest.java`](../../../../../../test/java/leetcode/arrays/lc_2870_minimum_number_of_operations_to_make_array_empty/java/Solution2870_MinimumNumberOfOperationsToMakeArrayEmptyTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

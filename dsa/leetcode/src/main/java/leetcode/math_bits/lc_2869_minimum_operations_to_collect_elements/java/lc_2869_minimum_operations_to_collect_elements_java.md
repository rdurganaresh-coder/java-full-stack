<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2869 — Minimum Operations to Collect Elements

### *Bit Manipulation & Math · Array, Hash Table, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2869** | 🟢 Easy | Array, Hash Table, Bit Manipulation | [`Solution2869_MinimumOperationsToCollectElements.java`](./Solution2869_MinimumOperationsToCollectElements.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-collect-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of positive integers and an integer `k`.

In one operation, you can remove the last element of the array and add it to your collection.

Return _the**minimum number of operations** needed to collect elements_ `1, 2, ..., k`.

**Example 1:**
    
    
    **Input:** nums = [3,1,5,4,2], k = 2
    **Output:** 4
    **Explanation:** After 4 operations, we collect elements 2, 4, 5, and 1, in this order. Our collection contains elements 1 and 2. Hence, the answer is 4.
    

**Example 2:**
    
    
    **Input:** nums = [3,1,5,4,2], k = 5
    **Output:** 5
    **Explanation:** After 5 operations, we collect elements 2, 4, 5, 1, and 3, in this order. Our collection contains elements 1 through 5. Hence, the answer is 5.
    

**Example 3:**
    
    
    **Input:** nums = [3,2,5,3,1], k = 3
    **Output:** 4
    **Explanation:** After 4 operations, we collect elements 1, 3, 5, and 2, in this order. Our collection contains elements 1 through 3. Hence, the answer is 4.
    

**Constraints:**

  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= nums.length`
  * `1 <= k <= nums.length`
  * The input is generated such that you can collect elements `1, 2, ..., k`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2869_MinimumOperationsToCollectElements.java`](./Solution2869_MinimumOperationsToCollectElements.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. **Class Declaration:**
   - `Solution` is a class containing a method called `minOperations`.

2. **Method Signature:**
   - `public int minOperations(List<Integer> nums, int k)`:
     - The method takes a list of integers `nums` and an integer `k` as parameters.
     - It returns an integer representing the minimum number of operations.

3. **Initialization:**
   - `int total_op = 0;`: Initializes a variable `total_op` to keep track of the total number of operations.

   - `Set<Integer> set = new HashSet<>();`: Initializes a HashSet named `set` to store unique integers.

4. **Iterating through the List:**
   - `for (int i = nums.size() - 1; i >= 0; i--) {`: Iterates through the `nums` list in reverse order (from the last element to the first).

5. **Operation Counter:**
   - `total_op++;`: Increments the `total_op` counter in each iteration, counting the number of operations.

6. **Checking and Adding to Set:**
   - `if (nums.get(i) <= k) { set.add(nums.get(i)); }`:
     - Checks if the current element in the list is less than or equal to `k`.
     - If true, adds the element to the `set` to keep track of unique values.

7. **Breaking Condition:**
   - `if (set.size() == k) break;`:
     - Checks if the size of the set is equal to `k`.
     - If true, breaks out of the loop as the required number of unique elements is reached.

8. **Return Statement:**
   - `return total_op;`: Returns the total number of operations performed.

This code counts the minimum number of operations needed to select `k` unique elements from the end of a list of integers (`nums`). The code iterates through the list in reverse order, counting operations and adding unique elements to a set until the required number of unique elements is reached.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-collect-elements/solutions/4110249/)_

```java
import java.util.*;

public class Solution2869_MinimumOperationsToCollectElements {
    public int minOperations(List<Integer> nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2869_MinimumOperationsToCollectElementsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2869_minimum_operations_to_collect_elements/java/Solution2869_MinimumOperationsToCollectElementsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

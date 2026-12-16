<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2475 — Number of Unequal Triplets in Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2475** | 🟢 Easy | Array, Hash Table, Sorting | [`Solution2475_NumberOfUnequalTripletsInArray.java`](./Solution2475_NumberOfUnequalTripletsInArray.java) | [Open Problem](https://leetcode.com/problems/number-of-unequal-triplets-in-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of positive integers `nums`. Find the number of triplets `(i, j, k)` that meet the following conditions:

  * `0 <= i < j < k < nums.length`
  * `nums[i]`, `nums[j]`, and `nums[k]` are **pairwise distinct**. 
    * In other words, `nums[i] != nums[j]`, `nums[i] != nums[k]`, and `nums[j] != nums[k]`.



Return _the number of triplets that meet the conditions._

**Example 1:**
    
    
    **Input:** nums = [4,4,2,4,3]
    **Output:** 3
    **Explanation:** The following triplets meet the conditions:
    - (0, 2, 4) because 4 != 2 != 3
    - (1, 2, 4) because 4 != 2 != 3
    - (2, 3, 4) because 2 != 4 != 3
    Since there are 3 triplets, we return 3.
    Note that (2, 0, 4) is not a valid triplet because 2 > 0.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1,1,1]
    **Output:** 0
    **Explanation:** No triplets meet the conditions so we return 0.
    

**Constraints:**

  * `3 <= nums.length <= 100`
  * `1 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% || Unordered Map || Beginner friendly Explanation — [`Solution2475_NumberOfUnequalTripletsInArray.java`](./Solution2475_NumberOfUnequalTripletsInArray.java)

#### 📝 Explanation

**Intuition**

1️⃣ We want to count triplets (i,j,k) where nums[i], nums[j], nums[k] are all distinct.
2️⃣ Instead of brute force (O(n^3)), we use frequency counts of each unique number.
3️⃣ For each distinct value:
   - Treat it as the "middle" element of the triplet.
   - Multiply: (count of elements before it) * (its frequency) * (count of elements after it).

4️⃣ This ensures all triplets are distinct because left, current, and right groups are disjoint.
5️⃣ Summing across all unique values gives total valid triplets.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1️⃣ Build a frequency map of all numbers.
2️⃣ Initialize leftTotal = 0.
3️⃣ For each unique number:
   - currentFreq = frequency of this number.
   - rightTotal = total size - currentFreq - leftTotal.
   - Add (leftTotal * currentFreq * rightTotal) to answer.
   - Update leftTotal += currentFreq.

4️⃣ Return the accumulated answer.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n + u) → n for counting, u for iterating unique values.

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(u) → Frequency map storage, where u = number of unique values.

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-unequal-triplets-in-array/solutions/8372870/)_

```java
import java.util.*;

public class Solution2475_NumberOfUnequalTripletsInArray {
    public int unequalTriplets(int[] nums) {
        java.util.Map<Integer, Integer> freq = new java.util.HashMap<>();
        for (int num : nums) freq.put(num, freq.getOrDefault(num, 0) + 1);
        int n = nums.length;
        int leftTotal = 0, totalCountValidTriplets = 0;
        for (int currentFreq : freq.values()) {
            int rightTotal = n - currentFreq - leftTotal;
            totalCountValidTriplets += leftTotal * currentFreq * rightTotal;
            leftTotal += currentFreq;
        }
        return totalCountValidTriplets;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2475_NumberOfUnequalTripletsInArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_2475_number_of_unequal_triplets_in_array/java/Solution2475_NumberOfUnequalTripletsInArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2465 — Number of Distinct Averages

### *Sliding Window & Two Pointers · Array, Hash Table, Two Pointers, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2465** | 🟢 Easy | Array, Hash Table, Two Pointers, Sorting | [`Solution2465_NumberOfDistinctAverages.java`](./Solution2465_NumberOfDistinctAverages.java) | [Open Problem](https://leetcode.com/problems/number-of-distinct-averages/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of **even** length.

As long as `nums` is **not** empty, you must repetitively:

  * Find the minimum number in `nums` and remove it.
  * Find the maximum number in `nums` and remove it.
  * Calculate the average of the two removed numbers.



The **average** of two numbers `a` and `b` is `(a + b) / 2`.

  * For example, the average of `2` and `3` is `(2 + 3) / 2 = 2.5`.



Return _the number of**distinct** averages calculated using the above process_.

**Note** that when there is a tie for a minimum or maximum number, any can be removed.

**Example 1:**
    
    
    **Input:** nums = [4,1,4,0,3,5]
    **Output:** 2
    **Explanation:**
    1. Remove 0 and 5, and the average is (0 + 5) / 2 = 2.5. Now, nums = [4,1,4,3].
    2. Remove 1 and 4. The average is (1 + 4) / 2 = 2.5, and nums = [4,3].
    3. Remove 3 and 4, and the average is (3 + 4) / 2 = 3.5.
    Since there are 2 distinct numbers among 2.5, 2.5, and 3.5, we return 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,100]
    **Output:** 1
    **Explanation:**
    There is only one average to be calculated after removing 1 and 100, so we return 1.
    

**Constraints:**

  * `2 <= nums.length <= 100`
  * `nums.length` is even.
  * `0 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅✅🔥 99% SIMPLEST PROGRAM | JAVA 🔥 Python 🔥 C++ 🔥 | Simplest Program |  O(nlogn) & O(n) — [`Solution2465_NumberOfDistinctAverages.java`](./Solution2465_NumberOfDistinctAverages.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to calculate the number of distinct averages obtained by repeatedly removing the smallest and largest elements from an array until it becomes empty.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Sorting the Array (Arrays.sort(nums))
- Two-Pointer Technique (while (left < right))

    - The left pointer starts at the beginning (0).
    - The right pointer starts at the end (nums.length - 1).
- In each iteration:
    - Compute the average of nums[left] (smallest) and nums[right] (largest).
    - Add the average to the HashSet.
    - Move left forward (left++) to remove the smallest element.
    - Move right backward (right--) to remove the largest element.
    - This process continues until left >= right.

**Complexity**

- Time complexity: **O(n log n)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(n)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-distinct-averages/solutions/6513277/)_

```java
import java.util.*;

public class Solution2465_NumberOfDistinctAverages {
    public int distinctAverages(int[] nums) {
        if(nums.length <= 1) return 0;
        Arrays.sort(nums);
        Set<Double> uniqueAvg = new HashSet<>();

        int left = 0, right = nums.length-1;

        while(left < right) {
            double avg = (nums[left] + nums[right]) / 2.0;
            uniqueAvg.add(avg);
            left++;
            right--;
        }
        return uniqueAvg.size();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2465_NumberOfDistinctAveragesTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2465_number_of_distinct_averages/java/Solution2465_NumberOfDistinctAveragesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

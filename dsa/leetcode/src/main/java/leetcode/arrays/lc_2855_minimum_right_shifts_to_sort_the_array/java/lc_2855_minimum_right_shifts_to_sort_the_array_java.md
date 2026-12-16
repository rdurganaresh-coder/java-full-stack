<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2855 — Minimum Right Shifts to Sort the Array

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2855** | 🟢 Easy | Array | [`Solution2855_MinimumRightShiftsToSortTheArray.java`](./Solution2855_MinimumRightShiftsToSortTheArray.java) | [Open Problem](https://leetcode.com/problems/minimum-right-shifts-to-sort-the-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of length `n` containing **distinct** positive integers. Return _the**minimum** number of **right shifts** required to sort _`nums` _and_`-1` _if this is not possible._

A **right shift** is defined as shifting the element at index `i` to index `(i + 1) % n`, for all indices.

**Example 1:**
    
    
    **Input:** nums = [3,4,5,1,2]
    **Output:** 2
    **Explanation:** 
    After the first right shift, nums = [2,3,4,5,1].
    After the second right shift, nums = [1,2,3,4,5].
    Now nums is sorted; therefore the answer is 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,3,5]
    **Output:** 0
    **Explanation:** nums is already sorted therefore, the answer is 0.

**Example 3:**
    
    
    **Input:** nums = [2,1,4]
    **Output:** -1
    **Explanation:** It's impossible to sort the array using right shifts.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`
  * `nums` contains distinct integers.

---

## ☕ Java Solutions

### 💡 Approach 1: Minimum Right Shifts 100% O(N) — [`Solution2855_MinimumRightShiftsToSortTheArray.java`](./Solution2855_MinimumRightShiftsToSortTheArray.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-right-shifts-to-sort-the-array/solutions/8365225/)_

```java
import java.util.*;

public class Solution2855_MinimumRightShiftsToSortTheArray {
    public int minimumRightShifts(List<Integer> nums) {
        
        int count = 0;

        int idx = -1;

        for(int i = 1; i < nums.size(); i++) {

            if(nums.get(i-1) > nums.get(i)) {
                count++;
                if(idx == -1) idx = i;
            }

            
        }

        if(count > 1) return -1;
        else if(count == 0) return 0;
        else {

            int max = nums.get(idx);
            for(int i = idx; i < nums.size(); i++) max = Math.max(max,nums.get(i));

            if(max > nums.get(0)) return -1;
            else return nums.size()-idx;

        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2855_MinimumRightShiftsToSortTheArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_2855_minimum_right_shifts_to_sort_the_array/java/Solution2855_MinimumRightShiftsToSortTheArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

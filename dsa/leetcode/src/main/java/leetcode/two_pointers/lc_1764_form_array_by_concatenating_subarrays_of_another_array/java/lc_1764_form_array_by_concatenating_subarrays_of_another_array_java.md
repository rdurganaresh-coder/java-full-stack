<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1764 — Form Array by Concatenating Subarrays of Another Array

### *Sliding Window & Two Pointers · Array, Two Pointers, Greedy, String Matching, Knuth–Morris–Pratt Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1764** | 🟡 Medium | Array, Two Pointers, Greedy, String Matching, Knuth–Morris–Pratt Algorithm | [`Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray.java`](./Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray.java) | [Open Problem](https://leetcode.com/problems/form-array-by-concatenating-subarrays-of-another-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `groups` of length `n`. You are also given an integer array `nums`.

You are asked if you can choose `n` **disjoint** subarrays from the array `nums` such that the `i^th` subarray is equal to `groups[i]` (**0-indexed**), and if `i > 0`, the `(i-1)^th` subarray appears **before** the `i^th` subarray in `nums` (i.e. the subarrays must be in the same order as `groups`).

Return `true` _if you can do this task, and_ `false` _otherwise_.

Note that the subarrays are **disjoint** if and only if there is no index `k` such that `nums[k]` belongs to more than one subarray. A subarray is a contiguous sequence of elements within an array.

**Example 1:**
    
    
    **Input:** groups = [[1,-1,-1],[3,-2,0]], nums = [1,-1,0,1,-1,-1,3,-2,0]
    **Output:** true
    **Explanation:** You can choose the 0^th subarray as [1,-1,0,_**1,-1,-1**_ ,3,-2,0] and the 1^st one as [1,-1,0,1,-1,-1,_**3,-2,0**_].
    These subarrays are disjoint as they share no common nums[k] element.
    

**Example 2:**
    
    
    **Input:** groups = [[10,-2],[1,2,3,4]], nums = [1,2,3,4,10,-2]
    **Output:** false
    **Explanation:** Note that choosing the subarrays [_**1,2,3,4**_ ,10,-2] and [1,2,3,4,_**10,-2**_] is incorrect because they are not in the same order as in groups.
    [10,-2] must come before [1,2,3,4].
    

**Example 3:**
    
    
    **Input:** groups = [[1,2,3],[3,4]], nums = [7,7,1,2,3,4,7,7]
    **Output:** false
    **Explanation:** Note that choosing the subarrays [7,7,_**1,2,3**_ ,4,7,7] and [7,7,1,2,_**3,4**_ ,7,7] is invalid because they are not disjoint.
    They share a common elements nums[4] (0-indexed).
    

**Constraints:**

  * `groups.length == n`
  * `1 <= n <= 10^3`
  * `1 <= groups[i].length, sum(groups[i].length) <= 10^3`
  * `1 <= nums.length <= 10^3`
  * `-10^7 <= groups[i][j], nums[k] <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: My java 1ms solution 81% faster — [`Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray.java`](./Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray.java)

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

_Explanation source: [original post](https://leetcode.com/problems/form-array-by-concatenating-subarrays-of-another-array/solutions/8278130/)_

```java
import java.util.*;

public class Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray {
    public boolean canChoose(int[][] groups, int[] nums) {
        int i = 0, j = 0;
        while(i < nums.length && j < groups.length){
            if(check(i, nums, groups[j])){
                i += groups[j].length - 1;
                j++;
            }
            i++;
        }
        return j == groups.length;
    }

    public boolean check(int idx, int[] nums, int[] g){
        if(nums.length - idx < g.length){
            return false;
        }
        for(int i = 0; i < g.length; i++){
            if(g[i] != nums[idx]){
                return false;
            }
            idx++;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArrayTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1764_form_array_by_concatenating_subarrays_of_another_array/java/Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

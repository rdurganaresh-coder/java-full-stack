<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2909 — Minimum Sum of Mountain Triplets II

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2909** | 🟡 Medium | Array, Prefix Sum | [`Solution2909_MinimumSumOfMountainTripletsIi.java`](./Solution2909_MinimumSumOfMountainTripletsIi.java) | [Open Problem](https://leetcode.com/problems/minimum-sum-of-mountain-triplets-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of integers.

A triplet of indices `(i, j, k)` is a **mountain** if:

  * `i < j < k`
  * `nums[i] < nums[j]` and `nums[k] < nums[j]`



Return _the**minimum possible sum** of a mountain triplet of_ `nums`. _If no such triplet exists, return_ `-1`.

**Example 1:**
    
    
    **Input:** nums = [8,6,1,5,3]
    **Output:** 9
    **Explanation:** Triplet (2, 3, 4) is a mountain triplet of sum 9 since: 
    - 2 < 3 < 4
    - nums[2] < nums[3] and nums[4] < nums[3]
    And the sum of this triplet is nums[2] + nums[3] + nums[4] = 9. It can be shown that there are no mountain triplets with a sum of less than 9.
    

**Example 2:**
    
    
    **Input:** nums = [5,4,8,7,10,2]
    **Output:** 13
    **Explanation:** Triplet (1, 3, 5) is a mountain triplet of sum 13 since: 
    - 1 < 3 < 5
    - nums[1] < nums[3] and nums[5] < nums[3]
    And the sum of this triplet is nums[1] + nums[3] + nums[5] = 13. It can be shown that there are no mountain triplets with a sum of less than 13.
    

**Example 3:**
    
    
    **Input:** nums = [6,5,4,3,4,5]
    **Output:** -1
    **Explanation:** It can be shown that there are no mountain triplets in nums.
    

**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple O(n) solution | java — [`Solution2909_MinimumSumOfMountainTripletsIi.java`](./Solution2909_MinimumSumOfMountainTripletsIi.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
-Preprocess the prefix minimum array, prefMin[i] = min(arr[0], arr[1], …, arr[i]) and the suffix minimum array, sufMin[i] = max(arr[i], arr[i + 1], …, arr[i - 1]).
-Start looping from 1 to n-1, middle array
-For each index j, find i and k such that i<j<k and arr[i] < arr[j] && arr[k] < arr[j], using prefMin and sufMin arrays.

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-sum-of-mountain-triplets-ii/solutions/6609827/)_

```java
import java.util.*;

public class Solution2909_MinimumSumOfMountainTripletsIi {
    public int minimumSum(int[] arr) {
        int n = arr.length;
        int minSum = (int) 1e9;

        int prefMin[] = new int[n];
        prefMin[0] = arr[0];

        int sufMin[] = new int[n];
        sufMin[n-1] = arr[n-1];

        for(int i=1; i<n; i++){
            prefMin[i] = Math.min(prefMin[i-1], arr[i]);
        }

        for(int i=n-2; i>=0; i--){
            sufMin[i] = Math.min(sufMin[i+1], arr[i]);
        }

        for(int i=1; i<n-1; i++){
            if(prefMin[i-1] < arr[i] && arr[i] > sufMin[i+1]){
                minSum = Math.min(minSum, prefMin[i-1] + arr[i] + sufMin[i+1]);
            }
        }

        if(minSum == (int) 1e9) return -1;
        return minSum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2909_MinimumSumOfMountainTripletsIiTest.java`](../../../../../../test/java/leetcode/arrays/lc_2909_minimum_sum_of_mountain_triplets_ii/java/Solution2909_MinimumSumOfMountainTripletsIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

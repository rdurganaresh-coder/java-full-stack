<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2908 — Minimum Sum of Mountain Triplets I

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2908** | 🟢 Easy | Array | [`Solution2908_MinimumSumOfMountainTripletsI.java`](./Solution2908_MinimumSumOfMountainTripletsI.java) | [Open Problem](https://leetcode.com/problems/minimum-sum-of-mountain-triplets-i/) |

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

  * `3 <= nums.length <= 50`
  * `1 <= nums[i] <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Most Optimized, Easy & Intuitive Solution || Well-Explained — [`Solution2908_MinimumSumOfMountainTripletsI.java`](./Solution2908_MinimumSumOfMountainTripletsI.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Whenever the problem involves finding running minimum/maximum, think of creating prefix and suffix arrays for storing and retrieval in the main iteration

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Create prefix array that stores minimum element to the left of each index
2. Similarly created suffix array for right side
3. Iterate the input array and assume each element as peak of triplet. Used if condition to check the same, then calculated triplet sum and updated answer

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n): creating prefix and suffix arrays
O(n): final iteration

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n): for prefic and suffix arrays

_Explanation source: [original post](https://leetcode.com/problems/minimum-sum-of-mountain-triplets-i/solutions/6608427/)_

```java
import java.util.*;

public class Solution2908_MinimumSumOfMountainTripletsI {
    public int minimumSum(int[] nums) {
        int n = nums.length;

        int[] prefixMin = new int[n];
        prefixMin[0] = Integer.MAX_VALUE;
        int minElement = nums[0];
        for (int i = 1; i < n; i++) {
            prefixMin[i] = Math.min(nums[i-1], minElement);
            if (prefixMin[i] > nums[i])
                prefixMin[i] = Integer.MAX_VALUE;
            
            minElement = Math.min(nums[i], minElement);
        }

        int[] suffixMin = new int[n];
        suffixMin[n - 1] = Integer.MAX_VALUE;
        minElement = nums[n-1];
        for (int i = n - 2; i >= 0; --i) {
            suffixMin[i] = Math.min(nums[i+1], minElement);
            if (suffixMin[i] > nums[i])
                suffixMin[i] = Integer.MAX_VALUE;
            
            minElement = Math.min(nums[i], minElement);
        }

        int ans = Integer.MAX_VALUE;
        for (int j = 1; j < n - 1; j++) {
            // nums[i] = prefixMin[j], nums[k] = suffixMin[j]

            // checking if nums[j] is peak of mountain triplet
            if (prefixMin[j] < nums[j] && nums[j] > suffixMin[j]) {
                int tripletSum = prefixMin[j] + nums[j] + suffixMin[j];
                ans = Math.min(ans, tripletSum);
            }           
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2908_MinimumSumOfMountainTripletsITest.java`](../../../../../../test/java/leetcode/arrays/lc_2908_minimum_sum_of_mountain_triplets_i/java/Solution2908_MinimumSumOfMountainTripletsITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

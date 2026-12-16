<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2915 — Length of the Longest Subsequence That Sums to Target

### *Dynamic Programming · Array, Dynamic Programming, Knapsack Problem, 0-1 Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2915** | 🟡 Medium | Array, Dynamic Programming, Knapsack Problem, 0-1 Knapsack | [`Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget.java`](./Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget.java) | [Open Problem](https://leetcode.com/problems/length-of-the-longest-subsequence-that-sums-to-target/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of integers `nums`, and an integer `target`.

Return _the**length of the longest subsequence** of_ `nums` _that sums up to_ `target`. _If no such subsequence exists, return_ `-1`.

A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5], target = 9
    **Output:** 3
    **Explanation:** There are 3 subsequences with a sum equal to 9: [4,5], [1,3,5], and [2,3,4]. The longest subsequences are [1,3,5], and [2,3,4]. Hence, the answer is 3.
    

**Example 2:**
    
    
    **Input:** nums = [4,1,3,2,1,5], target = 7
    **Output:** 4
    **Explanation:** There are 5 subsequences with a sum equal to 7: [4,3], [4,1,2], [4,2,1], [1,1,5], and [1,3,2,1]. The longest subsequence is [1,3,2,1]. Hence, the answer is 4.
    

**Example 3:**
    
    
    **Input:** nums = [1,1,5,4,5], target = 3
    **Output:** -1
    **Explanation:** It can be shown that nums has no subsequence that sums up to 3.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`
  * `1 <= target <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: java - dp memoization — [`Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget.java`](./Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget.java)

#### 📝 Explanation

**Intuition**

Dynamic programming

**Approach**

memoization

_Explanation source: [original post](https://leetcode.com/problems/length-of-the-longest-subsequence-that-sums-to-target/solutions/6795646/)_

```java
import java.util.*;

public class Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget {
    public int subsequence(int i, List<Integer> nums, int target, int[][] dp){
        if(target==0) return 0;
        if(target<0 || i>=nums.size()) return Integer.MIN_VALUE;
        if(dp[i][target]!=-1) return dp[i][target];
        int skip = subsequence(i+1,nums,target,dp);
        int take = 1 + subsequence(i+1,nums,target-nums.get(i),dp);
        return dp[i][target] = Math.max(skip,take);
    }
    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        int[][] dp = new int[nums.size()+1][target+1];
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++) dp[i][j] = -1;
        }
        int ans = subsequence(0,nums,target,dp);
        if(ans<=0) return -1;
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2915_LengthOfTheLongestSubsequenceThatSumsToTargetTest.java`](../../../../../../test/java/leetcode/dp/lc_2915_length_of_the_longest_subsequence_that_sums_to_target/java/Solution2915_LengthOfTheLongestSubsequenceThatSumsToTargetTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

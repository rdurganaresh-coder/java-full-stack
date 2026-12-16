<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #334 — Increasing Triplet Subsequence

### *Arrays, Hashing & Greedy · Array, Greedy, Longest Increasing Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#334** | 🟡 Medium | Array, Greedy, Longest Increasing Subsequence | [`Solution0334_IncreasingTripletSubsequence.java`](./Solution0334_IncreasingTripletSubsequence.java) | [Open Problem](https://leetcode.com/problems/increasing-triplet-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

Return `true` _if there exists a triple of indices_`(i, j, k)`_such that_`i < j < k` _and_`nums[i] < nums[j] < nums[k]`. If no such indices exists, return `false`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** true
    **Explanation:** Any triplet where i < j < k is valid.
    

**Example 2:**
    
    
    **Input:** nums = [5,4,3,2,1]
    **Output:** false
    **Explanation:** No triplet exists.
    

**Example 3:**
    
    
    **Input:** nums = [2,1,5,0,4,6]
    **Output:** true
    **Explanation:** One of the valid triplet is (1, 4, 5), because nums[1] == 1 < nums[4] == 4 < nums[5] == 6.
    

**Constraints:**

  * `1 <= nums.length <= 5 * 10^5`
  * `-2^31 <= nums[i] <= 2^31 - 1`



**Follow up:** Could you implement a solution that runs in `O(n)` time complexity and `O(1)` space complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Beats 100% | |  Easy to understand ✅ — [`Solution0334_IncreasingTripletSubsequence.java`](./Solution0334_IncreasingTripletSubsequence.java)

#### 📝 Explanation

***Beats 100%***

---

<!-- Describe your first thoughts on how to solve this problem. -->

---

**Please do upvote**

_Explanation source: [original post](https://leetcode.com/problems/increasing-triplet-subsequence/solutions/6248284/)_

```java
import java.util.*;

public class Solution0334_IncreasingTripletSubsequence {
    public boolean increasingTriplet(int[] nums) {
        int first = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int n : nums) {
            if (n <= first) {
                first = n;
            } else if (n <= second) {
                second = n;
            } else {
                return true;
            }
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0334_IncreasingTripletSubsequenceTest.java`](../../../../../../test/java/leetcode/arrays/lc_0334_increasing_triplet_subsequence/java/Solution0334_IncreasingTripletSubsequenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

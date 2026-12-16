<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #674 — Longest Continuous Increasing Subsequence

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#674** | 🟢 Easy | Array | [`Solution0674_LongestContinuousIncreasingSubsequence_Approach1.java`](./Solution0674_LongestContinuousIncreasingSubsequence_Approach1.java) · [`Solution0674_LongestContinuousIncreasingSubsequence_Approach2.java`](./Solution0674_LongestContinuousIncreasingSubsequence_Approach2.java) · [`Solution0674_LongestContinuousIncreasingSubsequence_Approach3.java`](./Solution0674_LongestContinuousIncreasingSubsequence_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-continuous-increasing-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an unsorted array of integers `nums`, return _the length of the longest**continuous increasing subsequence** (i.e. subarray)_. The subsequence must be **strictly** increasing.

A **continuous increasing subsequence** is defined by two indices `l` and `r` (`l < r`) such that it is `[nums[l], nums[l + 1], ..., nums[r - 1], nums[r]]` and for each `l <= i < r`, `nums[i] < nums[i + 1]`.

**Example 1:**
    
    
    **Input:** nums = [1,3,5,4,7]
    **Output:** 3
    **Explanation:** The longest continuous increasing subsequence is [1,3,5] with length 3.
    Even though [1,3,5,7] is an increasing subsequence, it is not continuous as elements 5 and 7 are separated by element
    4.
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2,2,2]
    **Output:** 1
    **Explanation:** The longest continuous increasing subsequence is [2] with length 1. Note that it must be strictly
    increasing.
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0674_LongestContinuousIncreasingSubsequence_Approach1.java`](./Solution0674_LongestContinuousIncreasingSubsequence_Approach1.java)

```java
import java.util.*;

public class Solution0674_LongestContinuousIncreasingSubsequence_Approach1 {
    public int findLengthOfLCIS(int[] nums) {
        int ans = 0, anchor = 0;
        for (int i = 0; i < nums.length; ++i) {
            if (i > 0 && nums[i-1] >= nums[i]) anchor = i;
            ans = Math.max(ans, i - anchor + 1);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Beats 100% of Java Users — [`Solution0674_LongestContinuousIncreasingSubsequence_Approach2.java`](./Solution0674_LongestContinuousIncreasingSubsequence_Approach2.java)

#### 📝 Explanation

**BEST AND EASIEST SOLUTION**

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-continuous-increasing-subsequence/solutions/7570155/)_

```java
import java.util.*;

public class Solution0674_LongestContinuousIncreasingSubsequence_Approach2 {
    public int findLengthOfLCIS(int[] nums) {
      int n=nums.length;
        if(n == 1)
            return 1;
        int count = 0;int c=1;
        for (int i = 1; i < n; i++) {

            if (nums[i] > nums[i-1] ) {
                c++;
            }
            else{
                c=1;
            }
            if (c > count) {
                count = c;
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: Beats 100 % || Easy solution || Java — [`Solution0674_LongestContinuousIncreasingSubsequence_Approach3.java`](./Solution0674_LongestContinuousIncreasingSubsequence_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/longest-continuous-increasing-subsequence/solutions/6469337/)_

```java
import java.util.*;

public class Solution0674_LongestContinuousIncreasingSubsequence_Approach3 {
    public int findLengthOfLCIS(int[] nums) {
        if(nums.length==1) {
            return 1;
        }
        int count=1;
        int max=1;
        for(int i=0;i<nums.length-1;i++) {
            if(nums[i]<nums[i+1]) {
                count++;
            } else {
                max=Math.max(count,max);
                count=1;
            }
        }
        max=Math.max(count,max);
        return max;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0674_LongestContinuousIncreasingSubsequence_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0674_longest_continuous_increasing_subsequence/java/Solution0674_LongestContinuousIncreasingSubsequence_Approach1Test.java)
- [`Solution0674_LongestContinuousIncreasingSubsequence_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0674_longest_continuous_increasing_subsequence/java/Solution0674_LongestContinuousIncreasingSubsequence_Approach2Test.java)
- [`Solution0674_LongestContinuousIncreasingSubsequence_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0674_longest_continuous_increasing_subsequence/java/Solution0674_LongestContinuousIncreasingSubsequence_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2750 — Ways to Split Array Into Good Subarrays

### *Dynamic Programming · Array, Math, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2750** | 🟡 Medium | Array, Math, Dynamic Programming | [`Solution2750_WaysToSplitArrayIntoGoodSubarrays.java`](./Solution2750_WaysToSplitArrayIntoGoodSubarrays.java) | [Open Problem](https://leetcode.com/problems/ways-to-split-array-into-good-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary array `nums`.

A subarray of an array is **good** if it contains **exactly** **one** element with the value `1`.

Return _an integer denoting the number of ways to split the array_`nums` _into**good** subarrays_. As the number may be too large, return it **modulo** `10^9 + 7`.

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [0,1,0,0,1]
    **Output:** 3
    **Explanation:** There are 3 ways to split nums into good subarrays:
    - [0,1] [0,0,1]
    - [0,1,0] [0,1]
    - [0,1,0,0] [1]
    

**Example 2:**
    
    
    **Input:** nums = [0,1,0]
    **Output:** 1
    **Explanation:** There is 1 way to split nums into good subarrays:
    - [0,1,0]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution2750_WaysToSplitArrayIntoGoodSubarrays.java`](./Solution2750_WaysToSplitArrayIntoGoodSubarrays.java)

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

_Explanation source: [original post](https://leetcode.com/problems/ways-to-split-array-into-good-subarrays/solutions/8436046/)_

```java
import java.util.*;

public class Solution2750_WaysToSplitArrayIntoGoodSubarrays {
    int mod = 1000000007;
    public int numberOfGoodSubarraySplits(int[] nums) {
        int n = nums.length;
        int count=0;
        for(int i=0;i<n;i++)
            {
                if(nums[i]==1)count++;
            }
        if(count==1 || count==0)return count;
        int idx1=0,idx2=0;
        for(int i=0;i<n;i++)
            {
                if(nums[i]==1)
                {
                    idx1=i;
                    break;
                }
            }
        for(int i=n-1;i>=0;i--)
            {
                if(nums[i]==1)
                {
                    idx2=i;
                    break;
                }
            }
            long ans=1;
            int zeroes=0;
        for(int i=idx1+1;i<=idx2;i++)
        {
            if(nums[i]==0)zeroes++;
            else
            {
                ans = (ans*(zeroes+1))%mod;
                zeroes=0;
            }
        }
        return (int)ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2750_WaysToSplitArrayIntoGoodSubarraysTest.java`](../../../../../../test/java/leetcode/dp/lc_2750_ways_to_split_array_into_good_subarrays/java/Solution2750_WaysToSplitArrayIntoGoodSubarraysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

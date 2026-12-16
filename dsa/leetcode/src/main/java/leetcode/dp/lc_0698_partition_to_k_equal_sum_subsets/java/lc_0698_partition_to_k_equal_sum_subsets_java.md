<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #698 — Partition to K Equal Sum Subsets

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Bit Manipulation, Memoization, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#698** | 🟡 Medium | Array, Dynamic Programming, Backtracking, Bit Manipulation, Memoization, Bitmask | [`Solution0698_PartitionToKEqualSumSubsets.java`](./Solution0698_PartitionToKEqualSumSubsets.java) | [Open Problem](https://leetcode.com/problems/partition-to-k-equal-sum-subsets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return `true` if it is possible to divide this array into `k` non-empty subsets whose sums are all equal.

**Example 1:**
    
    
    **Input:** nums = [4,3,2,3,5,2,1], k = 4
    **Output:** true
    **Explanation:** It is possible to divide it into 4 subsets (5), (1, 4), (2,3), (2,3) with equal sums.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4], k = 3
    **Output:** false
    

**Constraints:**

  * `1 <= k <= nums.length <= 16`
  * `1 <= nums[i] <= 10^4`
  * The frequency of each element is in the range `[1, 4]`.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0698_PartitionToKEqualSumSubsets.java`](./Solution0698_PartitionToKEqualSumSubsets.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

* Every action explained
* Time taken: 1ms
* 97%+ faster

_Explanation source: [original post](https://leetcode.com/problems/partition-to-k-equal-sum-subsets/solutions/1772704/)_

```java
import java.util.*;

public class Solution0698_PartitionToKEqualSumSubsets {
    int target;
  
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for(int n : nums){
            sum += n;
        }
        if(sum%k != 0)
            return false;
        
        target = sum / k;
        boolean[] used = new boolean[nums.length];
        return backtrack(nums, 0, k, 0, used);
    }

    private boolean backtrack(int[] nums, int i, int k, int subsetSum, boolean[] used){
        if(k == 0)
            return true;
        if(subsetSum == target)
            return backtrack(nums, 0, k-1, 0, used);

        for(int j = i; j < nums.length; j++){
            if(j > 0 && !used[j-1] && nums[j] == nums[j-1])
                continue;
            if(used[j] || subsetSum + nums[j] > target)
                continue;
            
            used[j] = true;
            if(backtrack(nums, j+1, k, subsetSum + nums[j], used))
                return true;

            used[j] = false;        
        }
        return false;        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0698_PartitionToKEqualSumSubsetsTest.java`](../../../../../../test/java/leetcode/dp/lc_0698_partition_to_k_equal_sum_subsets/java/Solution0698_PartitionToKEqualSumSubsetsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

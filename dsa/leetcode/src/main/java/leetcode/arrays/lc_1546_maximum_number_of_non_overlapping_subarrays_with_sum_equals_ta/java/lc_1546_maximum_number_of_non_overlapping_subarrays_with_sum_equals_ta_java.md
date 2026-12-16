<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1546 — Maximum Number of Non-Overlapping Subarrays With Sum Equals Target

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1546** | 🟡 Medium | Array, Hash Table, Greedy, Prefix Sum | [`Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach1.java`](./Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach1.java) · [`Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach2.java`](./Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-non-overlapping-subarrays-with-sum-equals-target/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` and an integer `target`, return _the maximum number of**non-empty** **non-overlapping** subarrays such that the sum of values in each subarray is equal to_ `target`.

**Example 1:**
    
    
    **Input:** nums = [1,1,1,1,1], target = 2
    **Output:** 2
    **Explanation:** There are 2 non-overlapping subarrays [**1,1** ,1,**1,1**] with sum equals to target(2).
    

**Example 2:**
    
    
    **Input:** nums = [-1,3,5,1,4,2,-9], target = 6
    **Output:** 2
    **Explanation:** There are 3 subarrays with sum equal to 6.
    ([5,1], [4,2], [3,5,1,4,2,-9]) but only the first 2 are non-overlapping.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`
  * `0 <= target <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Very Easy prefix sum + Hashmap solution !! — [`Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach1.java`](./Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-non-overlapping-subarrays-with-sum-equals-target/solutions/7715763/)_

```java
import java.util.*;

public class Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach1 {
    public int maxNonOverlapping(int[] nums, int target) {
        int res =0;
        int r = -2;
        int sum = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
            sum += nums[i];
            if(map.containsKey(sum-target) && r<=map.get(sum-target)){
                res++;
                r = i;
            }
            map.put(sum,i);
        }
        return res;
    }
}
```

### 💡 Approach 2: Variation of Subarray sum equal to Target (Optimized O(n)) — [`Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach2.java`](./Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach2.java)

#### 📝 Explanation

**Intuition**

Variation of Subarray sum equals to target

We want to find the maximum number of non-overlapping subarrays whose sum equals target.
A brute force approach checking all subarrays would be too slow. Instead, we use the prefix sum technique:

If at index i, the current sum is currSum
And previously we saw a prefix sum currSum - target
Then the subarray between those indices has sum = target

To ensure non-overlapping, we maintain a boundary (lastIndex) so that the next subarray must start after the previous one ends.

**Approach**

Use a HashMap to store
Initialize: h.put(0, -1) → handles subarrays starting from index 0
lastIndex = -2/-1 to avoid overlap

**Complexity**

- Time complexity: O(n) - single Pass

- Space complexity: O(n) - Single Pass

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-non-overlapping-subarrays-with-sum-equals-target/solutions/8335646/)_

```java
import java.util.*;

public class Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach2 {
    public int maxNonOverlapping(int[] nums, int target) {
        HashMap<Integer, Integer> h = new HashMap();
        h.put(0, -1);

        int res = 0;
        int currSum = 0;
        int lastIndex = -2;
        for(int i = 0; i < nums.length; i++) {
            currSum += nums[i];
             
            if(h.containsKey(currSum-target) && h.get(currSum-target) >= lastIndex) {
               
                res++;
                lastIndex = i;
               
            } 
            h.put(currSum, i);   
        }
        return res; 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1546_maximum_number_of_non_overlapping_subarrays_with_sum_equals_ta/java/Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach1Test.java)
- [`Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1546_maximum_number_of_non_overlapping_subarrays_with_sum_equals_ta/java/Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

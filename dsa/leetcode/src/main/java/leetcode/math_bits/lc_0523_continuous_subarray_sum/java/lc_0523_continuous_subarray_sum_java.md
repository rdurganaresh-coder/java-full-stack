<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #523 — Continuous Subarray Sum

### *Bit Manipulation & Math · Array, Hash Table, Math, Prefix Sum, Pigeonhole Principle*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#523** | 🟡 Medium | Array, Hash Table, Math, Prefix Sum, Pigeonhole Principle | [`Solution0523_ContinuousSubarraySum_Approach1.java`](./Solution0523_ContinuousSubarraySum_Approach1.java) · [`Solution0523_ContinuousSubarraySum_Approach2.java`](./Solution0523_ContinuousSubarraySum_Approach2.java) | [Open Problem](https://leetcode.com/problems/continuous-subarray-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array nums and an integer k, return `true` _if_`nums` _has a**good subarray** or _`false` _otherwise_.

A **good subarray** is a subarray where:

  * its length is **at least two** , and
  * the sum of the elements of the subarray is a multiple of `k`.



**Note** that:

  * A **subarray** is a contiguous part of the array.
  * An integer `x` is a multiple of `k` if there exists an integer `n` such that `x = n * k`. `0` is **always** a multiple of `k`.



**Example 1:**
    
    
    **Input:** nums = [23,_2,4_ ,6,7], k = 6
    **Output:** true
    **Explanation:** [2, 4] is a continuous subarray of size 2 whose elements sum up to 6.
    

**Example 2:**
    
    
    **Input:** nums = [_23,2,6,4,7_], k = 6
    **Output:** true
    **Explanation:** [23, 2, 6, 4, 7] is an continuous subarray of size 5 whose elements sum up to 42.
    42 is a multiple of 6 because 42 = 7 * 6 and 7 is an integer.
    

**Example 3:**
    
    
    **Input:** nums = [23,2,6,4,7], k = 13
    **Output:** false
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`
  * `0 <= sum(nums[i]) <= 2^31 - 1`
  * `1 <= k <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0523_ContinuousSubarraySum_Approach1.java`](./Solution0523_ContinuousSubarraySum_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

To be honest, I was quite confused when I first saw the most voted answers and struggled a long time to understand why we should have the line `map.put(0, -1);` after initializing our hash map to store `sum % k` and the current index in the input array as key-value pairs.

But thanks to this great post (the solution for #437 Path Sum III: https://leetcode.com/problems/path-sum-iii/solution/), which explains thoroughly how prefix sum works, I came up with this version which corresponds with the "two cases" discussed in that very post. The only difference is that instead of storing the prefix sum at each index into hash map, we are storing the prefix sum **mod by k**, and we have one restriction that the subarray size should be greater than 1.

So similarly, our code now looks like this:

* Things we need to do

* Case 1: We find that prefix sum mod by k equals 0, which is what we want. If the size > 1 restriction is also satisfied, return true directly.

* Case 2: We check whether prefix sum mod by k is already in our hash set. If it is, and the size > 1 restriction is also satisfied, return true.

* The whole code:

* Time complexity = O(n) for traversing n elements in input array
* Space complexity = O(n) for hash map storage

_Explanation source: [original post](https://leetcode.com/problems/continuous-subarray-sum/solutions/1405425/)_

```java
import java.util.*;

import java.util.HashMap;

public class Solution0523_ContinuousSubarraySum_Approach1 {

    public boolean checkSubarraySum(int[] nums, int k) {
        int prefixMod = 0;
        HashMap<Integer, Integer> modSeen = new HashMap<>();
        modSeen.put(0, -1);

        for (int i = 0; i < nums.length; i++) {
            prefixMod = (prefixMod + nums[i]) % k;

            if (modSeen.containsKey(prefixMod)) {
                // ensures that the size of subarray is at least 2
                if (i - modSeen.get(prefixMod) > 1) {
                    return true;
                }
            } else {
                // mark the value of prefixMod with the current index.
                modSeen.put(prefixMod, i);
            }
        }

        return false;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0523_ContinuousSubarraySum_Approach2.java`](./Solution0523_ContinuousSubarraySum_Approach2.java)

```java
import java.util.*;

//We are basically storing sum%k and storing it in the hashmap and checking it.
//Math logic is that the overall sum will get cancelled out because of modulo

public class Solution0523_ContinuousSubarraySum_Approach2 {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int sum = 0;
        for (int i = 0; i<nums.length; i++) {
            sum += nums[i];
            int rem = sum%k;
            if (map.containsKey(rem)) 
                if (i - map.get(rem)>=2) 
                    return true;
            if (!map.containsKey(rem)) 
                map.put(rem, i);
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0523_ContinuousSubarraySum_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0523_continuous_subarray_sum/java/Solution0523_ContinuousSubarraySum_Approach1Test.java)
- [`Solution0523_ContinuousSubarraySum_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0523_continuous_subarray_sum/java/Solution0523_ContinuousSubarraySum_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

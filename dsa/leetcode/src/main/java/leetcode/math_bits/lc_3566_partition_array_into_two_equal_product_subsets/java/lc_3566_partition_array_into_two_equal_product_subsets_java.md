<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3566 — Partition Array into Two Equal Product Subsets

### *Bit Manipulation & Math · Array, Bit Manipulation, Recursion, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3566** | 🟡 Medium | Array, Bit Manipulation, Recursion, Enumeration | [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1.java`](./Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1.java) · [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach2.java`](./Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach2.java) · [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3.java`](./Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3.java) | [Open Problem](https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` containing **distinct** positive integers and an integer `target`.

Determine if you can partition `nums` into two **non-empty** **disjoint** **subsets** , with each element belonging to **exactly one** subset, such that the product of the elements in each subset is equal to `target`.

Return `true` if such a partition exists and `false` otherwise.

A **subset** of an array is a selection of elements of the array. 

**Example 1:**

**Input:** nums = [3,1,6,8,4], target = 24

**Output:** true

**Explanation:** The subsets `[3, 8]` and `[1, 6, 4]` each have a product of 24. Hence, the output is true.

**Example 2:**

**Input:** nums = [2,5,3,7], target = 15

**Output:** false

**Explanation:** There is no way to partition `nums` into two non-empty disjoint subsets such that both subsets have a product of 15. Hence, the output is false.

**Constraints:**

  * `3 <= nums.length <= 12`
  * `1 <= target <= 10^15`
  * `1 <= nums[i] <= 100`
  * All elements of `nums` are **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: Using Bitmask [C++/Python/Java] — [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1.java`](./Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1.java)

#### 📝 Explanation

**🚀 Approach**

- We use bitmask here as the constraints are low to go through all possible splits into two subsets.
- The two subsets maintained are stored in `sub`.
- We use a for loop and if the
    - `ith` bit of mask is `0` put it in the first subset else put it in the second subset.
---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/solutions/6801507/)_

```java
import java.util.*;

import java.math.BigInteger;
public class Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1 {
    public boolean checkEqualPartitions(int[] nums, long target) {
        int n = nums.length;
        BigInteger T = BigInteger.valueOf(target);
        for (int mask = 1; mask <= (1 << n) - 1; mask++) {
            BigInteger[] a = { BigInteger.ONE, BigInteger.ONE };
            for (int i = 0; i < n; i++) {
                int idx = ((mask >> i) & 1) == 1 ? 1 : 0;
                a[idx] = a[idx].multiply(BigInteger.valueOf(nums[i]));
            }
            if (a[0].equals(T) && a[0].equals(a[1]))
                return true;
        }
        return false;
    }
}
```

### 💡 Approach 2: Cheating two pass solution. O(1) For Space — [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach2.java`](./Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach2.java)

#### 📝 Explanation

*This solution is just for contest environment not for learning as it actually utilized some incomplete test loopholes at the time of contest. I would recommend using other solutions like Backtracking.

**Intuition**

Check if target mod anything is not 0 and return false. The overall product must be target * target so just return false if it is not.
**Approach**

two for loops. One for the mod checking and the other is for getting the overall product of all elements.

**Complexity**

- Time complexity:
O(N)
- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/solutions/6800273/)_

```java
import java.util.*;

public class Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach2 {
    public boolean checkEqualPartitions(int[] nums, long target) {
        long curr = target;
        for(int i = 0; i < nums.length; i++){
            if(target % (long)nums[i] != 0){
                return false;
            }
        }
        
        long pro = 1;
        for(long n : nums){
            pro *= n;
        }
        
        if(pro != target*target){
            return false;
        }

        return true;
        
    }
}
```

### 💡 Approach 3: Brute Force  : O(2^N) — [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3.java`](./Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(2^N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/solutions/6800254/)_

```java
import java.util.*;

public class Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3 {
    boolean solve(int[] nums,int i,long p1,long p2,long target){
        if(i == nums.length) return p1 == target && p2 == target;
        //add the current element to set1
        boolean a = solve(nums,i+1,p1*nums[i],p2,target);
        //add the current element to set 2
        boolean b = solve(nums,i+1,p1,p2*nums[i],target);
        return a | b;
    }
    public boolean checkEqualPartitions(int[] nums, long target) {
        return solve(nums,0,1,1,target);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3566_partition_array_into_two_equal_product_subsets/java/Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1Test.java)
- [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3566_partition_array_into_two_equal_product_subsets/java/Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach2Test.java)
- [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3566_partition_array_into_two_equal_product_subsets/java/Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

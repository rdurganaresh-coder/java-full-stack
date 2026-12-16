<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1829 — Maximum XOR for Each Query

### *Bit Manipulation & Math · Array, Bit Manipulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1829** | 🟡 Medium | Array, Bit Manipulation, Prefix Sum | [`Solution1829_MaximumXorForEachQuery_Approach1.java`](./Solution1829_MaximumXorForEachQuery_Approach1.java) · [`Solution1829_MaximumXorForEachQuery_Approach2.java`](./Solution1829_MaximumXorForEachQuery_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-xor-for-each-query/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **sorted** array `nums` of `n` non-negative integers and an integer `maximumBit`. You want to perform the following query `n` **times** :

  1. Find a non-negative integer `k < 2^maximumBit` such that `nums[0] XOR nums[1] XOR ... XOR nums[nums.length-1] XOR k` is **maximized**. `k` is the answer to the `i^th` query.
  2. Remove the **last** element from the current array `nums`.



Return _an array_ `answer` _, where_`answer[i]`_is the answer to the_`i^th` _query_.

**Example 1:**
    
    
    **Input:** nums = [0,1,1,3], maximumBit = 2
    **Output:** [0,3,2,3]
    **Explanation** : The queries are answered as follows:
    1^st query: nums = [0,1,1,3], k = 0 since 0 XOR 1 XOR 1 XOR 3 XOR 0 = 3.
    2^nd query: nums = [0,1,1], k = 3 since 0 XOR 1 XOR 1 XOR 3 = 3.
    3^rd query: nums = [0,1], k = 2 since 0 XOR 1 XOR 2 = 3.
    4^th query: nums = [0], k = 3 since 0 XOR 3 = 3.
    

**Example 2:**
    
    
    **Input:** nums = [2,3,4,7], maximumBit = 3
    **Output:** [5,2,6,5]
    **Explanation** : The queries are answered as follows:
    1^st query: nums = [2,3,4,7], k = 5 since 2 XOR 3 XOR 4 XOR 7 XOR 5 = 7.
    2^nd query: nums = [2,3,4], k = 2 since 2 XOR 3 XOR 4 XOR 2 = 7.
    3^rd query: nums = [2,3], k = 6 since 2 XOR 3 XOR 6 = 7.
    4^th query: nums = [2], k = 5 since 2 XOR 5 = 7.
    

**Example 3:**
    
    
    **Input:** nums = [0,1,2,2,5,7], maximumBit = 3
    **Output:** [4,3,6,4,6,7]
    

**Constraints:**

  * `nums.length == n`
  * `1 <= n <= 10^5`
  * `1 <= maximumBit <= 20`
  * `0 <= nums[i] < 2^maximumBit`
  * `nums`​​​ is sorted in **ascending** order.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1829_MaximumXorForEachQuery_Approach1.java`](./Solution1829_MaximumXorForEachQuery_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

1) Understanding the Goal:

- We are given a sorted array nums and an integer maximumBit.
- We need to find an integer k less than 2^maximumBit such that nums[0] XOR nums[1] XOR ... XOR nums[nums.length-1] XOR k is maximized for each query.
- After each query, we remove the last element of nums and repeat the process on the remaining array.
2) Maximizing XOR:

- To maximize XOR, we need to find a k that when XORed with the cumulative XOR of the array (xor_all) gives the largest possible result.
- The largest value that can be formed with maximumBit bits is 2^maximumBit - 1. This number has all bits set to 1 up to maximumBit (e.g., for maximumBit = 3, the number is 111 in binary or 7 in decimal).
- Thus, to maximize the XOR with xor_all, we can choose k to be xor_all XOR maxXor, where maxXor = 2^maximumBit - 1.
3) Reversing from the End:

- We\u2019re asked to start from the entire array and progressively "remove" the last element for each query.
- For each query, we adjust xor_all by XORing out the last element in the current nums array, giving us an updated cumulative XOR for the remaining array.

**Approach**

1) Initialize Cumulative XOR and Maximum XOR Mask:

- First, compute the cumulative XOR of all elements in nums (xor_all). This gives us the XOR of the full array.
- Calculate maxXor = 2^maximumBit - 1, which will be used to find k in each query.
2) Compute Each Answer Iteratively:

- For each query, find k by computing xor_all XOR maxXor, which maximizes the XOR value for the current cumulative XOR.
- Append this result to ans.
- Update xor_all by XORing out the last element of the current nums, effectively removing it from consideration for the next query.
3) Return the Result in Reverse Order:

- Since we processed the array from end to beginning, ans will contain the answers in reverse order, so we return it as-is.

**Complexity**

- Time complexity:
O(n) -> to traverse the array

- Space complexity:
O(1) but  O(n) if we consider space used for answer.

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-for-each-query/solutions/6021142/)_

```java
import java.util.*;

public class Solution1829_MaximumXorForEachQuery_Approach1 {

    public int[] getMaximumXor(int[] nums, int maximumBit) {
        int[] prefixXOR = new int[nums.length];
        prefixXOR[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            prefixXOR[i] = prefixXOR[i - 1] ^ nums[i];
        }
        int[] ans = new int[nums.length];

        int mask = (1 << maximumBit) - 1;

        for (int i = 0; i < nums.length; i++) {
            // find k to maximize value
            int currentXOR = prefixXOR[prefixXOR.length - 1 - i];
            ans[i] = currentXOR ^ mask;
        }

        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1829_MaximumXorForEachQuery_Approach2.java`](./Solution1829_MaximumXorForEachQuery_Approach2.java)

```java
import java.util.*;

public class Solution1829_MaximumXorForEachQuery_Approach2 {

    public int[] getMaximumXor(int[] nums, int maximumBit) {
        int xorProduct = 0;
        for (int i = 0; i < nums.length; i++) {
            xorProduct = xorProduct ^ nums[i];
        }
        int[] ans = new int[nums.length];

        int mask = (1 << maximumBit) - 1;

        for (int i = 0; i < nums.length; i++) {
            ans[i] = xorProduct ^ mask;
            // remove last element
            xorProduct = xorProduct ^ nums[nums.length - 1 - i];
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1829_MaximumXorForEachQuery_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1829_maximum_xor_for_each_query/java/Solution1829_MaximumXorForEachQuery_Approach1Test.java)
- [`Solution1829_MaximumXorForEachQuery_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1829_maximum_xor_for_each_query/java/Solution1829_MaximumXorForEachQuery_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

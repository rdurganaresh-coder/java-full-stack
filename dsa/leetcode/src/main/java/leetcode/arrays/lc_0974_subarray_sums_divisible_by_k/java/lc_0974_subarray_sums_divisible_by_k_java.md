<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #974 — Subarray Sums Divisible by K

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#974** | 🟡 Medium | Array, Hash Table, Prefix Sum | [`Solution0974_SubarraySumsDivisibleByK_Approach1.java`](./Solution0974_SubarraySumsDivisibleByK_Approach1.java) · [`Solution0974_SubarraySumsDivisibleByK_Approach2.java`](./Solution0974_SubarraySumsDivisibleByK_Approach2.java) | [Open Problem](https://leetcode.com/problems/subarray-sums-divisible-by-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return _the number of non-empty**subarrays** that have a sum divisible by _`k`.

A **subarray** is a **contiguous** part of an array.

**Example 1:**
    
    
    **Input:** nums = [4,5,0,-2,-3,1], k = 5
    **Output:** 7
    **Explanation:** There are 7 subarrays with a sum divisible by k = 5:
    [4, 5, 0, -2, -3, 1], [5], [5, 0], [5, 0, -2, -3], [0], [0, -2, -3], [-2, -3]
    

**Example 2:**
    
    
    **Input:** nums = [5], k = 9
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 3 * 10^4`
  * `-10^4 <= nums[i] <= 10^4`
  * `2 <= k <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0974_SubarraySumsDivisibleByK_Approach1.java`](./Solution0974_SubarraySumsDivisibleByK_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share solution to this question with detailed explanation**

**\uD83C\uDFAFProblem Explaination**

Given an array of integers `nums` and an integer `k`, your task is to count the number of subarrays whose sum is divisible by `k`.

**\uD83D\uDCE5Input**

- `nums`: A list of integers.
- `k`: An integer.

**\uD83D\uDCE4Output**

- An integer representing the number of subarrays in `nums` whose sum is divisible by `k`.

**1\uFE0F\u20E3Brute Force Approach(TLE\u274C)**

The brute force approach involves checking all possible subarrays and counting those whose sums are divisible by \\( k \\).
**\u269B\uFE0FImplementation Steps**

- Start from every index in the array.
- For each starting index, look at every possible ending index.
- Calculate the sum of the subarray from the starting index to the ending index.
- Check if that sum is divisible by \uD835\uDC58.
**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBBCode(TLE\u274C)**

**2\uFE0F\u20E3 Prefix Sum with Hash Map**

In the brute force method, we check every possible subarray in an array to see if their sums are divisible by \uD835\uDC58. This means for every starting point in the array, you calculate the sum of subarrays that start there, one by one. This leads to a lot of repeated work because you keep summing up the same numbers multiple times. The prefix sum approach helps you avoid this repeated work. Here\'s how:

-  By keeping a running total of the numbers as you go through the array.
- Using this running total we can avoid calculating the sum of subarrays from scratch each time.

**\u269B\uFE0FImplementation Steps**

1. Start with an initial prefix sum of 0.
2. As you go through each number in the array, update the prefix sum by adding the current number.
3. Calculate the remainder of this prefix sum when divided by \\( k \\).
4. Use the hash map to check if this remainder has been seen before:
   - If it has, it means there are subarrays that sum to a multiple of \\( k \\), and you increase your count by how many times this remainder has been seen.
   - Update the hash map to include this new remainder.
**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBBCode**

**\uD83D\uDCDANote**

- When to use the prefix sum approach:

    1. **Cumulative Sum Queries**:
        - When the problem involves querying the sum of elements between various ranges multiple times.
        - Example: Finding the sum of elements in subarrays or ranges efficiently.

    2. **Subarray Sum Conditions**:
        - When you need to determine subarrays that meet a specific sum condition, such as being equal to a given value or divisible by a number.
        - Example: Counting subarrays whose sum is divisible by \\(k\\).

**\uD83D\uDCA1 I invite you to check out [my profile](https://leetcode.com/Mohammed_Raziullah_Ansari/) for detailed explanations and code for each method. Happy coding and learning! \uD83D\uDCDA**

_Explanation source: [original post](https://leetcode.com/problems/subarray-sums-divisible-by-k/solutions/5281639/)_

```java
import java.util.*;

public class Solution0974_SubarraySumsDivisibleByK_Approach1 {
    public int subarraysDivByK(int[] nums, int k) {
        int n = nums.length;
        int prefixMod = 0, result = 0;

        // There are k mod groups 0...k-1.
        int[] modGroups = new int[k];
        modGroups[0] = 1;

        for (int num: nums) {
            // Take modulo twice to avoid negative remainders.
            prefixMod = (prefixMod + num % k + k) % k;
            // Add the count of subarrays that have the same remainder as the current
            // one to cancel out the remainders.
            result += modGroups[prefixMod];
            modGroups[prefixMod]++;
        }

        return result;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0974_SubarraySumsDivisibleByK_Approach2.java`](./Solution0974_SubarraySumsDivisibleByK_Approach2.java)

```java
import java.util.*;

public class Solution0974_SubarraySumsDivisibleByK_Approach2 {
    public int subarraysDivByK(int[] nums, int k) {
        int prefix_sum = 0;
        int res = 0;
        Map<Integer, Integer> map = new HashMap<>(); // remainder -> count
        map.put(0, 1);

        for(int n: nums){
            prefix_sum += n;
            int remainder = ((prefix_sum % k) + k) % k;  // twice modulo to avoid negative remainders

            res += map.getOrDefault(remainder, 0);
            map.put(remainder, map.getOrDefault(remainder, 0) + 1);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0974_SubarraySumsDivisibleByK_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0974_subarray_sums_divisible_by_k/java/Solution0974_SubarraySumsDivisibleByK_Approach1Test.java)
- [`Solution0974_SubarraySumsDivisibleByK_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0974_subarray_sums_divisible_by_k/java/Solution0974_SubarraySumsDivisibleByK_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

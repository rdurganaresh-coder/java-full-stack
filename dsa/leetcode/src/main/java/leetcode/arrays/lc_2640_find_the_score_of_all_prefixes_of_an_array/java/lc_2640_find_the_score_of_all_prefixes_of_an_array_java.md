<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2640 — Find the Score of All Prefixes of an Array

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2640** | 🟡 Medium | Array, Prefix Sum | [`Solution2640_FindTheScoreOfAllPrefixesOfAnArray.java`](./Solution2640_FindTheScoreOfAllPrefixesOfAnArray.java) | [Open Problem](https://leetcode.com/problems/find-the-score-of-all-prefixes-of-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We define the **conversion array** `conver` of an array `arr` as follows:

  * `conver[i] = arr[i] + max(arr[0..i])` where `max(arr[0..i])` is the maximum value of `arr[j]` over `0 <= j <= i`.



We also define the **score** of an array `arr` as the sum of the values of the conversion array of `arr`.

Given a **0-indexed** integer array `nums` of length `n`, return _an array_`ans` _of length_`n` _where_`ans[i]`_is the score of the prefix_ `nums[0..i]`.

**Example 1:**
    
    
    **Input:** nums = [2,3,7,5,10]
    **Output:** [4,10,24,36,56]
    **Explanation:** 
    For the prefix [2], the conversion array is [4] hence the score is 4
    For the prefix [2, 3], the conversion array is [4, 6] hence the score is 10
    For the prefix [2, 3, 7], the conversion array is [4, 6, 14] hence the score is 24
    For the prefix [2, 3, 7, 5], the conversion array is [4, 6, 14, 12] hence the score is 36
    For the prefix [2, 3, 7, 5, 10], the conversion array is [4, 6, 14, 12, 20] hence the score is 56
    

**Example 2:**
    
    
    **Input:** nums = [1,1,2,4,8,16]
    **Output:** [2,4,8,16,32,64]
    **Explanation:** 
    For the prefix [1], the conversion array is [2] hence the score is 2
    For the prefix [1, 1], the conversion array is [2, 2] hence the score is 4
    For the prefix [1, 1, 2], the conversion array is [2, 2, 4] hence the score is 8
    For the prefix [1, 1, 2, 4], the conversion array is [2, 2, 4, 8] hence the score is 16
    For the prefix [1, 1, 2, 4, 8], the conversion array is [2, 2, 4, 8, 16] hence the score is 32
    For the prefix [1, 1, 2, 4, 8, 16], the conversion array is [2, 2, 4, 8, 16, 32] hence the score is 64
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Running Maximum + Prefix Sum | O(n) Time | Java — [`Solution2640_FindTheScoreOfAllPrefixesOfAnArray.java`](./Solution2640_FindTheScoreOfAllPrefixesOfAnArray.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
For each index, we first compute the conversion value:

The answer for each position is simply the prefix sum of these conversion values.

Instead of storing all conversion values separately, we can compute them on the fly while maintaining:

- the maximum value seen so far,
- the running prefix sum.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize:
    - `max` as the first element.
    - `sum` as `0`.
2. Traverse the array.
3. Update the running maximum.
4. Compute the conversion value:
        `nums[i] + max`
5. Add it to the running sum.
6. Store the running sum in the answer array.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-score-of-all-prefixes-of-an-array/solutions/8399095/)_

```java
import java.util.*;

public class Solution2640_FindTheScoreOfAllPrefixesOfAnArray {
    public long[] findPrefixScore(int[] nums) {
        long sum = 0;
        long max = nums[0];
        long[] conver = new long[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (max < nums[i]) max = nums[i];
            sum += nums[i] + max;
            conver[i] = sum;
        }
        return conver;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2640_FindTheScoreOfAllPrefixesOfAnArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_2640_find_the_score_of_all_prefixes_of_an_array/java/Solution2640_FindTheScoreOfAllPrefixesOfAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

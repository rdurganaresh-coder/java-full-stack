<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2917 — Find the K-or of an Array

### *Bit Manipulation & Math · Array, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2917** | 🟢 Easy | Array, Bit Manipulation | [`Solution2917_FindTheKOrOfAnArray.java`](./Solution2917_FindTheKOrOfAnArray.java) | [Open Problem](https://leetcode.com/problems/find-the-k-or-of-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`, and an integer `k`. Let's introduce **K-or** operation by extending the standard bitwise OR. In K-or, a bit position in the result is set to `1` if at least `k` numbers in `nums` have a `1` in that position.

Return _the K-or of_ `nums`.

**Example 1:**

**Input:** nums = [7,12,9,8,9,15], k = 4 

**Output:** 9 

**Explanation:**

Represent numbers in binary:

**Number** | Bit 3 | Bit 2 | Bit 1 | Bit 0  
---|---|---|---|---  
**7** | 0 | 1 | 1 | 1  
**12** | 1 | 1 | 0 | 0  
**9** | 1 | 0 | 0 | 1  
**8** | 1 | 0 | 0 | 0  
**9** | 1 | 0 | 0 | 1  
**15** | 1 | 1 | 1 | 1  
**Result = 9** | 1 | 0 | 0 | 1  
  
Bit 0 is set in 7, 9, 9, and 15. Bit 3 is set in 12, 9, 8, 9, and 15.  
Only bits 0 and 3 qualify. The result is `(1001)_2 = 9`.

**Example 2:**

**Input:** nums = [2,12,1,11,4,5], k = 6 

**Output:** 0 

**Explanation:** No bit appears as 1 in all six array numbers, as required for K-or with `k = 6`. Thus, the result is 0.

**Example 3:**

**Input:** nums = [10,8,5,9,11,6,8], k = 1 

**Output:** 15 

**Explanation:** Since `k == 1`, the 1-or of the array is equal to the bitwise OR of all its elements. Hence, the answer is `10 OR 8 OR 5 OR 9 OR 11 OR 6 OR 8 = 15`.

**Constraints:**

  * `1 <= nums.length <= 50`
  * `0 <= nums[i] < 2^31`
  * `1 <= k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Solution in Java — [`Solution2917_FindTheKOrOfAnArray.java`](./Solution2917_FindTheKOrOfAnArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

**Let,**

`dp[0]` is count of num in nums with `0`th bit set (least significant)
`dp[1]` is count of num in nums with `1`st bit set
.
.
.
`dp[31]` is count of num in nums with `31`st bit set

**For and while loop**

Update (increment if a bit is set) dp for each num in nums

Accumulate `dp`,  if `count >= k`

**Note**

`2^i` represents only `i`\'th bit set in binary system
`num & 1` will get you if the last bit is set in num (same can be used to find if a num is odd or even)
`num>>1` will right sift num by 1 bit. equivalent to divison by 2

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**[Python3] Sol 1 (Python3)**

**[Python3] Sol 2 (optimizing 2**i)**

**C++**

**Java**

**Go**

_Explanation source: [original post](https://leetcode.com/problems/find-the-k-or-of-an-array/solutions/4220766/)_

```java
import java.util.*;

public class Solution2917_FindTheKOrOfAnArray {
    public int findKOr(int[] nums, int k) {
        int result = 0;

        for(int i=0; i<32; i++){
            int count = 0;

            for(int num : nums){
                if((num >> i & 1) != 0) count++;
                if(count >= k) break;
            }
            if(count >= k) result |= (1 << i);
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2917_FindTheKOrOfAnArrayTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2917_find_the_k_or_of_an_array/java/Solution2917_FindTheKOrOfAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

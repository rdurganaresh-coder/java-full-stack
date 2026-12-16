<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2980 — Check if Bitwise OR Has Trailing Zeros

### *Bit Manipulation & Math · Array, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2980** | 🟢 Easy | Array, Bit Manipulation | [`Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1.java`](./Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1.java) · [`Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach2.java`](./Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach2.java) | [Open Problem](https://leetcode.com/problems/check-if-bitwise-or-has-trailing-zeros/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of **positive** integers `nums`.

You have to check if it is possible to select **two or more** elements in the array such that the bitwise `OR` of the selected elements has **at least** one trailing zero in its binary representation.

For example, the binary representation of `5`, which is `"101"`, does not have any trailing zeros, whereas the binary representation of `4`, which is `"100"`, has two trailing zeros.

Return `true` _if it is possible to select two or more elements whose bitwise_ `OR` _has trailing zeros, return_ `false` _otherwise_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** true
    **Explanation:** If we select the elements 2 and 4, their bitwise OR is 6, which has the binary representation "110" with one trailing zero.
    

**Example 2:**
    
    
    **Input:** nums = [2,4,8,16]
    **Output:** true
    **Explanation:** If we select the elements 2 and 4, their bitwise OR is 6, which has the binary representation "110" with one trailing zero.
    Other possible ways to select elements to have trailing zeroes in the binary representation of their bitwise OR are: (2, 8), (2, 16), (4, 8), (4, 16), (8, 16), (2, 4, 8), (2, 4, 16), (2, 8, 16), (4, 8, 16), and (2, 4, 8, 16).
    

**Example 3:**
    
    
    **Input:** nums = [1,3,5,7,9]
    **Output:** false
    **Explanation:** There is no possible way to select two or more elements to have trailing zeros in the binary representation of their bitwise OR.
    

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Pairwise OR Parity Check | C++ Java Python JS — [`Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1.java`](./Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1.java)

#### 📝 Explanation

**Intuition**

**A trailing zero means the lowest bit is 0, and an OR's lowest bit is 0 only when every number in it has lowest bit 0.** So a valid selection is any set of at least two even numbers, and if such a set exists, any two of its members already work.

That reduces "two or more elements" to "some pair".

**Approach**

Try every pair `i < j` and return `true` as soon as `(nums[i] | nums[j]) % 2 == 0`. If no pair works, return `false`.

For `nums = [1,2,3,4,5]`: every pair with 1 is odd (`1|2 = 3`, `1|3 = 3`, `1|4 = 5`, `1|5 = 5`), `2|3 = 3` is odd, and `2|4 = 6` is `110` in binary. The answer is **true**.

*Why are pairs enough?* If a bigger selection has an even OR, all its members are even, so any two of them also have an even OR.

*Is there a faster way?* Yes: count the even numbers and check that there are at least 2, in $O(n)$. With `n <= 100` the pair loop is at most 4,950 checks, so both are instant.

**Complexity**

- Time complexity: $O(n^2)$ -- every pair in the worst case
- Space complexity: $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/check-if-bitwise-or-has-trailing-zeros/solutions/8591904/)_

```java
import java.util.*;

public class Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1 {
    public boolean hasTrailingZeros(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                if ((nums[i] | nums[j]) % 2 == 0) return true;
            }
        }
        return false;
    }
}
```

### 💡 Approach 2: Easy | Beats 100% | Java — [`Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach2.java`](./Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach2.java)

#### 📝 Explanation

**Approach**

- Initialize `count` to `0` to track the number of even numbers found
- Iterate through each `num` in `nums`
	- Check if `num` is even using `(num & 1) == 0`
	- If `num` is even increment `count`
		- If `count` is greater than or equal to `2`, return `true` immediately
- If the loop finishes without finding two even numbers, return `false`

**Complexity**

- Time complexity:
O(n) - We traverse the array once, checking each element at most once

- Space complexity:
O(1) - We only use a fixed amount of extra space for the `count` variable

_Explanation source: [original post](https://leetcode.com/problems/check-if-bitwise-or-has-trailing-zeros/solutions/8353618/)_

```java
import java.util.*;

public class Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach2 {
    public boolean hasTrailingZeros(int[] nums) {

        int count = 0;

        for (int num : nums) {

            if ((num & 1) == 0) {

                if (++count >= 2) {
                    return true;
                }
            }

        }

        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2980_check_if_bitwise_or_has_trailing_zeros/java/Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1Test.java)
- [`Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2980_check_if_bitwise_or_has_trailing_zeros/java/Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

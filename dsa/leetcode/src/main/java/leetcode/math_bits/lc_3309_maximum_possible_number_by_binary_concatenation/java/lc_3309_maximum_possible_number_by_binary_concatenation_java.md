<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3309 — Maximum Possible Number by Binary Concatenation

### *Bit Manipulation & Math · Array, Bit Manipulation, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3309** | 🟡 Medium | Array, Bit Manipulation, Enumeration | [`Solution3309_MaximumPossibleNumberByBinaryConcatenation.java`](./Solution3309_MaximumPossibleNumberByBinaryConcatenation.java) | [Open Problem](https://leetcode.com/problems/maximum-possible-number-by-binary-concatenation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums` of size 3.

Return the **maximum** possible number whose _binary representation_ can be formed by **concatenating** the _binary representation_ of **all** elements in `nums` in some order.

**Note** that the binary representation of any number _does not_ contain leading zeros.

**Example 1:**

**Input:** nums = [1,2,3]

**Output:** 30

**Explanation:**

Concatenate the numbers in the order `[3, 1, 2]` to get the result `"11110"`, which is the binary representation of 30.

**Example 2:**

**Input:** nums = [2,8,16]

**Output:** 1296

**Explanation:**

Concatenate the numbers in the order `[2, 8, 16]` to get the result `"10100010000"`, which is the binary representation of 1296.

**Constraints:**

  * `nums.length == 3`
  * `1 <= nums[i] <= 127`

---

## ☕ Java Solutions

### 💡 Approach 1: 3309. Maximum Possible Number by Binary Concatenation | Space & Time Complexity : O(1) — [`Solution3309_MaximumPossibleNumberByBinaryConcatenation.java`](./Solution3309_MaximumPossibleNumberByBinaryConcatenation.java)

#### 📝 Explanation

**Intuition**

- The problem asks us to find the maximum possible value we can create by concatenating the binary representations of exactly three numbers in any order.
- Since the input array `nums` always contains exactly 3 elements, the total number of possible arrangements (permutations) is exceptionally small: exactly $3! = 6$.
- Because the search space is so tiny, we don't need a complex sorting algorithm or dynamic programming; a brute-force approach that explicitly tests all 6 combinations is perfectly optimal.
- To physically concatenate the binary numbers mathematically, we use the same shifting trick as before: we determine the bit-length of the number we want to append, shift our running total to the left by that many spaces, and add the new number.

**Approach**

1. Hardcode a 2D array named `combinations` that explicitly lists all 6 possible permutations of `nums[0]`, `nums[1]`, and `nums[2]`.
2. Initialize a `long` variable `max` to `0`. This will store the highest concatenated value we find. Using a `long` is safer during bit shifting to prevent accidental integer overflow before the final answer is locked in.
3. Start an outer loop to iterate through each of the 6 `combinations`.
4. Inside this loop, initialize a `long` variable `res` to `0` to build the concatenated value for the current permutation.
5. Start an inner loop to iterate through the 3 integers in the current combination.
6. For each `num`, calculate its exact bit-length (`digits`) by subtracting the number of leading zeros (`Integer.numberOfLeadingZeros(num)`) from `Integer.SIZE` (which is `32`).
7. Shift `res` to the left by `digits` bits (`res << digits`) to create a gap of zeros, and then add `num` to fill that gap.
8. Once the inner loop finishes concatenating all three numbers, compare `res` against `max` and update `max` if the current permutation yielded a larger value.
9. After checking all 6 combinations, cast `max` back to an `int` and return it.

**Complexity**

- Time complexity: $$O(1)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-possible-number-by-binary-concatenation/solutions/7614264/)_

```java
import java.util.*;

public class Solution3309_MaximumPossibleNumberByBinaryConcatenation {
    public int maxGoodNumber(int[] nums) {
        int[][] combinations = {
            {nums[0], nums[1], nums[2]},
            {nums[0], nums[2], nums[1]},
            {nums[1], nums[0], nums[2]},
            {nums[1], nums[2], nums[0]},
            {nums[2], nums[0], nums[1]},
            {nums[2], nums[1], nums[0]},
        };

        long max = 0;
        
        for(int i = 0; i < 6; i++){
            long res = 0;
            for(int j = 0; j < 3; j++){
                int num = combinations[i][j];
                int digits = Integer.SIZE - Integer.numberOfLeadingZeros(num);

                res = (res << digits) + num;
            }
            max = Math.max(max, res);
        }
        return (int)(max);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3309_MaximumPossibleNumberByBinaryConcatenationTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3309_maximum_possible_number_by_binary_concatenation/java/Solution3309_MaximumPossibleNumberByBinaryConcatenationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

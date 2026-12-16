<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3550 — Smallest Index With Digit Sum Equal to Index

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3550** | 🟢 Easy | Array, Math | [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach1.java`](./Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach1.java) · [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach2.java`](./Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach2.java) · [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3.java`](./Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-index-with-digit-sum-equal-to-index/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

Return the **smallest** index `i` such that the sum of the digits of `nums[i]` is equal to `i`.

If no such index exists, return `-1`.

**Example 1:**

**Input:** nums = [1,3,2]

**Output:** 2

**Explanation:**

  * For `nums[2] = 2`, the sum of digits is 2, which is equal to index `i = 2`. Thus, the output is 2.



**Example 2:**

**Input:** nums = [1,10,11]

**Output:** 1

**Explanation:**

  * For `nums[1] = 10`, the sum of digits is `1 + 0 = 1`, which is equal to index `i = 1`.
  * For `nums[2] = 11`, the sum of digits is `1 + 1 = 2`, which is equal to index `i = 2`.
  * Since index 1 is the smallest, the output is 1.



**Example 3:**

**Input:** nums = [1,2,3]

**Output:** -1

**Explanation:**

  * Since no index satisfies the condition, the output is -1.



**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach1.java`](./Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach1.java)

```java
import java.util.*;

public class Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach1 {

    public int smallestIndex(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int digitSum = 0;

            while (num > 0) {
                digitSum += num % 10;
                num /= 10;
            }

            if (digitSum == i) {
                return i;
            }
        }

        return -1;
    }
}
```

### 💡 Approach 2: ᯓ★ 100% Beats ⚡︎ • Easy Approach ★ Less Theory • Pookie POTD! ✈︎ — [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach2.java`](./Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach2.java)

#### 📝 Explanation

***All Life is Problem Solving!***

**⧉ Approach**

**ᯓ★ Complexity**

**Time complexity : O(n × d)**

**Space complexity : O(1)**

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/smallest-index-with-digit-sum-equal-to-index/solutions/8537026/)_

```java
import java.util.*;

public class Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach2 {
    public int smallestIndex(int[] nums) {

        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            int sum = 0;

            while (x > 0) {
                sum += x % 10;
                x /= 10;
            }

            if (sum == i)
                return i;
        }

        return -1;
    }
}
```

### 💡 Approach 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3.java`](./Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3.java)

#### 📝 Explanation

---

**Approach**

- We walk through the array from left to right using a simple loop.

- For every index i we calculate the digit sum of nums[i]. This is done by repeatedly taking the last digit with the modulo operator and then removing that digit by integer division.

- As soon as the digit sum equals i, we return i immediately.

- If the loop finishes without finding any matching index, we return -1.

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-index-with-digit-sum-equal-to-index/solutions/8537116/)_

```java
import java.util.*;

public class Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3 {
    public int smallestIndex(int[] nums) {
        for (int i = 0; i < nums.length; ++i) {
            int x = nums[i];
            int sum = 0;
            while (x > 0) {
                sum += x % 10;
                x /= 10;
            }
            if (sum == i) return i;
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3550_smallest_index_with_digit_sum_equal_to_index/java/Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach1Test.java)
- [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3550_smallest_index_with_digit_sum_equal_to_index/java/Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach2Test.java)
- [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3550_smallest_index_with_digit_sum_equal_to_index/java/Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

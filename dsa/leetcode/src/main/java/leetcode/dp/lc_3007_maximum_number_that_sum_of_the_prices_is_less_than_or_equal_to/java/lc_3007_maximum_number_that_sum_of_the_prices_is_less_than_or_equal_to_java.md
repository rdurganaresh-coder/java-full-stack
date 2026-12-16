<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3007 — Maximum Number That Sum of the Prices Is Less Than or Equal to K

### *Dynamic Programming · Math, Binary Search, Dynamic Programming, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3007** | 🟡 Medium | Math, Binary Search, Dynamic Programming, Bit Manipulation | [`Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK.java`](./Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK.java) | [Open Problem](https://leetcode.com/problems/maximum-number-that-sum-of-the-prices-is-less-than-or-equal-to-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `k` and an integer `x`. The price of a number `num` is calculated by the count of set bits at positions `x`, `2x`, `3x`, etc., in its binary representation, starting from the least significant bit. The following table contains examples of how price is calculated.

x | num | Binary Representation | Price  
---|---|---|---  
1 | 13 | _0_ _0_ _0_ _0_ _0_** _1_**** _1_** _0_** _1_** | 3  
2 | 13 | 0 _0_ 0 _0_ 0** _1_** 1 _0_ 1 | 1  
2 | 233 | 0** _1_** 1** _1_** 0** _1_** 0 _0_ 1 | 3  
3 | 13 | _0_ 00 _0_ 01** _1_** 01 | 1  
3 | 362 | **_1_** 01** _1_** 01 _0_ 10 | 2  
  
The **accumulated price** of `num` is the **total** price of numbers from `1` to `num`. `num` is considered **cheap** if its accumulated price is less than or equal to `k`.

Return the **greatest** cheap number.

**Example 1:**

**Input:** k = 9, x = 1

**Output:** 6

**Explanation:**

As shown in the table below, `6` is the greatest cheap number.

x | num | Binary Representation | Price | Accumulated Price  
---|---|---|---|---  
1 | 1 | _0_ _0_** _1_** | 1 | 1  
1 | 2 | _0_** _1_** _0_ | 1 | 2  
1 | 3 | _0_** _1_**** _1_** | 2 | 4  
1 | 4 | **_1_** _0_ _0_ | 1 | 5  
1 | 5 | **_1_** _0_** _1_** | 2 | 7  
1 | 6 | **_1_**** _1_** _0_ | 2 | 9  
1 | 7 | **_1_**** _1_**** _1_** | 3 | 12  
  
**Example 2:**

**Input:** k = 7, x = 2

**Output:** 9

**Explanation:**

As shown in the table below, `9` is the greatest cheap number.

x | num | Binary Representation | Price | Accumulated Price  
---|---|---|---|---  
2 | 1 | _0_ 0 _0_ 1 | 0 | 0  
2 | 2 | _0_ 0** _1_** 0 | 1 | 1  
2 | 3 | _0_ 0** _1_** 1 | 1 | 2  
2 | 4 | _0_ 1 _0_ 0 | 0 | 2  
2 | 5 | _0_ 1 _0_ 1 | 0 | 2  
2 | 6 | _0_ 1** _1_** 0 | 1 | 3  
2 | 7 | _0_ 1** _1_** 1 | 1 | 4  
2 | 8 | **_1_** 0 _0_ 0 | 1 | 5  
2 | 9 | **_1_** 0 _0_ 1 | 1 | 6  
2 | 10 | **_1_** 0** _1_** 0 | 2 | 8  
  
**Constraints:**

  * `1 <= k <= 10^15`
  * `1 <= x <= 8`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution — [`Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK.java`](./Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK.java)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-that-sum-of-the-prices-is-less-than-or-equal-to-k/solutions/6874633/)_

```java
import java.util.*;

public class Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK {
    static long[] bitCount;

    public static void getBits(long number) {
        if (number == 0)
            return;

        if (number == 1) {
            bitCount[0]++;
            return;
        }

        if (number == 2) {
            bitCount[0]++;
            bitCount[1]++;
            return;
        }

        long bitLen = (long) (Math.log(number) / Math.log(2));
        long nearestPowerTwo = (1L << bitLen);
        bitCount[(int) bitLen] += (number - nearestPowerTwo + 1);

        for (long i = 0; i < bitLen; i++) {
            bitCount[(int) i] += (nearestPowerTwo / 2);
        }

        number = number - nearestPowerTwo;
        getBits(number);
    }

    public long findMaximumNumber(long threshold, int divisor) {
        long low = 0, high = (long) 1e15;

        long result = 0;
        while (low <= high) {
            long mid = low + (high - low) / 2;

            bitCount = new long[65];
            Arrays.fill(bitCount, 0);

            getBits(mid);

            long accumulatedCount = 0;

            for (long i = 0; i < (long) (Math.log(mid) / Math.log(2)) + 1; i++) {
                if ((i + 1) % divisor == 0)
                    accumulatedCount += bitCount[(int) i];
            }

            if (accumulatedCount <= threshold) {
                result = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return result;
    }

}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToKTest.java`](../../../../../../test/java/leetcode/dp/lc_3007_maximum_number_that_sum_of_the_prices_is_less_than_or_equal_to/java/Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToKTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

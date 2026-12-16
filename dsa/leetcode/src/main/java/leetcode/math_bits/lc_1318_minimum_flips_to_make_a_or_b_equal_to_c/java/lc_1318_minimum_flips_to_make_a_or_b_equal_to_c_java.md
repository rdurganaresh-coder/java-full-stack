<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1318 — Minimum Flips to Make a OR b Equal to c

### *Bit Manipulation & Math · Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1318** | 🟡 Medium | Bit Manipulation | [`Solution1318_MinimumFlipsToMakeAOrBEqualToC.java`](./Solution1318_MinimumFlipsToMakeAOrBEqualToC.java) | [Open Problem](https://leetcode.com/problems/minimum-flips-to-make-a-or-b-equal-to-c/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given 3 positives numbers `a`, `b` and `c`. Return the minimum flips required in some bits of `a` and `b` to make ( `a` OR `b` == `c` ). (bitwise OR operation).  
Flip operation consists of change **any** single bit 1 to 0 or change the bit 0 to 1 in their binary representation.

**Example 1:**

![](./images/lc_1318_minimum_flips_to_make_a_or_b_equal_to_c_img1.png)
    
    
    **Input:** a = 2, b = 6, c = 5
    **Output:** 3
    **Explanation:** After flips a = 1 , b = 4 , c = 5 such that (a OR b == c)

**Example 2:**
    
    
    **Input:** a = 4, b = 2, c = 7
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** a = 1, b = 2, c = 3
    **Output:** 0
    

**Constraints:**

  * `1 <= a <= 10^9`
  * `1 <= b <= 10^9`
  * `1 <= c <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 💡Easiest & Simplest Approach |✅Beats 100%[0ms] — [`Solution1318_MinimumFlipsToMakeAOrBEqualToC.java`](./Solution1318_MinimumFlipsToMakeAOrBEqualToC.java)

#### 📝 Explanation

**Intuition**

To make `(a | b) == c`, we must ensure that each bit of `a` and `b` results in the same bit in `c` after applying the OR operation.

- If `c` has a `1`, at least one of `a` or `b` must also have a `1`.
- If `c` has a `0`, both `a` and `b` must have `0`s.
So we check each bit and count how many flips are required to make this condition true.
---

**Approach**

- We examine the least significant bit (LSB) of `a`, `b`, and `c` using `& 1`.
- If `c` is `0` and `a` or `b` is `1`, we need to flip each `1` bit to `0`.
- NOTE: Both 1 bits must be flipped else 1^0=1 will cause incorrect behaviour.
- If `c` is `1` and both `a` and `b` are `0`, we need to flip one of them to `1`.
- Right shift `a`, `b`, and `c` in every iteration to process all bits.
- We repeat this process till all 3 numbers become 0 i.e. all 1 bits have been exhausted/checked.

---

**🧪 Dry Run Example**

Let's take the example:
**a = 2 (010), b = 6 (110), c = 5 (101)**

🔢 **Total flips required = 1 + 2 + 0 = 3**

➡️ **Output = 3**

---

**Complexity**

- Time complexity:  O(1)
  - `O(1)` → Since we are working on a fixed number of 32 bits.

- Space complexity:  O(1)
  - `O(1)` → We use only a constant amount of space.

---
**Please Upvote if you find this solution helpful !!**

_Explanation source: [original post](https://leetcode.com/problems/minimum-flips-to-make-a-or-b-equal-to-c/solutions/6795874/)_

```java
import java.util.*;

public class Solution1318_MinimumFlipsToMakeAOrBEqualToC {
    public int minFlips(int a, int b, int c) {
        int count = 0;
        while (a != 0 || b != 0 || c != 0) {
            int abit = a & 1;
            int bbit = b & 1;
            int cbit = c & 1;

            if (cbit == 0) {
                if (abit == 1) count++;
                if (bbit == 1) count++;
            } else {
                if (abit == 0 && bbit == 0) count++;
            }

            a >>= 1;
            b >>= 1;
            c >>= 1;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1318_MinimumFlipsToMakeAOrBEqualToCTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1318_minimum_flips_to_make_a_or_b_equal_to_c/java/Solution1318_MinimumFlipsToMakeAOrBEqualToCTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

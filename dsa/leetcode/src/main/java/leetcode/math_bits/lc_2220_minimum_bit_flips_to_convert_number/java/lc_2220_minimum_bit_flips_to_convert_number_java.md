<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2220 — Minimum Bit Flips to Convert Number

### *Bit Manipulation & Math · Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2220** | 🟢 Easy | Bit Manipulation | [`Solution2220_MinimumBitFlipsToConvertNumber_Approach1.java`](./Solution2220_MinimumBitFlipsToConvertNumber_Approach1.java) · [`Solution2220_MinimumBitFlipsToConvertNumber_Approach2.java`](./Solution2220_MinimumBitFlipsToConvertNumber_Approach2.java) · [`Solution2220_MinimumBitFlipsToConvertNumber_Approach3.java`](./Solution2220_MinimumBitFlipsToConvertNumber_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-bit-flips-to-convert-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **bit flip** of a number `x` is choosing a bit in the binary representation of `x` and **flipping** it from either `0` to `1` or `1` to `0`.

  * For example, for `x = 7`, the binary representation is `111` and we may choose any bit (including any leading zeros not shown) and flip it. We can flip the first bit from the right to get `110`, flip the second bit from the right to get `101`, flip the fifth bit from the right (a leading zero) to get `10111`, etc.



Given two integers `start` and `goal`, return _the**minimum** number of **bit flips** to convert _`start` _to_`goal`.

**Example 1:**
    
    
    **Input:** start = 10, goal = 7
    **Output:** 3
    **Explanation:** The binary representation of 10 and 7 are 1010 and 0111 respectively. We can convert 10 to 7 in 3 steps:
    - Flip the first bit from the right: 101 _0_ -> 101 _1_.
    - Flip the third bit from the right: 1 _0_ 11 -> 1 _1_ 11.
    - Flip the fourth bit from the right: _1_ 111 -> _0_ 111.
    It can be shown we cannot convert 10 to 7 in less than 3 steps. Hence, we return 3.

**Example 2:**
    
    
    **Input:** start = 3, goal = 4
    **Output:** 3
    **Explanation:** The binary representation of 3 and 4 are 011 and 100 respectively. We can convert 3 to 4 in 3 steps:
    - Flip the first bit from the right: 01 _1_ -> 01 _0_.
    - Flip the second bit from the right: 0 _1_ 0 -> 0 _0_ 0.
    - Flip the third bit from the right: _0_ 00 -> _1_ 00.
    It can be shown we cannot convert 3 to 4 in less than 3 steps. Hence, we return 3.
    

**Constraints:**

  * `0 <= start, goal <= 10^9`



**Note:** This question is the same as [461: Hamming Distance.](https://leetcode.com/problems/hamming-distance/description/)

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2220_MinimumBitFlipsToConvertNumber_Approach1.java`](./Solution2220_MinimumBitFlipsToConvertNumber_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The question asks how few bit flips are necessary to change one integer into another. It follows easily that the bits of the two numbers can be compared. The amount of flips required will depend on how the bits in the binary representation of start and aim differ from one another. The result of a bitwise XOR operation between start and goal is a number where each 1 denotes a location where the bits of the two numbers differ. The necessary number of bit flips can be found by counting the 1s in this XOR result.

**Approach**

1) XOR the two numbers: Perform a bitwise XOR between start and goal. The result will have 1 in positions where the bits are different between the two numbers.
2) Count the number of 1s in the XOR result: This tells us the number of positions where the bits differ and hence the number of bit flips required.
3) Bit counting: Use a loop to repeatedly check the last bit of the XOR result using & 1. Right shift the XOR result (>> 1) to process the next bit. Continue until all bits are processed.

**Complexity**

- Time complexity:
The time complexity is O(k), where k is the number of bits in the binary representation of the larger of the two numbers (start or goal).

- Space complexity:
The space complexity is O(1).

_Explanation source: [original post](https://leetcode.com/problems/minimum-bit-flips-to-convert-number/solutions/5765774/)_

```java
import java.util.*;

public class Solution2220_MinimumBitFlipsToConvertNumber_Approach1 {

    public int minBitFlips(int start, int goal) {
        int count = 0;
        while (start > 0 || goal > 0) {
            // Increment count if the current bits differ
            if ((start & 1) != (goal & 1)) {
                count++;
            }
            // Shift both numbers to the right to check the next bits
            start >>= 1;
            goal >>= 1;
        }
        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2220_MinimumBitFlipsToConvertNumber_Approach2.java`](./Solution2220_MinimumBitFlipsToConvertNumber_Approach2.java)

```java
import java.util.*;

public class Solution2220_MinimumBitFlipsToConvertNumber_Approach2 {

    public int minBitFlips(int start, int goal) {
        // Base case: both numbers have been fully processed
        if (start == 0 && goal == 0) return 0;

        // Flip for the current least significant bit
        int flip = (start & 1) != (goal & 1) ? 1 : 0;

        // Recurse for the next bits by right-shifting both numbers
        return flip + minBitFlips(start >> 1, goal >> 1);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2220_MinimumBitFlipsToConvertNumber_Approach3.java`](./Solution2220_MinimumBitFlipsToConvertNumber_Approach3.java)

```java
import java.util.*;

public class Solution2220_MinimumBitFlipsToConvertNumber_Approach3 {

    public int minBitFlips(int start, int goal) {
        // XOR to find differing bits
        int xorResult = start ^ goal;
        int count = 0;
        // Count the number of 1s in xorResult (differing bits)
        while (xorResult != 0) {
            count += xorResult & 1; // Increment if the last bit is 1
            xorResult >>= 1; // Shift right to process the next bit
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2220_MinimumBitFlipsToConvertNumber_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2220_minimum_bit_flips_to_convert_number/java/Solution2220_MinimumBitFlipsToConvertNumber_Approach1Test.java)
- [`Solution2220_MinimumBitFlipsToConvertNumber_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2220_minimum_bit_flips_to_convert_number/java/Solution2220_MinimumBitFlipsToConvertNumber_Approach2Test.java)
- [`Solution2220_MinimumBitFlipsToConvertNumber_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2220_minimum_bit_flips_to_convert_number/java/Solution2220_MinimumBitFlipsToConvertNumber_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

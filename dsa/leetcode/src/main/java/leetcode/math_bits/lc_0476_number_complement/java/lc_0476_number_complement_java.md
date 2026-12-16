<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #476 — Number Complement

### *Bit Manipulation & Math · Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#476** | 🟢 Easy | Bit Manipulation | [`Solution0476_NumberComplement.java`](./Solution0476_NumberComplement.java) | [Open Problem](https://leetcode.com/problems/number-complement/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **complement** of an integer is the integer you get when you flip all the `0`'s to `1`'s and all the `1`'s to `0`'s in its binary representation.

  * For example, The integer `5` is `"101"` in binary and its **complement** is `"010"` which is the integer `2`.



Given an integer `num`, return _its complement_.

**Example 1:**
    
    
    **Input:** num = 5
    **Output:** 2
    **Explanation:** The binary representation of 5 is 101 (no leading zero bits), and its complement is 010. So you need to output 2.
    

**Example 2:**
    
    
    **Input:** num = 1
    **Output:** 0
    **Explanation:** The binary representation of 1 is 1 (no leading zero bits), and its complement is 0. So you need to output 0.
    

**Constraints:**

  * `1 <= num < 2^31`



**Note:** This question is the same as 1009: <https://leetcode.com/problems/complement-of-base-10-integer/>

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0476_NumberComplement.java`](./Solution0476_NumberComplement.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

**When asked to find the complement of an integer, the idea is to flip every bit in its binary representation\u2014changing `0`s to `1`s and `1`s to `0`s. For example, the complement of 5 (which is `101` in binary) is `010`, which is `2` in decimal.**

---

**Approach**

**`Determine the Binary Length`: First, calculate the bit length of the integer. This is the number of bits required to represent the number in binary.**

**`Create a Mask`: Generate a binary number (mask) that has all bits set to 1 for the same length as the number\'s binary representation. This mask helps in flipping all bits when XORed with the original number.**

**`Flip the Bits`: Perform the XOR operation between the number and the mask. XORing with 1 flips the bit (0 becomes 1 and 1 becomes 0).**

**`Return the Result`: The result of the XOR operation is the complement of the original number.**

---

- # Time complexity:
**The time complexity is $$O(1)$$. The operations (finding bit length, shifting bits, XOR operation) are all constant time operations regardless of the size of the integer.**

- # Space complexity:
**The space complexity is $$O(1)$$. We are using a constant amount of extra space (only a few variables) that does not scale with the input size.**

---

_Explanation source: [original post](https://leetcode.com/problems/number-complement/solutions/5671548/)_

```java
import java.util.*;

public class Solution0476_NumberComplement {
    public int findComplement(int num) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0476_NumberComplementTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0476_number_complement/java/Solution0476_NumberComplementTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #693 — Binary Number with Alternating Bits

### *Bit Manipulation & Math · Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#693** | 🟢 Easy | Bit Manipulation | [`Solution0693_BinaryNumberWithAlternatingBits_Approach1.java`](./Solution0693_BinaryNumberWithAlternatingBits_Approach1.java) · [`Solution0693_BinaryNumberWithAlternatingBits_Approach2.java`](./Solution0693_BinaryNumberWithAlternatingBits_Approach2.java) · [`Solution0693_BinaryNumberWithAlternatingBits_Approach3.java`](./Solution0693_BinaryNumberWithAlternatingBits_Approach3.java) | [Open Problem](https://leetcode.com/problems/binary-number-with-alternating-bits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer, check whether it has alternating bits: namely, if two adjacent bits will always have different values.

**Example 1:**
    
    
    **Input:** n = 5
    **Output:** true
    **Explanation:** The binary representation of 5 is: 101
    

**Example 2:**
    
    
    **Input:** n = 7
    **Output:** false
    **Explanation:** The binary representation of 7 is: 111.

**Example 3:**
    
    
    **Input:** n = 11
    **Output:** false
    **Explanation:** The binary representation of 11 is: 1011.

**Constraints:**

  * `1 <= n <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0693_BinaryNumberWithAlternatingBits_Approach1.java`](./Solution0693_BinaryNumberWithAlternatingBits_Approach1.java)

```java
import java.util.*;

public class Solution0693_BinaryNumberWithAlternatingBits_Approach1 {
    public boolean hasAlternatingBits(int n) {
        String bits = Integer.toBinaryString(n);
        for (int i = 0; i < bits.length() - 1; i++) {
            if (bits.charAt(i) == bits.charAt(i+1)) {
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0693_BinaryNumberWithAlternatingBits_Approach2.java`](./Solution0693_BinaryNumberWithAlternatingBits_Approach2.java)

```java
import java.util.*;

public class Solution0693_BinaryNumberWithAlternatingBits_Approach2 {
    public boolean hasAlternatingBits(int n) {
        int cur = n % 2;
        n /= 2;
        while (n > 0) {
            if (cur == n % 2) return false;
            cur = n % 2;
            n /= 2;
        }
        return true;
    }
}
```

### 💡 Approach 3: Bit Manipulation (XOR Trick) — [`Solution0693_BinaryNumberWithAlternatingBits_Approach3.java`](./Solution0693_BinaryNumberWithAlternatingBits_Approach3.java)

#### 📝 Explanation

**Intuition**

If a number has alternating bits (like 101010...), then shifting it right by 1 bit will create an opposite pattern.

When we XOR the number with its right-shifted version:

If the bits were perfectly alternating, the result will be a sequence of all 1s (e.g., 11111...).

A number that is all 1s has a special property:

This works because adding 1 to a sequence of all 1s produces a power of two, and ANDing them gives 0.

---

**Approach**

1. Compute x = n ^ (n >> 1)
2. Check whether x is of the form 111...111 using:
   (x & (x + 1)) == 0
3. If true → n has alternating bits.
4. Otherwise → it does not.

This avoids looping and works in constant time.

---

**Dry Run**

**Example 1: n = 5**

Binary representation:

XOR operation:

Now check:

Result: true

---
**Example 3: n = 11**

Binary representation:

XOR operation:

Now check:

Result: false

---

**Complexity**

* Time complexity: O(1)
* Space complexity: O(1)

---

_Explanation source: [original post](https://leetcode.com/problems/binary-number-with-alternating-bits/solutions/7587549/)_

```java
import java.util.*;

public class Solution0693_BinaryNumberWithAlternatingBits_Approach3 {
    public boolean hasAlternatingBits(int n) {
        int x = n ^ (n >> 1);
        return (x & (x + 1)) == 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0693_BinaryNumberWithAlternatingBits_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0693_binary_number_with_alternating_bits/java/Solution0693_BinaryNumberWithAlternatingBits_Approach1Test.java)
- [`Solution0693_BinaryNumberWithAlternatingBits_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0693_binary_number_with_alternating_bits/java/Solution0693_BinaryNumberWithAlternatingBits_Approach2Test.java)
- [`Solution0693_BinaryNumberWithAlternatingBits_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0693_binary_number_with_alternating_bits/java/Solution0693_BinaryNumberWithAlternatingBits_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

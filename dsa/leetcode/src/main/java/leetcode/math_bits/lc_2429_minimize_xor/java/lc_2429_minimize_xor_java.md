<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2429 — Minimize XOR

### *Bit Manipulation & Math · Greedy, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2429** | 🟡 Medium | Greedy, Bit Manipulation | [`Solution2429_MinimizeXor_Approach1.java`](./Solution2429_MinimizeXor_Approach1.java) · [`Solution2429_MinimizeXor_Approach2.java`](./Solution2429_MinimizeXor_Approach2.java) · [`Solution2429_MinimizeXor_Approach3.java`](./Solution2429_MinimizeXor_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimize-xor/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two positive integers `num1` and `num2`, find the positive integer `x` such that:

  * `x` has the same number of set bits as `num2`, and
  * The value `x XOR num1` is **minimal**.



Note that `XOR` is the bitwise XOR operation.

Return _the integer_`x`. The test cases are generated such that `x` is **uniquely determined**.

The number of **set bits** of an integer is the number of `1`'s in its binary representation.

**Example 1:**
    
    
    **Input:** num1 = 3, num2 = 5
    **Output:** 3
    **Explanation:**
    The binary representations of num1 and num2 are 0011 and 0101, respectively.
    The integer **3** has the same number of set bits as num2, and the value 3 XOR 3 = 0 is minimal.
    

**Example 2:**
    
    
    **Input:** num1 = 1, num2 = 12
    **Output:** 3
    **Explanation:**
    The binary representations of num1 and num2 are 0001 and 1100, respectively.
    The integer **3** has the same number of set bits as num2, and the value 3 XOR 1 = 2 is minimal.
    

**Constraints:**

  * `1 <= num1, num2 <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2429_MinimizeXor_Approach1.java`](./Solution2429_MinimizeXor_Approach1.java)

```java
import java.util.*;

public class Solution2429_MinimizeXor_Approach1 {

    public int minimizeXor(int num1, int num2) {
        // Initialize result to num1. We will modify result.
        int result = num1;

        int targetSetBitsCount = Integer.bitCount(num2);
        int setBitsCount = Integer.bitCount(result);

        // Start with the least significant bit (bit 0).
        int currentBit = 0;

        // Add bits to result if it has fewer set bits than the target.
        while (setBitsCount < targetSetBitsCount) {
            // If the current bit in result is not set (0), set it to 1.
            if (!isSet(result, currentBit)) {
                result = setBit(result, currentBit);
                setBitsCount++;
            }
            // Move to the next bit.
            currentBit++;
        }

        // Remove bits from result if it has more set bits than the target.
        while (setBitsCount > targetSetBitsCount) {
            // If the current bit in result is set (1), unset it (make it 0).
            if (isSet(result, currentBit)) {
                result = unsetBit(result, currentBit);
                setBitsCount--;
            }
            // Move to the next bit.
            currentBit++;
        }

        return result;
    }

    // Helper function to check if the given bit position in result is set (1).
    private boolean isSet(int x, int bit) {
        return (x & (1 << bit)) != 0;
    }

    // Helper function to set the given bit position in result to 1.
    private int setBit(int x, int bit) {
        return x | (1 << bit);
    }

    // Helper function to unset the given bit position in x (set it to 0).
    private int unsetBit(int x, int bit) {
        return x & ~(1 << bit);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2429_MinimizeXor_Approach2.java`](./Solution2429_MinimizeXor_Approach2.java)

```java
import java.util.*;

public class Solution2429_MinimizeXor_Approach2 {

    public int minimizeXor(int num1, int num2) {
        int result = 0;

        int targetSetBitsCount = Integer.bitCount(num2);
        int setBitsCount = 0;
        int currentBit = 31; // Start from the most significant bit.

        // While x has fewer set bits than num2
        while (setBitsCount < targetSetBitsCount) {
            // If the current bit of num1 is set or we must set all remaining bits in result
            if (
                isSet(num1, currentBit) ||
                (targetSetBitsCount - setBitsCount > currentBit)
            ) {
                result = setBit(result, currentBit);
                setBitsCount++;
            }
            currentBit--; // Move to the next bit.
        }

        return result;
    }

    // Helper function to check if the given bit position in x is set (1).
    private boolean isSet(int x, int bit) {
        return (x & (1 << bit)) != 0;
    }

    // Helper function to set the given bit position in x to 1.
    private int setBit(int x, int bit) {
        return x | (1 << bit);
    }
}
```

### 💡 Approach 3: ✅🔥2 Optimal Solutions Explained! 🚀 Modular Clarity vs. Concise Efficiency | Beats 100% 🚀 — [`Solution2429_MinimizeXor_Approach3.java`](./Solution2429_MinimizeXor_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem revolves around modifying the number `num1` such that it has the same number of set bits (1s) as `num2`, while minimizing the XOR result of `num1` and the modified number. The XOR operation becomes smaller when the binary representation of the numbers has a greater overlap. Thus, the task can be broken into:
1. Count the number of set bits in `num2`.
2. Adjust the number of set bits in `num1` to match `num2` by either adding or removing bits optimally.

**Approach 1: Compact Iterative Bitwise Manipulation**

This approach directly modifies `num1` to match the set bit count of `num2`. It:
1. Counts the set bits in both numbers.
2. Iterates through the 32-bit positions:
   - If `num1` has more set bits than `num2`, it removes bits starting from the least significant set bit.
   - If `num1` has fewer set bits than `num2`, it adds bits starting from the least significant unset bit.

**Complexity**

- **Time complexity**: $$O(32)$$ (constant time as we iterate over 32 bits).
- **Space complexity**: $$O(1)$$.

**Approach 2: Modularized Helper Functions**

This approach divides the task into distinct steps for better clarity:

- **CountSetBits**: Counts the number of set bits in a number.
- **AddSetBits**: Adds the required set bits by setting the least significant unset bits.
- **RemoveSetBits**: Removes extra set bits by unsetting the least significant set bits.

It adjusts `num1` based on whether it has fewer or more set bits compared to `num2`.

**Complexity**

- **Time complexity**: $$O(32)$$ (constant time for 32-bit integers).
- **Space complexity**: $$O(1)$$.

**Comparison**

- **Approach 1**: Concise and directly solves the problem, making it ideal for competitive programming.
- **Approach 2**: Modular and emphasizes clarity, making it suitable for understanding, debugging, and extending the solution.

Both approaches are optimal in terms of time and space complexity, differing mainly in readability and style. Which one do you prefer? Let me know in the comments!

---

_Explanation source: [original post](https://leetcode.com/problems/minimize-xor/solutions/6281706/)_

```java
import java.util.*;

public class Solution2429_MinimizeXor_Approach3 {
public:
    int minimizeXor(int num1, int num2) {
        int a = __builtin_popcount(num1);
        int b = __builtin_popcount(num2);
        int res = num1;
        for (int i = 0; i < 32; ++i) {
            if (a > b && (1 << i) & num1) {
                res ^= 1 << i;
                --a;
            }
            if (a < b && !((1 << i) & num1)) {
                res ^= 1 << i;
                ++a;
            }
        }
        return res;
    }
};
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2429_MinimizeXor_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2429_minimize_xor/java/Solution2429_MinimizeXor_Approach1Test.java)
- [`Solution2429_MinimizeXor_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2429_minimize_xor/java/Solution2429_MinimizeXor_Approach2Test.java)
- [`Solution2429_MinimizeXor_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2429_minimize_xor/java/Solution2429_MinimizeXor_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

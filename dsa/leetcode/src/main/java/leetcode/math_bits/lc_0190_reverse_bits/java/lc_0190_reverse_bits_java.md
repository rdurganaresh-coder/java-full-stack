<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #190 — Reverse Bits

### *Bit Manipulation & Math · Divide and Conquer, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#190** | 🟢 Easy | Divide and Conquer, Bit Manipulation | [`Solution0190_ReverseBits_Approach1.java`](./Solution0190_ReverseBits_Approach1.java) · [`Solution0190_ReverseBits_Approach2.java`](./Solution0190_ReverseBits_Approach2.java) · [`Solution0190_ReverseBits_Approach3.java`](./Solution0190_ReverseBits_Approach3.java) | [Open Problem](https://leetcode.com/problems/reverse-bits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Reverse bits of a given 32 bits signed integer.

**Example 1:**

**Input:** n = 43261596

**Output:** 964176192

**Explanation:**

Integer | Binary  
---|---  
43261596 | 00000010100101000001111010011100  
964176192 | 00111001011110000010100101000000  
  
**Example 2:**

**Input:** n = 2147483644

**Output:** 1073741822

**Explanation:**

Integer | Binary  
---|---  
2147483644 | 01111111111111111111111111111100  
1073741822 | 00111111111111111111111111111110  
  
**Constraints:**

  * `0 <= n <= 2^31 - 2`
  * `n` is even.



**Follow up:** If this function is called many times, how would you optimize it?

---

## ☕ Java Solutions

### 💡 Approach 1: Reverse like a normal integer | Beats 100% — [`Solution0190_ReverseBits_Approach1.java`](./Solution0190_ReverseBits_Approach1.java)

#### 📝 Explanation

**Make sure to read the analogy for better understanding !!**

**The Analogy: Reversing a Base-10 Number**

Imagine you have the number 1234 and you want to reverse it to 4321. You would follow these steps:
1. **Pop** (n/10) the last digit: 4 (1234 becomes 123).
2. **Push** (res + n%10) it onto your result: (Result was 0, now it's 4).
3. To add the next digit (3), you first **shift your result** (res*10) (4 becomes 40) and then **add** the 3 to get 43.

**The Binary Simulation**

The bit reversal works exactly the same way, but instead of using base-10 (digits 0-9), it uses **base-2** (bits 0-1).

1. **Extract the Bit** (`n & 1`):
This is like taking the "last digit." In binary,` & 1` tells you if the number ends in a 0 or a 1.
2. **Shift the Result** (`res << 1`):
In base-10, you multiply by 10 to move digits over. In binary, you shift left by 1 to move bits over. This makes the "ones" place empty so you can drop a new bit into it.
3. **Combine** (`res | bit`):
You put the bit you just extracted into that empty space you just created in the result.
4. **Discard the Used Bit** (`n >>= 1`):
You shift the original number to the right, effectively throwing away the "last digit" so you can look at the next one in the next loop.

**Simulation**

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize a variable `res` to `0`.
2. Run a loop 32 times (since it's a 32-bit integer).
3. In each iteration:
    * Left-shift `res` by `1` (`res <<= 1`).
    * Extract the last bit of `n` using the bitwise `AND` operator (`n & 1`) and add it to `res`.
    * Right-shift `n` by `1` (`n >>= 1`).
4. After the loop, `res` will contain the reversed bits.

**Note on Signed Integers**: In C++, bitwise operations on signed integers (especially right shifts) can behave differently depending on the compiler (arithmetic vs. logical shift). For competitive programming, it is safer to treat the input as an `unsigned int` during the reversal process to ensure bits are shifted in as 0s.

**Complexity**

- Time Complexity: $O(1)$.
    - While we use a loop, it always runs exactly 32 times regardless of the input value.
- Space Complexity: $O(1)$.
    - We only use a single variable res to store the result.

---

_Explanation source: [original post](https://leetcode.com/problems/reverse-bits/solutions/7582593/)_

```java
import java.util.*;

public class Solution0190_ReverseBits_Approach1 {
    public int reverseBits(int n) {
        int res = 0;
        for (int i = 0; i < 32; i++) {
            res <<= 1;
            res |= (n & 1);
            n >>>= 1;
        }
        return res;
    }
}
```

### 💡 Approach 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0190_ReverseBits_Approach2.java`](./Solution0190_ReverseBits_Approach2.java)

#### 📝 Explanation

**Approach**

1. **Bit Manipulation**:
   - Extract each bit from the input number \( n \) starting from the least significant bit (LSB) to the most significant bit (MSB).
   - Place the extracted bit in the reversed position in the output number.
   - Use left and right shifts to move bits appropriately.

2. **Iterative Steps**:
   - Start with an output value initialized to `0`.
   - For each bit position \( i \) in the 32-bit number:
     - Extract the \( i \)-th bit of \( n \) using a bitwise AND with a mask (`n & 1`).
     - Append this bit to the reversed position in the output by left-shifting the output and adding the extracted bit.
     - Right-shift \( n \) by 1 to process the next bit.
   - Repeat this for all 32 bits.

---

**Algorithm**

1. Initialize `result = 0`.
2. For 32 iterations:
   - Extract the least significant bit (LSB) of \( n \): `bit = n & 1`.
   - Append this bit to `result`: `result = (result << 1) | bit`.
   - Right-shift \( n \): `n = n >> 1`.
3. Return `result`.

---

**Complexity Analysis**

- **Time Complexity**:  O(32)  =  O(1) , since the number of bits is fixed at 32.
- **Space Complexity**:  O(1) , as no additional data structures are used.

---

**Code Implementation**

**C++**

---

**Java**

---

**Python 3**

---

**Examples**

**Example 1**

**Input**: `n = 00000010100101000001111010011100`
**Steps**:
- Input decimal: `43261596`.
- Reverse the bits: `00111001011110000010100101000000`.
- Output decimal: `964176192`.
**Output**: `964176192`.

---

**Example 2**

**Input**: `n = 11111111111111111111111111111101`
**Steps**:
- Input decimal: `4294967293`.
- Reverse the bits: `10111111111111111111111111111111`.
- Output decimal: `3221225471`.
**Output**: `3221225471`.

---

**Edge Cases**

1. **All Zeros**: Input `n = 0` results in `0`.
2. **All Ones**: Input `n = 2^32 - 1` (all bits set) results in `2^32 - 1`.
3. **Single Bit Set**: Input like `n = 1` or `n = 2^31` tests proper reversal of single bits.

_Explanation source: [original post](https://leetcode.com/problems/reverse-bits/solutions/6090454/)_

```java
import java.util.*;

public class Solution0190_ReverseBits_Approach2 {
    public int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            int bit = n & 1;          // Extract the least significant bit
            result = (result << 1) | bit; // Append the bit to the result
            n = n >>> 1;             // Unsigned right-shift
        }
        return result;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0190_ReverseBits_Approach3.java`](./Solution0190_ReverseBits_Approach3.java)

```java
import java.util.*;

public class Solution0190_ReverseBits_Approach3 {

    // you need treat n as an unsigned value
    public int reverseBits(int n) {
        int ans = 0;

        for (int i = 0; i < 32; i++) {
            ans <<= 1;
            ans |= (n & 1);
            n >>= 1;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0190_ReverseBits_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0190_reverse_bits/java/Solution0190_ReverseBits_Approach1Test.java)
- [`Solution0190_ReverseBits_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0190_reverse_bits/java/Solution0190_ReverseBits_Approach2Test.java)
- [`Solution0190_ReverseBits_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0190_reverse_bits/java/Solution0190_ReverseBits_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

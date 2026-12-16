<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1545 — Find Kth Bit in Nth Binary String

### *Strings · String, Recursion, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1545** | 🟡 Medium | String, Recursion, Simulation | [`Solution1545_FindKthBitInNthBinaryString_Approach1.java`](./Solution1545_FindKthBitInNthBinaryString_Approach1.java) · [`Solution1545_FindKthBitInNthBinaryString_Approach2.java`](./Solution1545_FindKthBitInNthBinaryString_Approach2.java) · [`Solution1545_FindKthBitInNthBinaryString_Approach3.java`](./Solution1545_FindKthBitInNthBinaryString_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-kth-bit-in-nth-binary-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two positive integers `n` and `k`, the binary string `S_n` is formed as follows:

  * `S_1 = "0"`
  * `S_i = S_i - 1 + "1" + reverse(invert(S_i - 1))` for `i > 1`



Where `+` denotes the concatenation operation, `reverse(x)` returns the reversed string `x`, and `invert(x)` inverts all the bits in `x` (`0` changes to `1` and `1` changes to `0`).

For example, the first four strings in the above sequence are:

  * `S_1 = "0"`
  * `S_2 = "0**1** 1"`
  * `S_3 = "011**1** 001"`
  * `S_4 = "0111001**1** 0110001"`



Return _the_ `k^th` _bit_ _in_ `S_n`. It is guaranteed that `k` is valid for the given `n`.

**Example 1:**
    
    
    **Input:** n = 3, k = 1
    **Output:** "0"
    **Explanation:** S_3 is "**_0_** 111001".
    The 1^st bit is "0".
    

**Example 2:**
    
    
    **Input:** n = 4, k = 11
    **Output:** "1"
    **Explanation:** S_4 is "0111001101** _1_** 0001".
    The 11^th bit is "1".
    

**Constraints:**

  * `1 <= n <= 20`
  * `1 <= k <= 2^n - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1545_FindKthBitInNthBinaryString_Approach1.java`](./Solution1545_FindKthBitInNthBinaryString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83C\uDF1F Access Daily LeetCode Solutions Repo :** [click here](https://github.com/withaarzoo/LeetCode-Solutions)**

---

**Intuition**

When solving this problem, I first observed the pattern in the generation of binary strings. Each binary string is constructed recursively by adding a "1" in the middle and concatenating an inverted and reversed version of the previous string. This structure is symmetric, which leads us to a more efficient approach than generating the whole string. Instead of generating the string explicitly, we can use recursion to directly compute the value of the k-th bit by understanding its position relative to the midpoint of the string.

---

**Approach**

1. **Recursive Structure**: We know that each string is formed from the previous one. For any string `Sn`, it has a clear midpoint (at index `2^(n-1)`). The second half of the string is the inverted and reversed version of the first half.

2. **Base Case**: When `n = 1`, the string is "0", so the first bit is always "0".

3. **Recursion**:
   - If `k` is the middle bit, return \'1\' since that\u2019s how the binary string is defined.
   - If `k` is in the first half of the string, it directly corresponds to a position in the previous string `Sn-1`.
   - If `k` is in the second half, find its corresponding position in the first half of `Sn-1`, then invert the result.

This approach avoids generating the string explicitly, instead using recursive calls to efficiently determine the k-th bit.

---

**Complexity**

- **Time complexity**: The time complexity is $$O(n)$$ because we recursively reduce the problem size with each step by one level.

- **Space complexity**: The space complexity is $$O(n)$$ due to the recursion stack.

---

**Step-by-Step Detailed Explanation**

1. **Base Case**:
   - If `n == 1`, the string is "0", so if `k == 1`, return \'0\'.

2. **Length Calculation**:
   - For each level `n`, the length of the string is `2^n - 1`. This is calculated as `1 << n` (left shift operation to calculate 2^n).

3. **Middle Element**:
   - The middle element of Sn is at the position `mid = length / 2 + 1`. If `k` equals `mid`, return \'1\' because the middle bit is always \'1\'.

4. **First Half**:
   - If `k` is less than `mid`, it means that the bit lies in the first half of the string, so we recurse into `Sn-1` with the same `k`.

5. **Second Half**:
   - If `k` is greater than `mid`, it lies in the second half, which is the reversed and inverted version of the first half. To find the corresponding bit, we recursively check the bit in the first half and invert it.

---

_Explanation source: [original post](https://leetcode.com/problems/find-kth-bit-in-nth-binary-string/solutions/5934232/)_

```java
import java.util.*;

public class Solution1545_FindKthBitInNthBinaryString_Approach1 {

    public char findKthBit(int n, int k) {
        StringBuilder sequence = new StringBuilder("0");

        // Generate sequence until we have enough elements or reach nth iteration
        for (int i = 1; i < n && k > sequence.length(); ++i) {
            sequence.append('1');

            // Append the inverted and reversed part of the existing sequence
            for (int j = sequence.length() - 2; j >= 0; --j) {
                char invertedBit = (sequence.charAt(j) == '1') ? '0' : '1';
                sequence.append(invertedBit);
            }
        }

        // Return the kth bit
        return sequence.charAt(k - 1);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1545_FindKthBitInNthBinaryString_Approach2.java`](./Solution1545_FindKthBitInNthBinaryString_Approach2.java)

```java
import java.util.*;

public class Solution1545_FindKthBitInNthBinaryString_Approach2 {

    public char findKthBit(int n, int k) {
        // Base case: for S1, return '0'
        if (n == 1) return '0';

        // Calculate the length of Sn
        int len = 1 << n; // Equivalent to 2^n

        // If k is in the first half of the string, recurse with n-1
        if (k < len / 2) {
            return findKthBit(n - 1, k);
        }
        // If k is exactly in the middle, return '1'
        else if (k == len / 2) {
            return '1';
        }
        // If k is in the second half of the string
        else {
            // Find the corresponding bit in the first half and invert it
            char correspondingBit = findKthBit(n - 1, len - k);
            return (correspondingBit == '0') ? '1' : '0';
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1545_FindKthBitInNthBinaryString_Approach3.java`](./Solution1545_FindKthBitInNthBinaryString_Approach3.java)

```java
import java.util.*;

public class Solution1545_FindKthBitInNthBinaryString_Approach3 {

    public char findKthBit(int n, int k) {
        int invertCount = 0;
        int len = (1 << n) - 1; // Length of Sn is 2^n - 1

        while (k > 1) {
            // If k is in the middle, return based on inversion count
            if (k == len / 2 + 1) {
                return invertCount % 2 == 0 ? '1' : '0';
            }

            // If k is in the second half, invert and mirror
            if (k > len / 2) {
                k = len + 1 - k; // Mirror position
                invertCount++; // Increment inversion count
            }

            len /= 2; // Reduce length for next iteration
        }

        // For the first position, return based on inversion count
        return invertCount % 2 == 0 ? '0' : '1';
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1545_FindKthBitInNthBinaryString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1545_find_kth_bit_in_nth_binary_string/java/Solution1545_FindKthBitInNthBinaryString_Approach1Test.java)
- [`Solution1545_FindKthBitInNthBinaryString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1545_find_kth_bit_in_nth_binary_string/java/Solution1545_FindKthBitInNthBinaryString_Approach2Test.java)
- [`Solution1545_FindKthBitInNthBinaryString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1545_find_kth_bit_in_nth_binary_string/java/Solution1545_FindKthBitInNthBinaryString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

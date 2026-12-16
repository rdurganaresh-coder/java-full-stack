<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1680 — Concatenation of Consecutive Binary Numbers

### *Bit Manipulation & Math · Math, Bit Manipulation, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1680** | 🟡 Medium | Math, Bit Manipulation, Simulation | [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1.java`](./Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1.java) · [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2.java`](./Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2.java) · [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach3.java`](./Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach3.java) | [Open Problem](https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _the**decimal value** of the binary string formed by concatenating the binary representations of _`1` _to_`n` _in order,**modulo**_`10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 1
    **Explanation:** "1" in binary corresponds to the decimal value 1. 
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** 27
    **Explanation:** In binary, 1, 2, and 3 corresponds to "1", "10", and "11".
    After concatenating them, we have "11011", which corresponds to the decimal value 27.
    

**Example 3:**
    
    
    **Input:** n = 12
    **Output:** 505379714
    **Explanation** : The concatenation results in "1101110010111011110001001101010111100".
    The decimal value of that is 118505380540.
    After modulo 10^9 + 7, the result is 505379714.
    

**Constraints:**

  * `1 <= n <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Efficient Binary Concatenation Using Bit Manipulation and Power-of-Two Bit Tracking — [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1.java`](./Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1.java)

#### 📝 Explanation

**Intuition**

Instead of actually building the binary string (which would be too large), we simulate concatenation using bit manipulation. When appending a number i to the current result, we left shift the result by the number of bits in i and then add i.

**Approach**

1. Maintain a variable `bits` representing the number of bits in the current number i.
2. The number of bits increases only when i is a power of 2.
3. Detect power of 2 using `(i & (i-1)) == 0`.
4. For each i from 1 to n:

   * If i is a power of 2, increment bits.
   * Left shift the result by bits and OR with i.
   * Take modulo to avoid overflow.

Small explanation for `(i & (i-1)) == 0`:
A power of 2 has only one set bit in binary. Subtracting 1 flips that bit and all bits to its right. Performing AND between i and i-1 results in 0 only for powers of 2.

**Complexity**

* Time complexity: O(n)
* Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/solutions/7613775/)_

```java
import java.util.*;

public class Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1 {
    public int concatenatedBinary(int n) {
        final int MOD = 1_000_000_007;
        long res = 0;
        int bits = 0;

        for(int i=1; i<=n; i++){
            if((i & (i-1)) == 0) bits++;
            res = ((res<<bits) | i) % MOD;
        }
        return (int)res;
    }
}
```

### 💡 Approach 2: 💯 100% Performance – Clean Bit Manipulation Explanation — [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2.java`](./Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2.java)

#### 📝 Explanation

**Intuition**

- Convert numbers from 1 to n into binary
- Concatenate them in order
- Return the result modulo 1e9 + 7
- Instead of actually creating a huge binary string (which would be slow and memory heavy), we can use bit manipulation.

**Approach**

- Initialize ans = 0
- Loop from 1 → n
- For each number:
  - Calculate how many bits it has
  - Left shift ans by that many bits
  - Add the number
  - Take modulo

**Complexity**

- Time complexity: O(n)

- Space complexity: O(1)

**PLZ UP-VOTE!!**

_Explanation source: [original post](https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/solutions/7614314/)_

```java
import java.util.*;

public class Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2 {
  public int concatenatedBinary(int n) {
    final int MOD = 1_000_000_007;
    long ans = 0;

    for (int i = 1; i <= n; ++i)
      ans = ((ans << numberOfBits(i)) % MOD + i) % MOD;

    return (int) ans;
  }

  private int numberOfBits(int n) {
    return (int) (Math.log(n) / Math.log(2)) + 1;
  }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach3.java`](./Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We need to form one big binary number by writing down the binary representations of all integers from **1** to **n** consecutively. Then we return that huge number modulo $$(10^9 + 7)$$. For example, if n = 3, we combine "1" + "10" + "11" to get "11011", which is 27 in decimal, and 27 mod $$(10^9+7)$$ is just 27. But as n grows, the number becomes astronomically large—so we can’t just build the whole string and parse it; we have to compute the result step by step using modulo arithmetic.

**Key Insight:** Instead of constructing the entire binary string, we can build the number incrementally. When we append a new binary representation, we are effectively shifting the current result left by the length of that new binary part and then adding the new integer. The tricky part is knowing how many bits to shift—that’s exactly the number of bits in the binary representation of the next number.

---

We can track the current result as a `long` (to avoid overflow) and update it as we go. At each step `i` from 1 to n:

- Find the bit-length of `i` (the number of bits needed to write `i` in binary).
- Shift the current result left by that many bits.
- Add `i` (the new number) using bitwise OR.
- Immediately take modulo $$(10^9+7)$$ to keep numbers manageable.

But counting bits for every `i` using `Integer.numberOfLeadingZeros` is fast, yet there's an even clever observation: the bit-length only increases when `i` is a power of two. So we can maintain a counter `bits` that increments whenever we hit a power of two. That’s what `(i & (i - 1)) == 0` does—it’s a classic check for powers of two.

---

**EXAMPLES OF WORK**

**💠 **Example 1: n = 3**

Result: 27

**💠 **Example 2: n = 4**

Manually check: "1"+"10"+"11"+"100" = "11011100" = 220 in decimal. Works.

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: INITIALIZATION</span>**

**What's happening here:**
- `MOD` is the constant $$(10^9+7)$$, a common prime used in programming problems to keep numbers within range.
- `bits` is a counter that holds the number of bits in the binary representation of the next integer we are about to append. We'll update it only when we encounter a power of two.
- `res` is our running result. We use `long` (64 bits) because even after modulo, intermediate shifts could temporarily exceed 32 bits. But since we take modulo after each step, it stays safely within `long` range.

---

**<span style="color:#1E90FF">STEP 2: LOOP OVER EACH NUMBER</span>**

**What's happening here:**
- We iterate over each integer that will be concatenated. Starting at 1 because the problem says from 1 to n (not 0).

---

**<span style="color:#1E90FF">STEP 3: CHECK IF WE NEED TO INCREASE BIT LENGTH</span>**

**The trick explained:**
- This condition is a well-known bitwise check for powers of two. For example, `4 & 3 = 0`, `8 & 7 = 0`, while non-powers like `5 & 4 = 4` (non-zero). When `i` is a power of two, its binary representation has exactly one '1'. Subtracting 1 flips all lower bits to 1, and the AND yields zero.
- Why do we only increment here? Because the number of bits needed to represent `i` in binary is exactly `floor(log2(i)) + 1`. That number increases only when `i` crosses a power-of-two boundary. For instance:
  - 1 (bits=1), 2 (bits=2), 3 (bits=2), 4 (bits=3), 5–7 (bits=3), 8 (bits=4), etc.
- So instead of computing bit-length for every i (which is still fast but costs a method call), we just keep a counter and bump it when we hit a power of two. This is a optimization that makes the loop even faster.

---

**<span style="color:#1E90FF">STEP 4: CONCATENATE THE BINARY REPRESENTATION OF i</span>**

**What's happening here:**
- `res << bits` shifts the current number left by `bits` positions, effectively appending `bits` zeros to its binary representation. This creates space for the new bits.
- `| i` then places the binary of `i` into those lower bits. Because `i` has exactly `bits` bits (since we updated `bits` appropriately), this is a perfect concatenation.
- We immediately take `% MOD` to keep the number from growing too large. Without modulo, after a few steps the number would exceed the range of `long`. By applying modulo after each concatenation, we ensure it stays bounded.

---

**<span style="color:#1E90FF">STEP 5: RETURN THE RESULT</span>**

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **in-memory db**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/solutions/7614575/)_

```java
import java.util.*;

public class Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach3 {
    public int concatenatedBinary(int n) {
        int MOD = (int)1e9 + 7;  // → the modulus we need to take at the end
        int bits = 0;            // → will store the current bit-length of the next number
        long res = 0;            // → our accumulated result, using long to avoid overflow
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1680_concatenation_of_consecutive_binary_numbers/java/Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1Test.java)
- [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1680_concatenation_of_consecutive_binary_numbers/java/Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2Test.java)
- [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1680_concatenation_of_consecutive_binary_numbers/java/Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

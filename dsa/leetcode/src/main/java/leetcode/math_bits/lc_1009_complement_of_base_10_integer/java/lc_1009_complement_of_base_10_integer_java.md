<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1009 — Complement of Base 10 Integer

### *Bit Manipulation & Math · Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1009** | 🟢 Easy | Bit Manipulation | [`Solution1009_ComplementOfBase10Integer_Approach1.java`](./Solution1009_ComplementOfBase10Integer_Approach1.java) · [`Solution1009_ComplementOfBase10Integer_Approach2.java`](./Solution1009_ComplementOfBase10Integer_Approach2.java) | [Open Problem](https://leetcode.com/problems/complement-of-base-10-integer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **complement** of an integer is the integer you get when you flip all the `0`'s to `1`'s and all the `1`'s to `0`'s in its binary representation.

  * For example, The integer `5` is `"101"` in binary and its **complement** is `"010"` which is the integer `2`.



Given an integer `n`, return _its complement_.

**Example 1:**
    
    
    **Input:** n = 5
    **Output:** 2
    **Explanation:** 5 is "101" in binary, with complement "010" in binary, which is 2 in base-10.
    

**Example 2:**
    
    
    **Input:** n = 7
    **Output:** 0
    **Explanation:** 7 is "111" in binary, with complement "000" in binary, which is 0 in base-10.
    

**Example 3:**
    
    
    **Input:** n = 10
    **Output:** 5
    **Explanation:** 10 is "1010" in binary, with complement "0101" in binary, which is 5 in base-10.
    

**Constraints:**

  * `0 <= n < 10^9`



**Note:** This question is the same as 476: <https://leetcode.com/problems/number-complement/>

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Approach | Beats 100% ✨| With Dry Run | — [`Solution1009_ComplementOfBase10Integer_Approach1.java`](./Solution1009_ComplementOfBase10Integer_Approach1.java)

#### 📝 Explanation

**Intuition**

- To flip all bits of `n`, we need a **mask** of all `1`s that's exactly as wide as `n`'s binary representation.
- XORing any bit with `1` flips it — so `n XOR mask` gives us the complement.
- The key insight: `(1 << bit_length) - 1` creates a mask of `bit_length` ones.
- Edge case: `n = 0` has no bits in the usual sense, so its complement is defined as `1`.

---

**Approach**

1. **Handle the edge case:** If `n == 0`, directly return `1` since zero has no set bits and its complement is `1` by definition.

2. **Find the bit length:** Use `__builtin_clz(n)` (count leading zeros) to determine how many bits `n` uses. Since integers are 32-bit, `32 - __builtin_clz(n)` gives the number of significant bits.

3. **Build the mask:** Compute `(1 << bit_length) - 1`. For example, if `n = 5` (`101` in binary, 3 bits), this gives `(1 << 3) - 1 = 7` (`111`), a mask of all ones across those 3 bits.

4. **XOR to flip:** Return `n ^ mask`. Every `1` in `n` becomes `0` and every `0` becomes `1`, which is exactly the complement.

**Dry Run (n = 10):**
- Binary of 10 = `1010` → 4 bits
- `__builtin_clz(10)` = 28 → bit length = `32 - 28 = 4`
- mask = `(1 << 4) - 1 = 15` = `1111`
- `10 ^ 15` = `1010 ^ 1111` = `0101` = **5** ✓

---

**Complexity**

- Time complexity: $$O(1)$$ — all operations (clz, shift, XOR) are constant time on fixed-width integers.

- Space complexity: $$O(1)$$ — only a single integer mask is used, no extra data structures.

---

_Explanation source: [original post](https://leetcode.com/problems/complement-of-base-10-integer/solutions/7640039/)_

```java
import java.util.*;

// Added using AI
public class Solution1009_ComplementOfBase10Integer_Approach1 {
    public int bitwiseComplement(int n) {
        if (n == 0) return 1;
        int mask = (1 << (32 - Integer.numberOfLeadingZeros(n))) - 1;
        return n ^ mask;
    }
}
```

### 💡 Approach 2: 🔥🍥 NARUTO BEATS 100% VIDEO SEE IT IN ACTION 🔥🍥 — [`Solution1009_ComplementOfBase10Integer_Approach2.java`](./Solution1009_ComplementOfBase10Integer_Approach2.java)

#### 📝 Explanation

<!-- Site -->
**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/1009-complement-of-base-10-integer) 🔗**

[](https://code-crusaders-leetcode.vercel.app/potd/1009-complement-of-base-10-integer)

- [potd/1009-complement-of-base-10-integer](https://code-crusaders-leetcode.vercel.app/potd/1009-complement-of-base-10-integer) 👈🔗 -->

---
---

**🍥 [Naruto Analogy - For People Who Like It!](https://www.youtube.com/watch?v=R9EGLBo3zbk)**

> Skip if not interested!

**Yin–Yang Chakra Control ☯️**

<details>
<summary> 👈 Tap to open </summary>

<br>

During advanced training, **Naruto Uzumaki** learns about **Yin–Yang Release** from **Kakashi Hatake**.

Kakashi explains:

> Every chakra state has an **opposite balance**.

If one side is active…

The opposite state becomes

Naruto notices something.

Instead of changing each chakra point manually…

he can **invert the whole balance at once**.

Every Yang becomes Yin.
Every Yin becomes Yang.

And that is exactly what the algorithm does.

Which flips every bit **in one operation**.

</details>

---
---

**[What Are We Actually Doing?](https://www.youtube.com/watch?v=R9EGLBo3zbk)**

<!-- >Tap the title to understand quickly 👆 -->

We are given an integer

Goal

Example

Binary

Flip bits

Result

---

**[Key Insight](https://www.youtube.com/watch?v=R9EGLBo3zbk)**

Flipping a bit means

| Bit | XOR 1 | Result |
|---|---|---|
| 0 | ^1 | 1 |
| 1 | ^1 | 0 |

So to flip **every bit** we create a mask of **all 1s**.

Then

---

**[Pattern](https://www.youtube.com/watch?v=R9EGLBo3zbk)**

| Signal | Technique |
|---|---|
flip all bits | XOR
binary manipulation | bit operations
same bit length | all-ones mask
constant time | bit tricks

Pattern → **XOR with All-Ones Mask**

---

**[Example + Bit Idea](https://www.youtube.com/watch?v=R9EGLBo3zbk)**

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/1009-complement-of-base-10-integer)**

Input

Binary

**Step 1 — find bit length**

**Step 2 — build mask**

Visual

| value | binary |
|---|---|
| n | 1010 |
| mask | 1111 |

**Step 3 — XOR**

Result

So

---

**Why the Mask Trick Is Important**

Naive idea

Operations

But we can do everything in **one operation**

Mask generation

So complexity becomes

---

**[Code](https://www.youtube.com/watch?v=R9EGLBo3zbk)**

---

**[Complexity](https://www.youtube.com/watch?v=R9EGLBo3zbk)**

| Metric | Value |
|------|------|
| Time | **O(1)** |
| Space | **O(1)** |

Operations used

All are **constant time**.

---

**[Recap](https://www.youtube.com/watch?v=R9EGLBo3zbk)**

Core idea

Formula

Pattern name

---

|---|
|  |

_Explanation source: [original post](https://leetcode.com/problems/complement-of-base-10-integer/solutions/7640031/)_

```java
import java.util.*;

public class Solution1009_ComplementOfBase10Integer_Approach2 {

    public int bitwiseComplement(int n) {

        if(n==0) return 1;

        int bits = (int)(Math.log(n)/Math.log(2)) + 1;
        int mask = (1<<bits) - 1;

        return n ^ mask;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1009_ComplementOfBase10Integer_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1009_complement_of_base_10_integer/java/Solution1009_ComplementOfBase10Integer_Approach1Test.java)
- [`Solution1009_ComplementOfBase10Integer_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1009_complement_of_base_10_integer/java/Solution1009_ComplementOfBase10Integer_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

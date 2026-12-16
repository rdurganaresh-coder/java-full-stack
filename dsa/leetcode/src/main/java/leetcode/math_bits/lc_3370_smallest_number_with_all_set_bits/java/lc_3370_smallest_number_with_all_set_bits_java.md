<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3370 — Smallest Number With All Set Bits

### *Bit Manipulation & Math · Math, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3370** | 🟢 Easy | Math, Bit Manipulation | [`Solution3370_SmallestNumberWithAllSetBits_Approach1.java`](./Solution3370_SmallestNumberWithAllSetBits_Approach1.java) · [`Solution3370_SmallestNumberWithAllSetBits_Approach2.java`](./Solution3370_SmallestNumberWithAllSetBits_Approach2.java) · [`Solution3370_SmallestNumberWithAllSetBits_Approach3.java`](./Solution3370_SmallestNumberWithAllSetBits_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-number-with-all-set-bits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a _positive_ number `n`.

Return the **smallest** number `x` **greater than** or **equal to** `n`, such that the binary representation of `x` contains only set bits

**Example 1:**

**Input:** n = 5

**Output:** 7

**Explanation:**

The binary representation of 7 is `"111"`.

**Example 2:**

**Input:** n = 10

**Output:** 15

**Explanation:**

The binary representation of 15 is `"1111"`.

**Example 3:**

**Input:** n = 3

**Output:** 3

**Explanation:**

The binary representation of 3 is `"11"`.

**Constraints:**

  * `1 <= n <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3370_SmallestNumberWithAllSetBits_Approach1.java`](./Solution3370_SmallestNumberWithAllSetBits_Approach1.java)

```java
import java.util.*;

public class Solution3370_SmallestNumberWithAllSetBits_Approach1 {

    public int smallestNumber(int n) {
        int x = 1;
        while (x < n) {
            x = x * 2 + 1;
        }
        return x;
    }
}
```

### 💡 Approach 2: 100% Beats ❌ You don't understand? You'll understand NOW! ✅ Java\C++ — [`Solution3370_SmallestNumberWithAllSetBits_Approach2.java`](./Solution3370_SmallestNumberWithAllSetBits_Approach2.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

> 🎯 Java Solutions Only - My main language for Solving Leetcode Problems

---

**Approach**

**THE ESSENCE OF THE PROBLEM**

We need to find the smallest number greater than or equal to `n` where all bits in its binary representation are `1`. These numbers follow a specific pattern: they're always one less than a power of two.

**Key Insight:** Numbers with all bits set to `1` are exactly the numbers where `x & (x + 1) == 0`. This happens because when you add 1 to such a number, it becomes a clean power of two with a single `1` bit.

---

**EXAMPLES OF WORK**

**Example 1**

**Analysis:**
- Binary of 5: `101` (not all ones)
- Check 5: `5 & 6 = 101 & 110 = 100` ≠ 0 → continue
- Check 6: `6 & 7 = 110 & 111 = 110` ≠ 0 → continue
- Check 7: `7 & 8 = 0111 & 1000 = 0000` = 0 ✓
- **Answer:** 7

**Example 2**

**Analysis:**
- Binary of 10: `1010` (not all ones)
- Check 10: `10 & 11 = 1010 & 1011 = 1010` ≠ 0
- Continue until 15: `15 & 16 = 1111 & 10000 = 0000` = 0 ✓
- **Answer:** 15

**Example 3**

**Analysis:**
- Binary of 3: `11` (already all ones)
- Check 3: `3 & 4 = 11 & 100 = 000` = 0 ✓
- **Answer:** 3
---

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:red">STEP 1: INITIALIZATION</span>**

**What's going on here:**
- We start the search with the number `n` itself, because we need to find a number **greater than or equal to** n
- If n already satisfies the condition, we will return it immediately

**Simply speaking:** We start with the number that we were given, and we will slowly increase until we find the right one.

---

**<span style="color:red">STEP 2: THE CORE CHECKING LOGIC LOGIC</span>**

**The gist here is in the condition `(x & (x + 1)) != 0`:**

**Why does it work?:**
- When a number consists of all units, for example `7 (111)`, then `x + 1 = 8 (1000)`
- `111 & 1000 = 0000` = 0
- If there is at least one zero in the number, for example `5 (101)`, then `x + 1 = 6 (110)`
- `101 & 110 = 100` ≠ 0

**As if:** Imagine that the bits are light bulbs in a garland. We are looking for a garland where all the lights are on. When we add another light bulb `(x + 1)`, if the old garland was fully lit, then the new one will have only one light bulb lit at the very beginning.

---

**<span style="color:red">STEP 3: RETURNING THE RESULT</span>**

**What's going on:**
- As soon as the condition `(x & (x + 1)) == 0` is satisfied, we exit the loop.
- This means that we have found the smallest number ≥ n, where all the bits are 1

**Simply speaking:** We just go up the numbers until we come across that "all-one" number.

---

---
**💡 *Want to go deeper?**

**In my Telegram, I cover**

 • System architecture and low-level concepts
 • Principles of security and cryptography
 • How to apply algorithms in real-world projects
 • Documenting the journey of creating a social network from scratch

**I am writing almost the entire system from scratch to ensure maximum security and complete control. I am creating a closed ecosystem without external dependencies.**

**♦️ I am writing DETAILED guides on various topics.**

**🔗 [Telegram(Rus)](https://t.me/dima853_code) | 🔗 [Telegram(Eng)](https://t.me/dima853_eng)**

_Explanation source: [original post](https://leetcode.com/problems/smallest-number-with-all-set-bits/solutions/7309839/)_

```java
import java.util.*;

public class Solution3370_SmallestNumberWithAllSetBits_Approach2 {
    public int smallestNumber(int n) {
        int x = n;
        while ((x & (x + 1)) != 0){
            x++;
        }
        
        return x;
    }
}
```

### 💡 Approach 3: Mersenne Numbers — [`Solution3370_SmallestNumberWithAllSetBits_Approach3.java`](./Solution3370_SmallestNumberWithAllSetBits_Approach3.java)

#### 📝 Explanation

**🚀 Approach**

---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-number-with-all-set-bits/solutions/7309201/)_

```java
import java.util.*;

public class Solution3370_SmallestNumberWithAllSetBits_Approach3 {
    public int smallestNumber(int n) {
        for (int i = 0; i <= n; i++) {
            int z = 1 << i;
            if (z > n) return z - 1;
        }
        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3370_SmallestNumberWithAllSetBits_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3370_smallest_number_with_all_set_bits/java/Solution3370_SmallestNumberWithAllSetBits_Approach1Test.java)
- [`Solution3370_SmallestNumberWithAllSetBits_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3370_smallest_number_with_all_set_bits/java/Solution3370_SmallestNumberWithAllSetBits_Approach2Test.java)
- [`Solution3370_SmallestNumberWithAllSetBits_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3370_smallest_number_with_all_set_bits/java/Solution3370_SmallestNumberWithAllSetBits_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

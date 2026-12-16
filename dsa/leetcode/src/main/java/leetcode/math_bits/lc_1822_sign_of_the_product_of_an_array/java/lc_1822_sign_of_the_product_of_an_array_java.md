<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1822 — Sign of the Product of an Array

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1822** | 🟢 Easy | Array, Math | [`Solution1822_SignOfTheProductOfAnArray_Approach1.java`](./Solution1822_SignOfTheProductOfAnArray_Approach1.java) · [`Solution1822_SignOfTheProductOfAnArray_Approach2.java`](./Solution1822_SignOfTheProductOfAnArray_Approach2.java) · [`Solution1822_SignOfTheProductOfAnArray_Approach3.java`](./Solution1822_SignOfTheProductOfAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/sign-of-the-product-of-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Implement a function `signFunc(x)` that returns:

  * `1` if `x` is positive.
  * `-1` if `x` is negative.
  * `0` if `x` is equal to `0`.



You are given an integer array `nums`. Let `product` be the product of all values in the array `nums`.

Return `signFunc(product)`.

**Example 1:**
    
    
    **Input:** nums = [-1,-2,-3,-4,3,2,1]
    **Output:** 1
    **Explanation:** The product of all values in the array is 144, and signFunc(144) = 1
    

**Example 2:**
    
    
    **Input:** nums = [1,5,0,2,-3]
    **Output:** 0
    **Explanation:** The product of all values in the array is 0, and signFunc(0) = 0
    

**Example 3:**
    
    
    **Input:** nums = [-1,1,-1,1,-1]
    **Output:** -1
    **Explanation:** The product of all values in the array is -1, and signFunc(-1) = -1
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `-100 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1822_SignOfTheProductOfAnArray_Approach1.java`](./Solution1822_SignOfTheProductOfAnArray_Approach1.java)

```java
import java.util.*;

public class Solution1822_SignOfTheProductOfAnArray_Approach1 {
    public int arraySign(int[] nums) {
        int countNegativeNumbers = 0;
        for (int num : nums) {
            if (num == 0) {
                return 0;
            }
            if (num < 0) {
                countNegativeNumbers++;
            }
        }

        return countNegativeNumbers % 2 == 0 ? 1 : -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1822_SignOfTheProductOfAnArray_Approach2.java`](./Solution1822_SignOfTheProductOfAnArray_Approach2.java)

```java
import java.util.*;

public class Solution1822_SignOfTheProductOfAnArray_Approach2 {
    public int arraySign(int[] nums) {
        int sign = 1;
        for (int num : nums) {
            if (num == 0) {
                return 0;
            }
            if (num < 0) {
                sign = -1 * sign;
            }
        }

        return sign;
    }
}
```

### 💡 Approach 3: 😼 An Introduction to XOR (Bit Manipulation): Important Concept Beginner Friendly — [`Solution1822_SignOfTheProductOfAnArray_Approach3.java`](./Solution1822_SignOfTheProductOfAnArray_Approach3.java)

#### 📝 Explanation

**Contents**

- [Problem rehearsal](#problem-rehearsal)
    - [Multiplying signs](#multiplying-signs)
    - [Introduction to XOR](#introduction-to-xor)
    - [Why XOR matters](#why-xor-matters)
- [#1 Counting Negatives](#1-counting-negatives)
    - [Idea 1](#idea-1)
    - [Idea 2](#idea-2)
- [#2 XOR Toggle](#2-xor-toggle)
- [Follow-up questions](#follow-up-questions)

**Problem rehearsal**

The obvious solution is to multiply everything and check the sign of the result. That does not work here. With up to $1000$ values of absolute value up to $100$, the product can reach $100^{1000} = 10^{2000}$. Even a `long` only holds values up to about $9.2 \cdot 10^{18}$.

So we never compute the product. We only need its **sign**, and the sign of a product only depends on the signs of its factors.

**Multiplying signs**

Let's look at every combination of two nonzero numbers:

| $a$ | $b$ | $a \cdot b$ | Example |
| :---: | :---: | :---: | --- |
| $+$ | $+$ | $+$ | $2 \cdot 3 = 6$ |
| $+$ | $-$ | $-$ | $2 \cdot (-3) = -6$ |
| $-$ | $+$ | $-$ | $(-2) \cdot 3 = -6$ |
| $-$ | $-$ | $+$ | $(-2) \cdot (-3) = 6$ |

What we can read from this table:

- Multiplying by a positive number **never** changes the sign.
- Multiplying by a negative number **always** flips the sign.
- Two negatives cancel each other out.

And the special case: anything multiplied by $0$ is $0$, and it stays $0$ no matter what comes after.

So if there is no zero, the product is negative exactly when the number of negative values is **odd**.

**Introduction to XOR**

XOR ("exclusive or", written $\oplus$, and `^` in code) takes two bits and returns $1$ if they are **different**, and $0$ if they are the same:

| $a$ | $b$ | $a \oplus b$ |
| :---: | :---: | :---: |
| $0$ | $0$ | $0$ |
| $0$ | $1$ | $1$ |
| $1$ | $0$ | $1$ |
| $1$ | $1$ | $0$ |

Now replace $+$ with $0$ and $-$ with $1$ in the sign table above. You get exactly the XOR table.

Some properties worth remembering:

- $a \oplus 0 = a$: XOR with $0$ keeps the value (like multiplying by a positive)
- $a \oplus 1$ flips the bit (like multiplying by a negative)
- $a \oplus a = 0$: a value cancels itself (like two negatives)
- Order does not matter: $a \oplus b \oplus c = c \oplus a \oplus b$

So XORing a bit once per negative number gives us the parity of the negative count, which is exactly the sign we are looking for.

**Why XOR matters**

XOR shows up everywhere you need to toggle, cancel, or undo something:

- **Parity and toggling:** tracking whether something happened an odd or even number of times, like in this problem.
- **Finding the odd one out:** in 136 Single Number, every value appears twice except one. XORing everything cancels the pairs and leaves the single value.
- **Error detection and recovery:** parity bits detect flipped bits in transmitted data. RAID 5 stores the XOR of several disks, so if one disk dies, XORing the remaining ones rebuilds it.
- **Cryptography:** stream ciphers and the one time pad encrypt by XORing the message with a key. Since $(m \oplus k) \oplus k = m$, XORing with the same key decrypts it again.
- **Hashing:** chess engines use Zobrist hashing, where moving a piece means XORing its key out of the old square and into the new one.
- **Range queries:** prefix XOR arrays answer "XOR of a subarray" in $O(1)$, just like prefix sums do for sums.

**1 Counting Negatives**

Following the rehearsal, we skip positives, return `0` as soon as we see a zero, and count the negatives. An odd count means a negative product.

- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$

**Idea 1**

We never use the exact count. We only care whether it is even or odd. So instead of counting and checking at the end, we can track the sign of the product directly and flip it on every negative, which is exactly what multiplying by $-1$ does:

This is Hint 2 in action: every value is treated as $1$ or $-1$, so the running product can never overflow. Time and space stay $O(n)$ and $O(1)$.

**Idea 2**

`r` only ever holds two values, $1$ or $-1$. A two state value that flips on certain events is exactly what XOR does, as we saw in the rehearsal.

So we store $0$ for "positive so far" and $1$ for "negative so far", and flip it with `neg ^= 1`. At the end we map it back: $0 \to 1$ and $1 \to -1$.

| `c` | $-1$ | $1$ | $-1$ | $1$ | $-1$ |
| --- | :---: | :---: | :---: | :---: | :---: |
| `neg` | $1$ | $1$ | $0$ | $0$ | $1$ |

`neg` ends at $1$, so the answer is $-1$.

_Note: In most langs, a `boolean` flag with `sign ^= true` works too. We use an `int` because TypeScript does not allow `^` on booleans, and JavaScript would silently turn the boolean into a number. With $0$ and $1$ the code is identical in all 5 languages._

**2 XOR Toggle**

- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$

**Follow-up questions**

Wanna practice these concepts? Try one of these questions:
 - [136. Single Number](https://leetcode.com/problems/single-number?envType=problem-list-v2&envId=0eprpq4v)
 - [389. Find the Difference](https://leetcode.com/problems/find-the-difference?envType=problem-list-v2&envId=0eprpq4v)
 - [1720. Decode XORed Array](https://leetcode.com/problems/decode-xored-array?envType=problem-list-v2&envId=0eprpq4v)

Or check out my XOR practice list (feel free to recommend additions):
-> [XOR Practice Playlist](https://leetcode.com/problem-list/0eprpq4v/)

---

_Note: Part of this solution were made using AI for code translation and finding examples for "Why XOR matters". I still put a lof of effort into solutions. Feel free to check out my other ones._

**Please Upvote**

_It helps a lot_

(Or give Feedback)

_Explanation source: [original post](https://leetcode.com/problems/sign-of-the-product-of-an-array/solutions/8541321/)_

```java
import java.util.*;

public class Solution1822_SignOfTheProductOfAnArray_Approach3 {
    public int arraySign(int[] nums) {
        int neg = 0;
        for (int c : nums) {
            if (c == 0) return 0;
            if (c < 0) neg++;
        }
        return neg % 2 == 0 ? 1 : -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1822_SignOfTheProductOfAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1822_sign_of_the_product_of_an_array/java/Solution1822_SignOfTheProductOfAnArray_Approach1Test.java)
- [`Solution1822_SignOfTheProductOfAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1822_sign_of_the_product_of_an_array/java/Solution1822_SignOfTheProductOfAnArray_Approach2Test.java)
- [`Solution1822_SignOfTheProductOfAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1822_sign_of_the_product_of_an_array/java/Solution1822_SignOfTheProductOfAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

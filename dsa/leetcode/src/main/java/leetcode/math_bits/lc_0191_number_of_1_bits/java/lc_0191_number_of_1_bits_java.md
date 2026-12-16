<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #191 — Number of 1 Bits

### *Bit Manipulation & Math · Divide and Conquer, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#191** | 🟢 Easy | Divide and Conquer, Bit Manipulation | [`Solution0191_NumberOf1Bits_Approach1.java`](./Solution0191_NumberOf1Bits_Approach1.java) · [`Solution0191_NumberOf1Bits_Approach2.java`](./Solution0191_NumberOf1Bits_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-1-bits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer `n`, write a function that returns the number of set bits in its binary representation (also known as the [Hamming weight](http://en.wikipedia.org/wiki/Hamming_weight)).

**Example 1:**

**Input:** n = 11

**Output:** 3

**Explanation:**

The input binary string **1011** has a total of three set bits.

**Example 2:**

**Input:** n = 128

**Output:** 1

**Explanation:**

The input binary string **10000000** has a total of one set bit.

**Example 3:**

**Input:** n = 2147483645

**Output:** 30

**Explanation:**

The input binary string **1111111111111111111111111111101** has a total of thirty set bits.

**Constraints:**

  * `1 <= n <= 2^31 - 1`



**Follow up:** If this function is called many times, how would you optimize it?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Use bitwise AND 1(= & 1) — [`Solution0191_NumberOf1Bits_Approach1.java`](./Solution0191_NumberOf1Bits_Approach1.java)

#### 📝 Explanation

**Intuition**

Use bitwise AND 1(= & 1)

---

**Solution Video**

**[⭐️ Number of 1 Bits video is available from here](https://youtu.be/3Vv1jvWc6eg)**

■ Timeline of the video

`0:03` Right shift
`1:36` Bitwise AND
`3:09` Demonstrate how it works
`6:03` Coding
`6:38` Time Complexity and Space Complexity

Thank you for your support!

---

**Approach**

**How we think about a solution**

We have a constraint saying "The input must be a binary string of length 32.", so we loop `32` time at most.

In the loops, we perform a right bit shift.

Look at my Python solution code.

What is `n >> i`?

This means we shift a bit `i` times to right. For example,

Although it's unrelated to the problem, performing a right shift by 1 bit results in the value being halved, and by 2 bits results in the value being quartered.

Why we execute `& 1`(bitwise AND)?

First of all, look at this.

I put `OR` and `XOR` as a reference. Regarding `AND`, we will get `1` as a result only when both inputs are `1`, otherwise `0`. We use this logic.

`& 1` means

We can say except the most right bit, there is no way we get `1` as a result, because we calculate result of `n >> i` and `& 1`, so

That's why `+1`.

Let's continue. Next `i = 1` so shift 1 time to right.

Calculate `& 1`

Next `i = 2` so shift 2 time to right.

Calculate `& 1`

Next `i = 3` so shift 3 time to right.

Calculate `& 1`

Let me stop here, because we will get all `0` after `i = 3`.

**Complexity**

- Time complexity: $$O(32)$$→$$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

This is related question. Little bit harder.

**[⭐️ Sort Integers by The Number of 1 Bits video is available from here](https://youtu.be/oqV8Ai0_UWA)**

---

Thank you for reading my post.

---

**Next Question**

**[⭐️ 101. Symmetric Tree video is available from here](https://youtu.be/ywAZyIjRmoo)**

_Explanation source: [original post](https://leetcode.com/problems/number-of-1-bits/solutions/6750171/)_

```java
import java.util.*;

public class Solution0191_NumberOf1Bits_Approach1 {
    public int hammingWeight(int n) {
        int res = 0;
        for (int i = 0; i < 32; i++) {
            if (((n >> i) & 1) == 1) {
                res += 1;
            }
        }
        return res;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0191_NumberOf1Bits_Approach2.java`](./Solution0191_NumberOf1Bits_Approach2.java)

```java
import java.util.*;

//standard way
public class Solution0191_NumberOf1Bits_Approach2 {

    // you need to treat n as an unsigned value
    public int hammingWeight(int n) {
        int count = 0;
        int mask = 1;
        for (int i = 0; i < 32; i++) {
            if ((n & mask) != 0) {
                count++;
            }
            n >>= 1;
        }
        return count;
    }
}

//smart way
public class Solution {

    // you need to treat n as an unsigned value
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n = n & (n - 1);
            count++;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0191_NumberOf1Bits_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0191_number_of_1_bits/java/Solution0191_NumberOf1Bits_Approach1Test.java)
- [`Solution0191_NumberOf1Bits_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0191_number_of_1_bits/java/Solution0191_NumberOf1Bits_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

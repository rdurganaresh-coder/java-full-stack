<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #326 — Power of Three

### *Bit Manipulation & Math · Math, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#326** | 🟢 Easy | Math, Recursion | [`Solution0326_PowerOfThree_Approach1.java`](./Solution0326_PowerOfThree_Approach1.java) · [`Solution0326_PowerOfThree_Approach2.java`](./Solution0326_PowerOfThree_Approach2.java) | [Open Problem](https://leetcode.com/problems/power-of-three/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _`true` if it is a power of three. Otherwise, return `false`_.

An integer `n` is a power of three, if there exists an integer `x` such that `n == 3^x`.

**Example 1:**
    
    
    **Input:** n = 27
    **Output:** true
    **Explanation:** 27 = 3^3
    

**Example 2:**
    
    
    **Input:** n = 0
    **Output:** false
    **Explanation:** There is no x where 3^x = 0.
    

**Example 3:**
    
    
    **Input:** n = -1
    **Output:** false
    **Explanation:** There is no x where 3^x = (-1).
    

**Constraints:**

  * `-2^31 <= n <= 2^31 - 1`



**Follow up:** Could you solve it without loops/recursion?

---

## ☕ Java Solutions

### 💡 Approach 1: 🔥🚀 100% Fast & Easy 🧩| 💡💡Power of Three Check 🧩|  Lightning Fast & Intuitive Solution 🚀✨💡 — [`Solution0326_PowerOfThree_Approach1.java`](./Solution0326_PowerOfThree_Approach1.java)

#### 📝 Explanation

**Intuition, Approach, and Complexity for "Power of Three"**

**Intuition**

To understand if a number `n` is a power of three, think about what that really means:

- A power of three is any number you get when you multiply 3 by itself some number of times.
- For example, 3^0 = 1, 3^1 = 3, 3^2 = 9, 3^3 = 27, and so on.
- So, if `n` is a power of three, you should be able to keep dividing it by 3 without leaving any remainder until you eventually reach 1.
- If at any point, dividing by 3 leaves a remainder, or you reach a number less than 1 before hitting 1 exactly, then `n` is NOT a power of three.

**Approach**

1. **Edge case**: If `n` is less than or equal to 0, immediately return `false` because powers of three are always positive.

2. **Repeated Division**:
   - While `n` is divisible by 3 (i.e., `n % 3 == 0`), divide `n` by 3.
   - Keep doing this until `n` is no longer divisible by 3.

3. **Check result**:
   - After this division process, if `n` has become exactly 1, it means `n` was a power of three.
   - Otherwise, it is not.

**Why does this work?**

Because powers of three have a prime factorization containing only 3s. Dividing by 3 strips one factor of 3 at a time. If the original number contains only 3s as prime factors, dividing repeatedly by 3 will eventually reduce it to 1.

---

**Complexity Analysis**

- **Time Complexity**: O(log₃ n)
  - Each division reduces `n` by a factor of 3.
  - The number of times you can divide by 3 until you reach 1 is approximately the logarithm base 3 of `n`.

- **Space Complexity**: O(1)
  - We use only a few variables to perform the calculation; no extra space is needed.

---

This simple approach is efficient and easy to understand, making it perfect for the given problem.

_Explanation source: [original post](https://leetcode.com/problems/power-of-three/solutions/7073228/)_

```java
import java.util.*;

public class Solution0326_PowerOfThree_Approach1 {
    public boolean isPowerOfThree(int n) {
        int maxPowerOf3 = 1162261467; // 3^19 is the largest power of 3 in int range
        return n > 0 && maxPowerOf3 % n == 0;
    }
}
```

### 💡 Approach 2: DIvison by 3 | Return in 1 - Line | With Example | O(1) & O(1) | C++ | Py | Java — [`Solution0326_PowerOfThree_Approach2.java`](./Solution0326_PowerOfThree_Approach2.java)

#### 📝 Explanation

**1️⃣ Key fact about powers of 3**

A power of 3 means:

Examples:

If `n` is a power of 3, then it divides every larger power of 3 exactly.
For example:

---

**2️⃣ Largest power of 3 in a 32-bit signed int**

*  32-bit signed `int` max value : 2^31 - 1 = 2147483647
* Keep multiplying by 3 until you can’t fit:

This is the largest power of 3 within `int`.

---

**3️⃣ The trick**

If `n` is a power of 3, it must divide 3^19 exactly (no remainder).
If `n`is not a power of 3, the division will leave a remainder.

So:

is equivalent to asking “Is n a positive divisor of the largest 3-power in int?”

---

**Example Runs**

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**SMALL REQUEST : If you found this post even remotely helpful, be kind enough to smash a upvote. I will be grateful.I will be motivated😊😊**

_Explanation source: [original post](https://leetcode.com/problems/power-of-three/solutions/7073410/)_

```java
import java.util.*;

public class Solution0326_PowerOfThree_Approach2 {
    public boolean isPowerOfThree(int n) {
        return n > 0 && 1162261467 % n == 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0326_PowerOfThree_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0326_power_of_three/java/Solution0326_PowerOfThree_Approach1Test.java)
- [`Solution0326_PowerOfThree_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0326_power_of_three/java/Solution0326_PowerOfThree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

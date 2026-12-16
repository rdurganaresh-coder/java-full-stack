<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #342 — Power of Four

### *Bit Manipulation & Math · Math, Bit Manipulation, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#342** | 🟢 Easy | Math, Bit Manipulation, Recursion | [`Solution0342_PowerOfFour_Approach1.java`](./Solution0342_PowerOfFour_Approach1.java) · [`Solution0342_PowerOfFour_Approach2.java`](./Solution0342_PowerOfFour_Approach2.java) · [`Solution0342_PowerOfFour_Approach3.java`](./Solution0342_PowerOfFour_Approach3.java) | [Open Problem](https://leetcode.com/problems/power-of-four/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _`true` if it is a power of four. Otherwise, return `false`_.

An integer `n` is a power of four, if there exists an integer `x` such that `n == 4^x`.

**Example 1:**
    
    
    **Input:** n = 16
    **Output:** true
    

**Example 2:**
    
    
    **Input:** n = 5
    **Output:** false
    

**Example 3:**
    
    
    **Input:** n = 1
    **Output:** true
    

**Constraints:**

  * `-2^31 <= n <= 2^31 - 1`



**Follow up:** Could you solve it without loops/recursion?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Give me 3 minutes - without bitwise operations - Python, JavaScript, Java, C++ — [`Solution0342_PowerOfFour_Approach1.java`](./Solution0342_PowerOfFour_Approach1.java)

#### 📝 Explanation

**Intuition**

Use math.log function

---

**Solution Video**

■ Timeline of the video
`0:05` Easy way to solve a constraint
`0:03` Example code with Bitwise Operations
`0:19` Solution with Build-in function
`1:23` Coding with Build-in function
`1:50` Time Complexity and Space Complexity with Build-in function
`2:15` Coding without Build-in function
`3:08` Time Complexity and Space Complexity without Build-in function

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

**How we think about a solution**

I think many posts use bitwise operations like this.

This is $$O(1)$$ time, but in real interviews, I've never seen someone who solved questions with bitwise operations, so I'll show you another way.

---

⭐️ Points

Use `math.log` function

---

I think each programming language has `math.log` function. We use it. For example, Python has `math.log(n, 4)` function. The `math.log(n, 4)` function in Python calculates the logarithm of `n to the base 4`.

For example,

because `4` raised to the power of `2` is `16`. In Python, we will get the answer with float(`2.0`). Simply, if the decimal part is `0`, we can return `True`, if not, return `False`. We can use `is_integer()` function to check it.

---

- Details of `is_integer()` ?

`is_integer` is a method in Python for `float` objects (floating-point numbers) that is used to check whether the floating-point number is an integer. This method determines if a floating-point number consists of an integer part and a decimal part.

Specifically, the `is_integer` method checks if the floating-point number meets the following conditions:

1. The floating-point number itself is accurately represented as an integer.
2. The decimal part of the floating-point number is `0.0` (i.e., all decimal parts are zero).

For example, consider the following code:

`x` is an integer and has a decimal part of `0.0`, so `x.is_integer()` will return `True`. On the other hand, `y` is not an integer, and its decimal part is `0.5`, so `y.is_integer()` will return `False`.

This method can be useful in scenarios where you need to ensure that a floating-point number is an integer before performing certain operations.

---

Let's see a real algorithm!

**Algorithm Overview**

This algorithm checks whether an input integer `n` is a power of 4.

**Detailed Explanation**

1. Check if `n` is less than or equal to 0.
    - If `n` is less than or equal to 0, return `False` because numbers less than or equal to 0 cannot be powers of 4.

2. Calculate the logarithm of `n` to the base 4 using `math.log(n, 4)`.
    - The `math.log(n, 4)` function computes the logarithm of `n` to the base 4. This logarithm represents the exponent to which 4 must be raised to obtain `n`. For example, `math.log(16, 4)` would return 2 because 4^2 = 16.

3. Check if the result from step 2 is an integer using `.is_integer()`.
    - The `.is_integer()` method checks whether the result of `math.log(n, 4)` is a whole number (integer). If it is, this means that `n` is a power of 4.
    - If the result is an integer, return `True`; otherwise, return `False`.

In summary, the algorithm first checks if the input is a non-positive integer (returning `False` if it is), then it calculates the logarithm of the input to the base 4 and checks if the result is an integer. If the result is an integer, the function returns `True`, indicating that the input is a power of 4; otherwise, it returns `False`.

**Complexity**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Bonus Code**

If you must write a solution code without build-in function in real interviews(ask interviewers), this is one of examples.

---

Thank you for reading my post.

**My next daily coding challenge post and video.**

post
https://leetcode.com/problems/find-largest-value-in-each-tree-row/solutions/4201364/video-give-me-10-minutes-how-we-think-about-a-solution-python-javascript-java-c/

video

■ Timeline of the video
`0:05` Two difficulties
`0:29` How can you keep max value at a single level? (the first difficulty)
`1:10` Points of the first difficulty
`1:32` How can you keep nodes at the next down level (the second difficulty)
`2:09` Demonstrate how it works
`6:23` Points of the second difficulty
`6:45` What if we use normal array instead of deque
`7:35` Coding with BFS
`9:31` Time Complexity and Space Complexity
`10:25` Explain DFS solution briefly

**My previous daily coding challenge post and video.**

post
https://leetcode.com/problems/maximum-score-of-a-good-subarray/solutions/4196248/video-give-me-10-minutes-how-we-think-about-a-solution-python-javascript-java-c/

video

■ Timeline of the video
`0:05` Easy way to solve a constraint
`2:04` How we can move i and j pointers
`3:59` candidates for minimum number and max score
`4:29` Demonstrate how it works
`8:25` Coding
`11:04` Time Complexity and Space Complexity

_Explanation source: [original post](https://leetcode.com/problems/power-of-four/solutions/6756560/)_

```java
import java.util.*;

public class Solution0342_PowerOfFour_Approach1 {
    public boolean isPowerOfFour(int n) {
        if (n <= 0) {
            return false;
        }
        return Math.log(n) / Math.log(4) % 1 == 0;        
    }
}
```

### 💡 Approach 2: One Simple Trick || Power of 4 || with detailed proof  — [`Solution0342_PowerOfFour_Approach2.java`](./Solution0342_PowerOfFour_Approach2.java)

#### 📝 Explanation

---

To determine if $n$ is a Power of $4$, simply check if:

- $n$ is Positive integer, and is a Power of Two:
$$
\begin{aligned}
\tag{1}n~\&~(n - 1) = 0
\end{aligned}
$$

This formula is already well explained in  <a href="https://leetcode.com/problems/power-of-two/solutions/7059233/one-simple-trick-beats-100-by-la_castill-6lvh/">POWER OF TWO</a> solution.
- the only difference here,  is we need to check if
$$
\begin{aligned}
\tag{2} n~\%~3 = 1
\end{aligned}
$$

Notice, we did not expilicitly check for $n\le0$, that is because,

- eq. $(1)$ will ensure negative numbers will be false, and
- eq. $(2)$ will ensure $n = 0$ will be false.

---

**PROOF**

For some integer $k > 0$, $\underline{\text{a POWER FOUR is also a POWER OF TWO}}:$

Let a power of $4$ be written as:

$$

\begin{aligned}
n = 4^k
\end{aligned}
$$

Since $4 = 2^2$, substitute:

$$
\begin{aligned}
n = (2^2)^k
\end{aligned}
$$

Using Power Rule, we can simplify $n$ into:

$$
\begin{aligned}
n = 2^{2k}
\end{aligned}
$$

Here $2k$ is an integer, so $n$ is of the form $2^m$ where $m$ is an integer.

Therefore, $n$ is a power of $2$.

$$
\begin{aligned}
\boxed{\text{Q.E.D}}
\end{aligned}
$$
---

So, For the next check, we need to verify if:

$$
\begin{aligned}
\underline{n \bmod 3 = 1}
\end{aligned}
$$

---
The reason is based on how powers of $4$ behave in modular arithmetic.

* If we divide a Power of $4$ by $3$, we get:

$$
\begin{aligned}
  1 \text{ mod }3 &= 1\\
  4 \text{ mod }3 &= 1\\
  16 \text{ mod }3 &= 1\\
  64 \text{ mod }3 &= 1\\
  256 \text{ mod }3 &= 1\\
\end{aligned}
$$

* This happens because $4 ≡ 1 (\text{mod } 3)$.
* In modular arithmetic, if the base is congruent to $1$ modulo $3$, then all its powers are also congruent to $1$ modulo $3$:

$$
\begin{aligned}
4^k \text{ mod } 3 = 1^k \text{ mod } 3 = 1
\end{aligned}
$$

This condition comes from the fact that any number of the form $4^k$ leaves remainder $1$ when divided by $3$.

---

Therefore, after confirming that $n$ is a power of $2$, the check $n \bmod 3 = 1$ ensures that $n$ is indeed a power of $4$.

---

**KINDLY UPVOTE IF YOU LIKE THE APPROACH. THANK YOU.**

_Explanation source: [original post](https://leetcode.com/problems/power-of-four/solutions/7081924/)_

```java
import java.util.*;

public class Solution0342_PowerOfFour_Approach2 {
    public boolean isPowerOfFour(int n) {
        return (n & (n - 1)) == 0 && n % 3 == 1;
    }
}
```

### 💡 Approach 3: ✅ Simple Trick 💡 | 100% Runtime Beat ⚡🧩🚀 Bitmask Magic 🎯 | 🔍 Power of Four via O(1) Check 🪄 — [`Solution0342_PowerOfFour_Approach3.java`](./Solution0342_PowerOfFour_Approach3.java)

#### 📝 Explanation

**🌀 Intuition – Power of Four**

A number is a **power of four** if it can be written as:

n = 4^x where x is a non-negative integer

For example:
4^0 = 1
4^1 = 4
4^2 = 16
4^3 = 64
...

Notice the pattern:
- All these numbers are **positive**.
- They are also **powers of two** (1, 2, 4, 8, 16, 32...) but **not all powers of two are powers of four**.
- In binary:

  The single `1` bit always appears in an **odd position** (1st, 3rd, 5th, ... from the right).

---

**💡 Approach – Bit Manipulation**

We check 3 conditions:

1. **Positive check**
   Powers of four are always > 0.
n > 0

2. **Power of two check**
A power of two has only one bit set in binary.
`(n & (n - 1)) == 0` confirms this.

3. **Odd position check**
The `1` bit of a power of four lies in odd positions only.
We use the mask `0x55555555` (binary: `010101...`) to ensure the bit is in the correct position.
`(n & 0x55555555) != 0`

---

**🧩 Example Walkthrough**

**Example: `n = 16`**

- Binary: `00010000`
- Positive? ✅
- Power of two? ✅ (`16 & 15 == 0`)
- Bit in odd position? ✅ (`16 & 0x55555555 != 0`)
- Result → **true**

**Example: `n = 8`**

- Binary: `00001000`
- Positive? ✅
- Power of two? ✅
- Bit in odd position? ❌ (bit is in 4th position, which is even)
- Result → **false**

---

**⏳ Complexity Analysis**

- **Time Complexity**: `O(1)` – All checks are constant-time bit operations.
- **Space Complexity**: `O(1)` – No extra space used.

---

_Explanation source: [original post](https://leetcode.com/problems/power-of-four/solutions/7081879/)_

```java
import java.util.*;

public class Solution0342_PowerOfFour_Approach3 {
    public boolean isPowerOfFour(int n) {
        return n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0342_PowerOfFour_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0342_power_of_four/java/Solution0342_PowerOfFour_Approach1Test.java)
- [`Solution0342_PowerOfFour_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0342_power_of_four/java/Solution0342_PowerOfFour_Approach2Test.java)
- [`Solution0342_PowerOfFour_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0342_power_of_four/java/Solution0342_PowerOfFour_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

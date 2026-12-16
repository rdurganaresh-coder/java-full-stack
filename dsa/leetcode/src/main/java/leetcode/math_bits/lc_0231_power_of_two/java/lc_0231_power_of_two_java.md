<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #231 — Power of Two

### *Bit Manipulation & Math · Math, Bit Manipulation, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#231** | 🟢 Easy | Math, Bit Manipulation, Recursion | [`Solution0231_PowerOfTwo_Approach1.java`](./Solution0231_PowerOfTwo_Approach1.java) · [`Solution0231_PowerOfTwo_Approach2.java`](./Solution0231_PowerOfTwo_Approach2.java) | [Open Problem](https://leetcode.com/problems/power-of-two/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _`true` if it is a power of two. Otherwise, return `false`_.

An integer `n` is a power of two, if there exists an integer `x` such that `n == 2^x`.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** true
    **Explanation:** 2^0 = 1
    

**Example 2:**
    
    
    **Input:** n = 16
    **Output:** true
    **Explanation:** 2^4 = 16
    

**Example 3:**
    
    
    **Input:** n = 3
    **Output:** false
    

**Constraints:**

  * `-2^31 <= n <= 2^31 - 1`



**Follow up:** Could you solve it without loops/recursion?

---

## ☕ Java Solutions

### 💡 Approach 1: One simple trick || Beats 100% — [`Solution0231_PowerOfTwo_Approach1.java`](./Solution0231_PowerOfTwo_Approach1.java)

#### 📝 Explanation

<details>
<summary><small>SEE ALSO: (log2, Recursion, count setBits)</small></summary>

<br>

$\text{- LOGARITHM OF 2:}$

* The base-$2$ logarithm, represents the exponent needed for $2^x = n$.
* If $n$ is a power of two, the result will be an integer.
* Checking $(\log_2 n) \% 1 = 0$ verifies that the result is an integer, confirming that $n$ is a power of two.

---
$\text{- RECURSION:}$

* The recursion divides the number by $2$ repeatedly until it reaches $1$.
* If the number becomes less than $1$ or is not divisible by $2$, it is not a power of two.
* The base case is when the number equals $1$, which confirms it is a power of two.

---

$\text{- COUNT SETBITS == 1:}$

* A power of two has exactly one bit set to $1$ in its binary representation
* Counting the number of $1$ bits and checking if it equals $1$ confirms the number is a power of two.
* If more than one $1$ bit exists, the number cannot be a power of two.

</details>

---
$\text{- BIT MANIPULATION:}$

---
In binary representation, powers of two have a distinctive property:

If $n$ is a power of two, it contain $exactly~one~bit$ set to $1$:

$$
\begin{aligned}
\color{lightgreen}1 &= 2^0 → \color{lightgreen}~~1_2 &&& \color{lightgreen}4 &= 2^2 → \color{lightgreen}~~100_2
 &&& \color{lightgreen}16 &= 2^4 → \color{lightgreen}~~10000_2

\\
\color{lightgreen}2 &= 2^1 → \color{lightgreen}10_2 &&& \color{lightgreen}8 &= 2^3 → \color{lightgreen}1000_2
 &&& \color{lightgreen}32 &= 2^5 → \color{lightgreen}100000_2

\end{aligned}
$$

then, if we perform $n - 1$, it will flip the $n$.

$$
\begin{aligned}
\color{lightgreen}3 &= 2^2 -1 → \color{lightgreen}~~011_2 &&& \color{lightgreen}15 &= 2^4-1 → \color{lightgreen}~~01111_2\\
\color{lightgreen}7 &= 2^3-1 → \color{lightgreen}0111_2 &&& \color{lightgreen}31 &= 2^5-1 → \color{lightgreen}011111_2

\end{aligned}
$$

This unique pattern allows us to detect powers of two efficiently using bitwise operations.

---
<div align=center>

ok, so let's discuss this important property to check if $n$ is a power of two:

$$
n~&~(n-1) \stackrel{?}= 0
$$

</div>

---

$\text{EXAMPLES:}$
<div align=center>

</div>

---
Additionally, we must check that $n > 0$ because:

* Powers of two are positive numbers.
* The method $n~\&~(n-1)$ would return zero for $n = 0$ (which is not a power of two).

---

* **Time Complexity:** $O(1)$
* **Space Complexity:** $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/power-of-two/solutions/7059233/)_

```java
import java.util.*;

public class Solution0231_PowerOfTwo_Approach1 {
    public boolean isPowerOfTwo(int n) {
        return n > 0 && (Math.log(n) / Math.log(2)) % 1 == 0;
    }
}
```

### 💡 Approach 2: 2 Approaches Explained in Depth|✅With Images | [C++/Python/Java] — [`Solution0231_PowerOfTwo_Approach2.java`](./Solution0231_PowerOfTwo_Approach2.java)

#### 📝 Explanation

**🚀 Approach 1 → n & (n - 1)**

- The `n`'s we are dealing with here are powers of 2.
- Let's look at the binary representation of some numbers which are Powers of 2.

- So the two observations that we can make from the above image are that :
1. Powers of 2 have **only one set bit** (bit with value 1).
2. The **left-most bit** is the only set bit in Powers of 2.
- So just using these two operations we will state 2 Approaches now.
- For the approach 1, now let's look at the binary representations of `n - 1`, for some powers of two :

- They will obviously have, **all set bits** and would be **one lesser in size** than the next power of 2 after them.
- So the conclusion that we can make here, is that if `n` is a **Power of 2**, then `n` has **no bits in common** with `n - 1`.
- So on using `&` operation on the two of them we'll receive `0`.
- For better understanding let's try `&`'ing some Powers of 2 with the number right before them `(n - 1)`.

- As we can see here, there are no bits in common so the `&` of them will be 0.

- Here as well, for this simple case `2 & 1 = 0`.
---

**💻 Implementation**

---
**🔥 Approach 2 → Only One Set Bit**

- The observation that we had made above is that Powers of 2 have **only one set bit**.
- So if the binary representation of some number has **only one set bit**, can it be called a **Power of 2**?
- Let's look at some Power of 2's again from the table above :

- As you can see, **only one bit is set** in them.
- But can this be generalized?
- As we had seen in the above image, this is how a set bit looks for each position :

- So on having **any one of these bits set**, it would simply be a Power of 2 for sure as **each bit position** in the binary representation is a **Power of 2**.
---
**🛠️ Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/power-of-two/solutions/7059453/)_

```java
import java.util.*;

public class Solution0231_PowerOfTwo_Approach2 {
    public boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0231_PowerOfTwo_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0231_power_of_two/java/Solution0231_PowerOfTwo_Approach1Test.java)
- [`Solution0231_PowerOfTwo_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0231_power_of_two/java/Solution0231_PowerOfTwo_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

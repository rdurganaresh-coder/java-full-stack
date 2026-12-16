<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3345 — Smallest Divisible Digit Product I

### *Bit Manipulation & Math · Math, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3345** | 🟢 Easy | Math, Enumeration | [`Solution3345_SmallestDivisibleDigitProductI_Approach1.java`](./Solution3345_SmallestDivisibleDigitProductI_Approach1.java) · [`Solution3345_SmallestDivisibleDigitProductI_Approach2.java`](./Solution3345_SmallestDivisibleDigitProductI_Approach2.java) · [`Solution3345_SmallestDivisibleDigitProductI_Approach3.java`](./Solution3345_SmallestDivisibleDigitProductI_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-divisible-digit-product-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `n` and `t`. Return the **smallest** number greater than or equal to `n` such that the **product of its digits** is divisible by `t`.

**Example 1:**

**Input:** n = 10, t = 2

**Output:** 10

**Explanation:**

The digit product of 10 is 0, which is divisible by 2, making it the smallest number greater than or equal to 10 that satisfies the condition.

**Example 2:**

**Input:** n = 15, t = 3

**Output:** 16

**Explanation:**

The digit product of 16 is 6, which is divisible by 3, making it the smallest number greater than or equal to 15 that satisfies the condition.

**Constraints:**

  * `1 <= n <= 100`
  * `1 <= t <= 10`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3345_SmallestDivisibleDigitProductI_Approach1.java`](./Solution3345_SmallestDivisibleDigitProductI_Approach1.java)

```java
import java.util.*;

public class Solution3345_SmallestDivisibleDigitProductI_Approach1 {

    public int smallestNumber(int n, int t) {
        while (!check(n, t)) {
            n++;
        }
        return n;
    }

    private boolean check(int num, int t) {
        int product = 1;
        while (num > 0) {
            product *= num % 10;
            num /= 10;
            if (product == 0) {
                break;
            }
        }
        return product % t == 0;
    }
}
```

### 💡 Approach 2: Closed-Form Solution | No Brute Force || O(1) TC SC | Beats 100% — [`Solution3345_SmallestDivisibleDigitProductI_Approach2.java`](./Solution3345_SmallestDivisibleDigitProductI_Approach2.java)

#### 📝 Explanation

---

**Intuition**

- Every multiple of $10$ has a $digit~product$ of $0$, which is divisible by every value of $t$,
- Thus, given any number $n$, the smallest number whose $digit~product$ is divisible by $t$ must lie between $n$ and the next multiple of $10$.

**Example**

$$
\begin{aligned}
n=54~~~~~t=3\\

\end{aligned}
$$

$$
\begin{aligned}
possible~solution=[54,55,\dots59,60]
\end{aligned}
$$

---

**Mathematical Approach**

We can take advantage of this observation:

- The $tens$ digit is already guaranteed to produce a valid answer (except for some edge cases).

- Therefore, we only need to determine the correct $ones$ digit that makes the $digit~product$ divisible by $t$,

<div align=center>

</div>

- This will help us implement a $closed–form$ mathematical solution.

---

$\textbf{Let:}$

- $q=\lfloor n/10\rfloor$ be the $tens$ digit.
- $r=n\bmod10$ be the $ones$ digit.

We want

$$
\begin{aligned}
(q\times x)\bmod t=0,
\end{aligned}
$$

where $x$ is the new $ones$ digit.

---

The $tens$ digit already contributes $\gcd(q,t)$ towards the factors of $t$.

Therefore, the remaining factor is:

$$
\begin{aligned}
req=\frac{t}{\gcd(q,t)}.
\end{aligned}
$$

Essentially, we need the $next$ multiple of $req\ge r$.

Mathematically, this is the smallest value $x$ satisfying

$$
\begin{aligned}
x \ge r,
\qquad
x \bmod req = 0.
\end{aligned}
$$

---

For $n=54$, $t=3$ the $required$ multiple is:

$$
\begin{aligned}
req=\frac{3}{\gcd(5,3)}=3.
\end{aligned}
$$

Finding the next multiple of $3$ greater than the $ones$ $(r=4)$ gives us:

{:align = center}

$$
\begin{aligned}
nxt=6
\end{aligned}
$$
---

Basically, there are $two$ cases:

- If $nxt$ is in the range $[r,9]$, then $nxt$ is the actual  $ones$ digit $(x)$!
- Otherwise, the answer must be the $next~multiple$ of $10$.

---
For our case, $nxt=6$, which is within $[4,9]$.
- So, the tens digit is $5$, and ones is $6$.
- The answer is simply $\boxed{ans=56}$.

---
In contrast, if $n=57,~t =6$, then $nxt=12$, which is beyond $[7,9]$:

- The answer is capped to ${ans=60}$.
>  It seems the answer is $50+12=62$. However, as mentioned above, the next multiple of $10$ is the smallest valid answer.

$~~$

---

**Time Complexity:** $O(\log n)-\color{gray}\text{due to GCD}$
**Space Complexity:** $O(1)$

---
**Precompute GCD for O(1) Time and Space**

---
**Simple and explicit version of the code**

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-divisible-digit-product-i/solutions/8443655/)_

```java
import java.util.*;

public class Solution3345_SmallestDivisibleDigitProductI_Approach2 {
public:
    int smallestNumber(int n, int t) {
        auto [q, r] = div(n, 10);

        int req = t / gcd(q + (10 - q) / 10, t);
        int nxt = ((r + req - 1) / req) * req;
        int x = nxt - (nxt - 10) * (nxt / 10);

        return q * 10 + x;
    }
};
```

### 💡 Approach 3: [C++/Java/Python] Increment Until Product Becomes Divisible ✅ — [`Solution3345_SmallestDivisibleDigitProductI_Approach3.java`](./Solution3345_SmallestDivisibleDigitProductI_Approach3.java)

#### 📝 Explanation

**Intuition**

Start from the given number `n` and check whether the **product of its digits** is divisible by `t`.

If it is not divisible, increment the number and repeat the process.

The first number satisfying the condition is the required answer.

---

**Approach**

1. Start from `n`.
2. Compute the product of all digits.
3. If the product is divisible by `t`, return the current number.
4. Otherwise, increment the number.
5. Repeat until a valid number is found.

---

**Dry Run**

**Input**

Check

Increment

Answer

---

**Why Does This Work?**

We examine every number starting from `n`.

Since the answer is guaranteed to exist, the first number whose digit product is divisible by `t` is the smallest valid answer.

---

**Complexity**

Let `d` be the number of digits and `k` be the number of numbers checked.

- **Time complexity:** `O(k × d)`

- **Space complexity:** `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/smallest-divisible-digit-product-i/solutions/8443457/)_

```java
import java.util.*;

public class Solution3345_SmallestDivisibleDigitProductI_Approach3 {
    public int smallestNumber(int n, int t) {
        while(productOfDigits(n) % t != 0){
            n++;
        }
        return n;
    }

    private int productOfDigits(int num){
        int product = 1;

        while(num != 0){
            product *= num % 10;
            num /= 10;
        }

        return product;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3345_SmallestDivisibleDigitProductI_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3345_smallest_divisible_digit_product_i/java/Solution3345_SmallestDivisibleDigitProductI_Approach1Test.java)
- [`Solution3345_SmallestDivisibleDigitProductI_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3345_smallest_divisible_digit_product_i/java/Solution3345_SmallestDivisibleDigitProductI_Approach2Test.java)
- [`Solution3345_SmallestDivisibleDigitProductI_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3345_smallest_divisible_digit_product_i/java/Solution3345_SmallestDivisibleDigitProductI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

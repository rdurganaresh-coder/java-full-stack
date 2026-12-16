[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3345 — Smallest Divisible Digit Product I (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3345_SmallestDivisibleDigitProductI_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3345_smallest_divisible_digit_product_i/Solution3345_SmallestDivisibleDigitProductI_Approach1_test.py) · [`Solution3345_SmallestDivisibleDigitProductI_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3345_smallest_divisible_digit_product_i/Solution3345_SmallestDivisibleDigitProductI_Approach2_test.py) · [`Solution3345_SmallestDivisibleDigitProductI_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3345_smallest_divisible_digit_product_i/Solution3345_SmallestDivisibleDigitProductI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3345_SmallestDivisibleDigitProductI_Approach1.py`](./Solution3345_SmallestDivisibleDigitProductI_Approach1.py)

```python
class Solution3345_SmallestDivisibleDigitProductI_Approach1:
    def smallestNumber(self, n: int, t: int) -> int:
        def check(num: int) -> bool:
            product = 1
            while num > 0:
                product *= num % 10
                num //= 10
                if product == 0:
                    break
            return product % t == 0

        while not check(n):
            n += 1
        return n
```

### 🐍 Python 2: Closed-Form Solution | No Brute Force || O(1) TC SC | Beats 100% — [`Solution3345_SmallestDivisibleDigitProductI_Approach2.py`](./Solution3345_SmallestDivisibleDigitProductI_Approach2.py)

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

```python
class Solution3345_SmallestDivisibleDigitProductI_Approach2:
    def smallestNumber(self, n: int, t: int) -> int:
        q, r = divmod(n, 10)

        req = t // gcd(max(q, 1), t)
        nxt = ((r + req - 1) // req) * req
        x = nxt - (nxt - 10) * (nxt // 10)

        return q * 10 + x
```

### 🐍 Python 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3345_SmallestDivisibleDigitProductI_Approach3.py`](./Solution3345_SmallestDivisibleDigitProductI_Approach3.py)

#### 📝 Explanation

---

**Approach**

I start from the number `n`.

For every number:

1. Store the current number in a temporary variable.
2. Find the product of all its digits.
3. Check if the product is divisible by `t`.
4. If it is, return the current number.
5. Otherwise, move to the next number and repeat.

Because a number containing the digit `0` has a digit product of `0`, and `0` is divisible by every positive `t`, I will always find an answer quickly.

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-divisible-digit-product-i/solutions/8444023/)_

```python
class Solution3345_SmallestDivisibleDigitProductI_Approach3:
    def smallestNumber(self, n: int, t: int) -> int:
        while True:
            product = 1
            x = n

            while x > 0:
                product *= x % 10
                x //= 10

            if product % t == 0:
                return n

            n += 1
```

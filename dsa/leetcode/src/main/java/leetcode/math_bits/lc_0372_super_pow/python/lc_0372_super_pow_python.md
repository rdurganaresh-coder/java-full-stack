[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #372 — Super Pow (Python)

## 📖 Problem Statement

Your task is to calculate `a^b` mod `1337` where `a` is a positive integer and `b` is an extremely large positive integer given in the form of an array.

**Example 1:**

**Input:** a = 2, b = [3]

**Output:** 8

**Explanation:**

The array `b = [3]` represents the exponent 3. Therefore, `a^3 = 2^3 = 8`, so the result is 8.

**Example 2:**

**Input:** a = 2, b = [1,0]

**Output:** 1024

**Explanation:**

The array `b = [1, 0]` represents the exponent 10. Therefore, `a^10 = 2^10 = 1024`, so the result is 1024.

**Example 3:**

**Input:** a = 1, b = [4,3,3,8,5,2]

**Output:** 1

**Explanation:**

The array `b = [4, 3, 3, 8, 5, 2]` represents a positive exponent. Since `a = 1`, any positive power of 1 is 1. Therefore, the result is 1.

**Constraints:**

  * `1 <= a <= 2^31 - 1`
  * `1 <= b.length <= 2000`
  * `0 <= b[i] <= 9`
  * `b` does not contain leading zeros.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0372_SuperPow_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0372_super_pow/Solution0372_SuperPow_Approach1_test.py) · [`Solution0372_SuperPow_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0372_super_pow/Solution0372_SuperPow_Approach2_test.py)

### 🐍 Python 1: C++uses Chinese Remainder& Fermat's Little Theorems Beats 99.6% — [`Solution0372_SuperPow_Approach1.py`](./Solution0372_SuperPow_Approach1.py)

#### 📝 Explanation

**Intuition**

Like implementing RSA encryption

**Approach**

Use least significant bit first/most significant bit first algorithm  to compute the modular exponentiation. And use the Euler-Fermat Theorem to reduce exponent number modulo phi(n).
**Euler-Fermat Theorem:**
$$
a^{\phi(n)}\equiv 1 \pmod{n}
$$
for $\gcd(a, n)=1$.

In this problem,
$$n=1337=(191)(7), \phi(n)=(191-1)(7-1)=(190)(6)=1140.$$

 What if $\gcd(a, n)\not=1$?
 That will be the boundary case. Try these 2 test cases:

You will find Euler-Fermat Theorem not enough! Suppose $\gcd(a, p)=1$ & $\gcd(a, q) \not=1 $,  one can still use $a^{p-1} \equiv 1 \pmod{p}$ to deal with. Then the Chinese Remainder Theorem comes to play.

Chinese Remainder says:
Let $x\equiv x_i \pmod{n_i}$ with pairwise coprime $n_i$. Let $n=\prod_i n_i$ Then
$$
x \equiv \sum_i x_iM_is_i \pmod{n}
$$
where $M_i=n/n_i, s_i\equiv M_i^{-1}\pmod{n_i}$

In our case:
$$
7^{-1}\pmod{191}\equiv 82, \ 191^{-1}\pmod{7}\equiv 4
$$

In fact Euler-Fermat Theorem is the basis for RSA. It can prove with the aid of Chinese Remainder the following theorem
**Therem. If an postive integer a<n Then a^{k*phi(n)+1} =a (mod n) on matter what gcd(a, n) is.**

In other word, the function $f(x)=a^x\pmod{n}$ is a periodic function with $f(x)=f(x+k\phi(n))$ which quarantees RSA works!

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

[Please turn on the English subtitles if necessary]
**Code using Chinese Remainder & Fermat's Little Theorem Beats 99.6%**

**Python solution dealing the boundary cases**

_Explanation source: [original post](https://leetcode.com/problems/super-pow/solutions/3552743/)_

```python
class Solution0372_SuperPow_Approach1:
    def superPow(self, a: int, b: List[int]) -> int:
        exp=0
        for e in b:
            exp=e+10*exp
            exp%=1140
        if exp==0: exp=1140 #Add this line can save old solution
        return pow(a, exp, 1337)
```

### 🐍 Python 2: A Beginner-Friendly Guide to Euler's Theorem & Binary Exponentiation — [`Solution0372_SuperPow_Approach2.py`](./Solution0372_SuperPow_Approach2.py)

#### 📝 Explanation

**372. Super Pow**

**Intuition**

The main difficulty in this problem is not calculating the power itself. The real problem is that the exponent `b` can be **extremely large**.

For example, `b` can contain up to `2000` digits, so we cannot convert it into a normal integer and calculate:

$$
a^b \bmod 1337
$$

directly.

So the question becomes:

> **Can we reduce the huge exponent to a much smaller number without changing the final answer?**

Yes. We can use a concept from number theory called **Euler's Totient Function**, usually written as `ϕ(n)`.

---

**What is Euler's Totient Function `ϕ(n)`?**

`ϕ(n)` tells us how many positive integers from `1` to `n` are **coprime** with `n`.

Two numbers are called **coprime** if their greatest common divisor (gcd) is `1`.

For example:

- `1` and `5` are coprime because `gcd(1, 5) = 1`
- `2` and `5` are coprime because `gcd(2, 5) = 1`
- `3` and `5` are coprime because `gcd(3, 5) = 1`
- `4` and `5` are coprime because `gcd(4, 5) = 1`

Therefore:

$$
\phi(5) = 4
$$

because all four numbers `1, 2, 3, 4` are coprime with `5`.

For `7`, all numbers from `1` to `6` are coprime with `7`, so:

$$
\phi(7) = 6
$$

For a prime number `p`:

$$
\phi(p) = p - 1
$$

---

**Why do we need `ϕ(n)`?**

Euler's theorem tells us that if `a` and `n` are coprime, then:

$$
a^{\phi(n)} \equiv 1 \pmod n
$$

In simpler words:

> When `a` and `n` are coprime, raising `a` to the power `ϕ(n)` gives a remainder of `1` when divided by `n`.

This is useful because if:

$$
a^{1140} \equiv 1 \pmod{1337}
$$

then:

$$
a^{1141} \equiv a \pmod{1337}
$$

and:

$$
a^{2280} \equiv 1 \pmod{1337}
$$

So the exponent repeats in cycles.

That means instead of knowing the complete huge value of `b`, we only need to know:

$$
b \bmod 1140
$$

---

**Why is `1140` used?**

Our modulus is:

$$
1337
$$

Let's factor it:

$$
1337 = 7 \times 191
$$

Both `7` and `191` are prime.

For two coprime numbers:

$$
\phi(mn) = \phi(m)\phi(n)
$$

Therefore:

$$
\phi(1337) = \phi(7)\phi(191)
$$

Since `7` and `191` are prime:

$$
\phi(7) = 7 - 1 = 6
$$

and:

$$
\phi(191) = 191 - 1 = 190
$$

Therefore:

$$
\phi(1337) = 6 \times 190 = 1140
$$

That's where the number **1140** in the solution comes from.

---

**But `b` is too large. How do we calculate `b % 1140`?**

Suppose:

which represents:

Normally we could calculate:

But with up to `2000` digits, we cannot store the complete number.

Fortunately, we can calculate the remainder digit by digit.

Suppose the current remainder is `num` and the next digit is `digit`.

The new number is:

$$
num \times 10 + digit
$$

So its remainder can be calculated as:

$$
num = (num \times 10 + digit) \bmod 1140
$$

For example, for `b = [1, 2, 3, 4]`:

So:

$$
1234 \bmod 1140 = 94
$$

We never needed to store the complete number.

---

**Important Edge Case: Why `num == 0`?**

This is the important part of the solution.

After calculating:

we can get:

For example:

$$
1140 \bmod 1140 = 0
$$

But remember that `b` is guaranteed to be a **positive** integer.

Therefore, if:

$$
b \bmod 1140 = 0
$$

it means that `b` is a **positive multiple of 1140**, not that `b` is actually `0`.

For example:

gives:

If we directly use `0` as the exponent, we would calculate:

$$
a^0 = 1
$$

But the original exponent is `1140`, so we actually need:

$$
a^{1140} \bmod 1337
$$

Therefore, in our solution:

This preserves the fact that the original exponent was a **positive multiple of 1140**.

This is the important edge case that can be easy to miss.

---

**Calculating the Power**

After reducing the huge exponent, we have a relatively small exponent:

Now we need to calculate:

$$
a^{num} \bmod 1337
$$

We use **Binary Exponentiation** (also called **Fast Exponentiation**).

Instead of multiplying `a` by itself `num` times, binary exponentiation repeatedly squares the base.

For example:

$$
a^8 = (((a^2)^2)^2)
$$

This reduces the number of operations from:

$$
O(num)
$$

to:

$$
O(\log num)
$$

The implementation is:

Here:

checks whether `n` is odd.

And:

is equivalent to dividing `n` by `2`.

---

**Approach**

We can now put everything together:

1. If `a == 1`, the answer is always `1`.
2. Calculate `b % 1140` digit by digit.
3. If the remainder is `0`, set it to `1140` because `b` is positive.
4. Calculate `a^num % 1337` using binary exponentiation.
5. Return the result.

---

**Example**

Consider:

So:

$$
b = 10
$$

We calculate:

$$
10 \bmod 1140 = 10
$$

Therefore, we need:

$$
2^{10} \bmod 1337
$$

which gives:

$$
1024
$$

So the answer is:

---

**Complexity**

Let `n` be the length of the array `b`.

**Time Complexity**

We process every digit once:

$$
O(n)
$$

The binary exponentiation takes:

$$
O(\log 1140)
$$

Therefore:

$$
O(n + \log 1140)
$$

Since `1140` is a constant, this is effectively:

$$
O(n)
$$

**Space Complexity**

We only use a few variables:

$$
O(1)
$$

---

_Explanation source: [original post](https://leetcode.com/problems/super-pow/solutions/8503226/)_

```python
class Solution0372_SuperPow_Approach2:
    def pow(self, x, n, MOD):
        ans = 1
        x %= MOD

        while n > 0:
            if n & 1:
                ans = (ans * x) % MOD

            x = (x * x) % MOD
            n >>= 1

        return ans

    def superPow(self, a: int, b: List[int]) -> int:

        if a == 1:
            return 1

        num = 0

        for val in b:
            num = (num * 10 + val) % 1140

        # b is positive, so remainder 0 means
        # the exponent is a positive multiple of 1140.
        if num == 0:
            num = 1140

        return self.pow(a, num, 1337)
```

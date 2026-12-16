[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3463 — Check If Digits Are Equal in String After Operations II (Python)

## 📖 Problem Statement

You are given a string `s` consisting of digits. Perform the following operation repeatedly until the string has **exactly** two digits:

  * For each pair of consecutive digits in `s`, starting from the first digit, calculate a new digit as the sum of the two digits **modulo** 10.
  * Replace `s` with the sequence of newly calculated digits, _maintaining the order_ in which they are computed.



Return `true` if the final two digits in `s` are the **same** ; otherwise, return `false`.

**Example 1:**

**Input:** s = "3902"

**Output:** true

**Explanation:**

  * Initially, `s = "3902"`
  * First operation: 
    * `(s[0] + s[1]) % 10 = (3 + 9) % 10 = 2`
    * `(s[1] + s[2]) % 10 = (9 + 0) % 10 = 9`
    * `(s[2] + s[3]) % 10 = (0 + 2) % 10 = 2`
    * `s` becomes `"292"`
  * Second operation: 
    * `(s[0] + s[1]) % 10 = (2 + 9) % 10 = 1`
    * `(s[1] + s[2]) % 10 = (9 + 2) % 10 = 1`
    * `s` becomes `"11"`
  * Since the digits in `"11"` are the same, the output is `true`.



**Example 2:**

**Input:** s = "34789"

**Output:** false

**Explanation:**

  * Initially, `s = "34789"`.
  * After the first operation, `s = "7157"`.
  * After the second operation, `s = "862"`.
  * After the third operation, `s = "48"`.
  * Since `'4' != '8'`, the output is `false`.



**Constraints:**

  * `3 <= s.length <= 10^5`
  * `s` consists of only digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3463_check_if_digits_are_equal_in_string_after_operations_ii/Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1_test.py) · [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3463_check_if_digits_are_equal_in_string_after_operations_ii/Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach2_test.py) · [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3463_check_if_digits_are_equal_in_string_after_operations_ii/Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach3_test.py)

### 🐍 Python 1: 🤯 How to notice that it's Pascal's triangle and compute it if you're not a mathematician 🤯 — [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1.py`](./Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1.py)

#### 📝 Explanation

**Intuition**

When trying a new problem like this, I recommend going through some examples by hand to build up your intuition. I went through the examples given, but rather than simplifying the numbers at every step, I kept track of how many times each original digit was included in the final results, i.e. its coefficient. The reason I did this is because I'd like to quickly be able to calculate the coefficient -- if we can calculate all the coefficients quickly then we can find out what the final two digits are without going through each intermediate step (which would be $O(n^2)$ complexity, too expensive for the bounds of this problem.)

Let's take a look together. I'm going to omit the mod 10 because we can apply it at the end. It's the intermediate steps that are most interesting.

**Example 1**

For 3902, the process goes like:

3, 9, 0, 2
3 + 9, 9 + 0, 0 + 2
(3 + 9) + (9 + 0), (9 + 0) + (0 + 2)

Grouping the digits together we see that the final two digits are:
1 * 3 + 2 * 9 + 1 * 0
and
9 * 1 + 2 * 0 + 1 * 2
So the coefficients of the digits are 1, 2, 1.

---

**Example 2**

For 34789, the process goes like:

3, 4, 7, 8, 9
3 + 4, 4 + 7, 7 + 8, 8 + 9
(3 + 4) + (4 + 7), (4 + 7) + (7 + 8), (7 + 8) + (8 + 9)
((3 + 4) + (4 + 7)) + ((4 + 7) + (7 + 8)), ((4 + 7) + (7 + 8)) + ((7 + 8) + (8 + 9))

Conveniently the digits are all unique so grouping the coefficients is not too bad:
1 * 3 + 3 * 4 + 3 * 7 + 1 * 8
and
1 * 4 + 3 * 7 + 3 * 8 + 1 * 9
So the coefficients of the digits are 1, 3, 3, 1.

---

If you're familiar with Pascal's triangle and binomial coefficients, this might already be enough to notice the pattern. But if not, it's totally cool to go through a larger example. Let's try a 6-digit string, but let's use abstract digits:

A, B, C, D, E, F
A + B, B + C, C + D, D + E, E + F
A + 2B + C, B + 2C + D, C + 2D + E, D + 2E + F
A + 3B + 3C + D, B + 3C + 3D + E, C + 3D + 3E + F
A + 4B + 6C + 4D + E, B + 4C + 6D + 4E + F

We can see that the coefficients of the digits in the last row are 1, 4, 6, 4, 1.

Moreover, focusing on the very first element in each row, we can see the entire history of coefficients for smaller examples:

A
A + B
A + 2B + C
A + 3B + 3C + D
A + 4B + 6C + 4D + E

Or:

1
1, 1
1, 2, 1
1, 3, 3, 1
1, 4, 6, 4, 1

Can you predict what the next row of coefficients would be, without having to go through an example? Think about what's happening: at each step we are squashing a bunch of digits together and we can add the coefficients, but we have to do so at an offset, to combine the like digits. A + B squashed together with B + C becomes A + 2B + C. And A + 2B + C squashed together with B + 2C + D becomes A + 3B + 3C + D.

So to get the next row we need to squash two copies of 1, 4, 6, 4, 1 at an offset. Expressed vertically we sum:
1, 4, 6, 4, 1, 0
0, 1, 4, 6, 4, 1

To get:
1, 5, 10, 10, 5, 1

We can verify that these are the correct coefficients by adding the last two digits together that we already computed above, A + 4B + 6C + 4D + E and B + 4C + 6D + 4E + F which indeed become A + 5B + 10C + 10D + 5E + F with coefficients 1, 5, 10, 10, 5, 1.

If we were mathematicians, we might consider a formal proof at this point, but as software engineers, this is good enough to move on.

**Approach**

Alright, so if we can figure out the coefficients quickly then we could compute the last two digits with $O(n)$ complexity: just iterate over the digits, multiply by the coefficient, and add. Mod the sum by 10 at each step to keep it one digit. Awesome! So how do we figure out the coefficients quickly?

We can compute each row of coefficients from the previous row. However, if we computed every previous row, thus building the entire (Pascal's) triangle up to the point we care about, that would be $O(n^2)$ complexity. A triangle is half of a square. We could take advantage of symmetry to save another factor of 2 (did you notice that each row of coefficients is the same forwards and backwards?) but that's still not good enough for these bounds. We need some way to compute the last row and last row only.

This is where it kinda helps to know that Pascal's triangle is very related to the binomial coefficients and the combinations formula. Our 1, 4, 6, 4, 1 row is really $\binom{4}{0}$, $\binom{4}{1}$, $\binom{4}{2}$, $\binom{4}{3}$, $\binom{4}{4}$ in disguise. If you knew this then you have a big advantage and can leap to binomial coefficients quickly. If you didn't know this, I recommend [reading about it](https://en.wikipedia.org/wiki/Pascal%27s_triangle#Combinations), but for an idea that might help you figure it out, consider the following:

We started with A, B, C, D, E, F and after squashing digits, our first digit becomes A + 4B + 6C + 4D + E. How come there's only one A but 6 Cs? Well the A in the original digits has only one possible path through the triangle: left, left, left, left. But the C in the original digits has more. To end up in the middle of the pack it needs to take just as many steps left as it does right, but it could do LLRR, RRLL, LRLR, or 3 more options. Expressed combinatorically we must choose 2 out of its 4 steps to be left: 4 choose 2. Hello, combinations formula!

**Division is annoying**

To compute combinations, we can use the formula $\binom{n}{k} = \frac{n!}{k! (n-k)!}$. Since we need to do this for all the possible values of $k$, we can compute all of the relevant factorials. The numbers will get rather large, but since we only care about single digits we could mod by 10 along the way. Problem with that approach is it'll mess up our division. Whereas multiplication plays nicely with modulo in that `(a * b) % m == (a % m) * (b % m)` give or take a mod, this is not true for division.

If you didn't know that, I recommend using hours and minutes to practice your intuition for mod, because if you just focus on the number of minutes ignoring the hours, you're doing mod 60 in real life. Here's an example: if I multiply 497 hours and 12 minutes times 7, how many minutes past a whole hour will I have? In other words, what's `((497 * 60 + 12) * 7) % 60`? Hopefully you didn't multiply 497 times 7 to answer -- the hours cancel out if we're focusing on the minutes, i.e. `60 % 60` is just zero.

Now let's try a division. How many minutes past a whole hour will I have if I divide X hours by 4? By the previous logic we might think that the hours cancel out, because `60 % 60` is still zero, but it depends on the value of X. For X = 1, or 1 hour divided by 4, we'll get 15 minutes: `((1 * 60 ) / 4) % 60` is 15. However for X = 3 hours, we'll get 45 minutes: `((3 * 60) / 4) % 60` is 45.

Ok, now that you hopefully believe me that dividing factorials mod 10 isn't trivial, what do we do? Turns out there are situations in which we can divide safely, by turning the divisions into multiplications. For example instead of dividing by 7 we can multiply by 3. Huh???? It's true! Let's say we wanted to know what 864192 / 7 is mod 10 (that number is divisible by 7, I promise). Well, I'm claiming that it's going to be same as 864192 * 3 mod 10. Since this is a multiplication, we can take the mod early and say that it's 2 * 3 or 6. Check it, I dare you!

This works because 7 and 3 cancel each other out when multiplying mod 10. Basically I'm saying that if you multiply some number by 7, and then multiply the result by 3, the final number will end with the same digit as the original number. That's because multiplying it by 7 and then multiplying it by 3 is the same as just outright multiplying it by 21, and since we're focusing on the last digit, multiplying by 21 is no different from multiplying by 1.

In fancy terms, 7 and 3 are multiplicative inverses mod 10. So instead of doing `(x / 7) % 10`, we can compute `(x / 7 * (7 * 3)) % 10`, without affecting the result. As long as `x` is divisible by 7, it's safe to cancel out the division by 7 and the multiplication by 7 to get `(x * 3) % 10`.

So we've figured out that instead of dividing by 7 we can multiply by 3. What else can we divide by? Well, by the symmetric argument, instead of dividing by 3 we can multiply by 7. What else? We can safely divide by 1 by doing nothing. (In fancy terms: 1 is its own multiplicative inverse, just like in standard arithmetic.) Can we divide by any other digits? There's one more. We can replace division by 9 with multiplication by 9, since 9 is also its own multiplicative inverse. Verify that 9 * 9 ends with a 1, or if you want your mind blown consider that 9 is the same as -1 as far as mod 10 is concerned, and -1 is its own multiplicative inverse as well: in standard arithmetic multiplying times -1 and dividing by -1 are equivalent.

But what about all the other digits? How do we divide by 2, 4, 5, 6, or 8? Or by 0? None of these digits have a multiplicative inverse mod 10. That is, there's no way to multiply any of those digits by something and have the result end in 1. For the even digits, any product will forever stay even. And for 5, any product will end either in 5 or in 0.

**Let's work around 2s and 5s**

Finally we get to the punch line. Since even numbers and 5s make division annoying, we treat them specially. We won't just naively express each factorial mod 10, we'll express them as tuples of the form (number of twos, number of fives, everything else mod 10). For example, we'll express 1! as (0, 0, 1) because it's composed of 0 twos, 0 fives, and the rest of the product is a 1. 2! = 2 will be expressed as (1, 0, 1) because it's composed of 1 two multiplied by 0 fives multiplied by 1. 3! = 6 will be expressed as (1, 0, 3) i.e. $(2^1)(5^0)(3)$, 4! = 24 will be expressed as (3, 0, 3) i.e. $(2^3)(5^0)(3)$, 5! = 120 will include our first five as (3, 1, 3) also known as $(2^3)(5^1)(3)$.

These tuples are straightforward to multiply:

...and also to divide, because the third element is now guaranteed to be 1, 3, 7, or 9, and we know how to divide by those:

To then turn such a tuple into a single digit, we take advantage of the fact that powers of 2 with a positive exponent end with 2, 4, 8, 6, 2, 4, 8, 6, ... ad infinitum. And powers of 5 with a positive exponent all end in 5:

**Summary of complete approach**

1. Compute factorials from 0 to n, expressed as tuples of (number of twos, number of fives, everything else mod 10).
2. Compute binomial coefficients using the combinations formula. Use modular multiplicative inverses to divide the "everything else" part, then simplify to a single digit mod 10.
3. Multiply the digits in the input by the coefficients to get the final two digits and compare them!

**But how do I figure this out in an interview?**

You don't. This isn't a software engineering interview problem, it's a math problem. If an interviewer expects you to know this, then you're presumably applying to an applied math position of some kind, so you eat binomial coefficients for breakfast.

Enjoy the math for its beauty and don't worry about seeing something like this in a software engineering interview.

**Complexity**

- Time complexity: $O(n)$ if you're not lazy in step 1. I was lazy in step 1 and recomputed the number of twos and fives each time, it's small enough to not matter for these bounds. But you can be clever and do some caching along the way. Specifically notice that the number of twos in the decomposition of some even number N is one more than the number of twos in the decomposition of N / 2.
- Space complexity: $O(n)$ for the factorials and coefficients.

_Explanation source: [original post](https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-ii/solutions/6458127/)_

```python
INV = {
    1: 1,
    3: 7,
    7: 3,
    9: 9,
}

def mult(a, b):
    return (
        a[0] + b[0],
        a[1] + b[1],
        (a[2] * b[2]) % 10,
    )

def div(a, b):
    return (
        a[0] - b[0],
        a[1] - b[1],
        (a[2] * INV[b[2]]) % 10,
    )

def red(it):
    return sum((a * b) % 10 for a, b in it) % 10

TWOS = [2, 4, 8, 6]
FIVES = [5]
def simplify(tup):
    twos, fives, res = tup

    if twos:
        res = (res * TWOS[(twos - 1) % len(TWOS)]) % 10
    if fives:
        res = (res * FIVES[(fives - 1) % len(FIVES)]) % 10

    return res

class Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1:
    def hasSameDigits(self, s: str) -> bool:
        n = len(s) - 2

        facts = [(0, 0, 1)]
        while n >= len(facts):
            num = len(facts)

            twos = 0
            while num % 2 == 0:
                num //= 2
                twos += 1

            fives = 0
            while num % 5 == 0:
                num //= 5
                fives += 1

            facts.append(mult(facts[-1], (twos, fives, num)))

        pascal = []
        for k in range(n + 1):
            pascal.append(simplify(div(div(facts[n], facts[k]), facts[n - k])))

        a = red(zip(map(int, s), pascal))
        b = red(zip(map(int, s[1:]), pascal))

        return a == b
```

### 🐍 Python 2: Detailed Explaination || Combinatorics & Math Solution || C++ || Java || Python — [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach2.py`](./Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach2.py)

#### 📝 Explanation

**Intuition**

A direct simulation of the process is the most straightforward idea. We can convert the string to a list of integers. Then, in a loop, we create a new list by summing adjacent pairs modulo 10. We repeat this loop until the list (or string) has a length of 2. Finally, we check if the two remaining digits are equal.

Let's trace `s = "3902"` ($n=4$):
1.  `nums = [3, 9, 0, 2]`
2.  `new_nums = [(3+9)%10, (9+0)%10, (0+2)%10] = [2, 9, 2]` ($n=3$)
3.  `new_nums = [(2+9)%10, (9+2)%10] = [1, 1]` ($n=2$)
4.  Stop. Check `1 == 1`. Return `true`.

This works, but let's analyze its complexity. The initial length is $n$. The loop runs $n-2$ times. The work done in each iteration is proportional to the current length, which goes from $n-1$ down to $2$. The total time complexity is $O(n + (n-1) + ... + 2) = O(n^2)$. Given the constraint $n \le 10^5$, an $O(n^2)$ solution will be too slow and will Time Limit Exceed (TLE).

We need a mathematical approach. Let's analyze the contribution of each original digit $d_i$ to the final result.
* **k=0 (start):** $d_0, d_1, d_2, d_3, ...$
* **k=1 (1 op):** $(d_0+d_1), (d_1+d_2), (d_2+d_3), ...$
* **k=2 (2 ops):** $((d_0+d_1) + (d_1+d_2)), ((d_1+d_2) + (d_2+d_3)), ...$
    * $= (d_0 + 2d_1 + d_2), (d_1 + 2d_2 + d_3), ...$
* **k=3 (3 ops):** $((d_0+2d_1+d_2) + (d_1+2d_2+d_3)), ...$
    * $= (d_0 + 3d_1 + 3d_2 + d_3), ...$

The coefficients are the binomial coefficients from **Pascal's triangle**.
After $k$ operations, the $i$-th digit is:
$D(k, i) = \left( \sum_{j=0}^{k} C(k, j) \cdot d_{i+j} \right) \% 10$
where $C(k, j)$ is "k choose j".

The process stops when the length is 2. This takes exactly $k = n-2$ operations (where $n$ is the original length).
The final two digits are $D(k, 0)$ and $D(k, 1)$ with $k = n-2$.
* Final $D_0 = D(n-2, 0) = \left( \sum_{i=0}^{n-2} C(n-2, i) \cdot d_i \right) \% 10$
* Final $D_1 = D(n-2, 1) = \left( \sum_{i=0}^{n-2} C(n-2, i) \cdot d_{i+1} \right) \% 10$

We need to check if $D_0 = D_1$. Since $D_0$ and $D_1$ are single digits, this is equivalent to checking:
$D_0 \equiv D_1 \pmod{10}$

By the **Chinese Remainder Theorem**, this condition holds if and only if both of the following are true:
1.  $D_0 \equiv D_1 \pmod 2$
2.  $D_0 \equiv D_1 \pmod 5$

This allows us to solve the problem by checking two separate, simpler modular arithmetic conditions.

**Approach**

Our approach is to verify the modulo 2 and modulo 5 conditions independently. Let $n$ be the original length, $k = n-2$ be the number of operations, and $m = n-1$.

**1. Modulo 2 Check ($D_0 \equiv D_1 \pmod 2$)**

We need to check if $(D_0 - D_1) \equiv 0 \pmod 2$.
In modulo 2, $a - b$ is the same as $a + b$. So we check $D_0 + D_1 \equiv 0 \pmod 2$.
$D_0 + D_1 = \sum C(k, i)d_i + \sum C(k, i)d_{i+1} = \sum C(k, i)(d_i + d_{i+1})$
This sum is exactly the formula for the *next* operation, $D(k+1, 0)$.
So, $D_0 + D_1 = D(k+1, 0) = D(n-1, 0)$.
Let $m = n-1$. We need to check if $D(m, 0) \equiv 0 \pmod 2$.
$D(m, 0) = \left( \sum_{i=0}^{m} C(m, i) \cdot d_i \right) \equiv 0 \pmod 2$

To compute $C(m, i) \% 2$ efficiently, we use **Lucas's Theorem**. For $p=2$, the theorem simplifies:
$C(m, i) \equiv 1 \pmod 2$ if and only if `(m & i) == i` (meaning all set bits in `i` are also set in `m`).
$C(m, i) \equiv 0 \pmod 2$ otherwise.

So, we can compute `sum_mod2` by iterating $i$ from $0$ to $m$. If `(m & i) == i`, we add $d_i$ to the sum (modulo 2).
If the final `sum_mod2` is not 0, we return `false`.

**2. Modulo 5 Check ($D_0 \equiv D_1 \pmod 5$)**

We need to check if $D_0 \equiv D_1 \pmod 5$, where:
* $D_0 \equiv \left( \sum_{i=0}^{k} C(k, i) \cdot d_i \right) \pmod 5$
* $D_1 \equiv \left( \sum_{i=0}^{k} C(k, i) \cdot d_{i+1} \right) \pmod 5$

Here, we must compute $C(k, i) \% 5$ for $i$ from $0$ to $k = n-2$. We again use **Lucas's Theorem**.
For a prime $p$ (like 5), $C(N, K) \equiv \prod_{j} C(N_j, K_j) \pmod p$, where $N_j$ and $K_j$ are the digits of $N$ and $K$ in base $p$.
The `get_lucas_mod5(n_val, k_val)` function implements this. It repeatedly takes $n\_val \% 5$ and $k\_val \% 5$, looks up $C(n\_digit, k\_digit) \% 5$ from the precomputed `pascal_mod_5` table, and multiplies this into the result. It then continues with $n\_val / 5$ and $k\_val / 5$.

We loop $i$ from $0$ to $k$. In each iteration, we find `coeff_mod5 = get_lucas_mod5(k, i)`.
If this coefficient is non-zero, we add it to our two sums:
* `d0_mod5 = (d0_mod5 + coeff_mod5 * nums[i]) % 5`
* `d1_mod5 = (d1_mod5 + coeff_mod5 * nums[i+1]) % 5`

After the loop, we check if `d0_mod5 == d1_mod5`. If they are not equal, we return `false`.

**3. Final Result**

If the code passes both the modulo 2 and modulo 5 checks, it means $D_0 \equiv D_1 \pmod{10}$. Since $D_0$ and $D_1$ are single digits, this implies $D_0 = D_1$. We return `true`.

**Complexity**

- Time complexity:
Let $n$ be the length of the string `s`.
1.  **Initialization**: Converting `s` to the `nums` vector takes $O(n)$ time.
2.  **Modulo 2 Check**: This involves a single loop from $i=0$ to $n-1$. Inside the loop, the bitwise AND operation `(m & i)` is $O(1)$. This check takes $O(n)$ time.
3.  **Modulo 5 Check**: This involves a loop from $i=0$ to $k = n-2$. Inside the loop, we call `get_lucas_mod5(k, i)`. The runtime of `get_lucas_mod5` is proportional to the number of digits of $k$ in base 5, which is $O(\log_5 k) = O(\log k) = O(\log n)$.
    * Therefore, the total time for this check is $O(k \cdot \log n) = O(n \log n)$.

The dominant part is the Modulo 5 check.
**Total Time Complexity: $O(n \log n)$**

- Space complexity:
1.  We store the `nums` vector, which requires $O(n)$ space.
2.  The `pascal_mod_5` table is constant space, $O(5^2) = O(1)$.
3.  The `get_lucas_mod5` function is iterative and uses only a few variables, so it takes $O(1)$ extra space per call.

The dominant factor is the `nums` vector.
**Total Space Complexity: $O(n)$**

_Explanation source: [original post](https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-ii/solutions/7293986/)_

```python
class Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach2:
    # Precomputed C(n, k) % 5 for n, k < 5
    pascal_mod_5 = [
        [1, 0, 0, 0, 0],
        [1, 1, 0, 0, 0],
        [1, 2, 1, 0, 0],
        [1, 3, 3, 1, 0],
        [1, 4, 1, 4, 1]
    ]

    def _get_lucas_mod5(self, n_val: int, k_val: int) -> int:
        """
        Calculates C(n_val, k_val) % 5 using Lucas's Theorem.
        """
        if k_val < 0 or k_val > n_val:
            return 0

        res = 1

        # Process digits in base 5
        while n_val > 0 or k_val > 0:
            n_digit = n_val % 5
            k_digit = k_val % 5

            # C(n, k) % p = PROD( C(n_i, k_i) % p )
            res = (res * self.pascal_mod_5[n_digit][k_digit]) % 5

            if res == 0:
                # If any C(n_i, k_i) is 0, the whole product is 0.
                break

            n_val //= 5
            k_val //= 5

        return res

    def hasSameDigits(self, s: str) -> bool:
        """
        Checks if the final two digits after all operations are the same.
        """
        n = len(s)
        if n == 2:
            return s[0] == s[1]

        # Convert string to a list of integers
        nums = [int(digit) for digit in s]

        # k = number of operations = n - 2
        k = n - 2
        # m = n - 1 (used for mod 2 check)
        m = n - 1

        # 1. Check Modulo 2
        # We check if (SUM(C(m, i) * d[i] for i=0..m)) % 2 == 0
        sum_mod2 = 0
        for i in range(n):  # i from 0 to m (which is n-1)
            # C(m, i) % 2 == 1 iff (m & i) == i (Lucas's Theorem for p=2)
            if (m & i) == i:
                sum_mod2 = (sum_mod2 + nums[i]) % 2

        if sum_mod2 != 0:
            # D0 % 2 != D1 % 2, so they can't be equal
            return False

        # 2. Check Modulo 5
        # We check if D0 % 5 == D1 % 5
        # D0 = (SUM(C(k, i) * d[i] for i=0..k)) % 5
        # D1 = (SUM(C(k, i) * d[i+1] for i=0..k)) % 5

        d0_mod5 = 0
        d1_mod5 = 0

        for i in range(k + 1):  # i from 0 to k
            # Get C(k, i) % 5 using Lucas's Theorem
            coeff_mod5 = self._get_lucas_mod5(k, i)

            if coeff_mod5 != 0:
                # Python's integers handle arbitrary precision
                d0_mod5 = (d0_mod5 + coeff_mod5 * nums[i]) % 5
                d1_mod5 = (d1_mod5 + coeff_mod5 * nums[i+1]) % 5

        if d0_mod5 != d1_mod5:
            # D0 % 5 != D1 % 5, so they can't be equal
            return False

        # 3. Final Result
        # If both mod 2 and mod 5 checks pass, then D0 % 10 == D1 % 10
        return True
```

### 🐍 Python 3: Lucas Theorem — [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach3.py`](./Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
For any string, let's take a look at its digits. This gives us some array of numbers `A` consisting of `[a1, a2, ..., an]`.
The "next level" after applying one operation to our array gives us the new array `A' = [a1+a2, a2+a3, a3+a4, ...]`. When we apply this another time, we get `A'' = [a1+2a2+a3, a2+2a3+a4, a3+2a4+a5, ...]`. We start to see the pattern that on any row, the coefficients are going to be related to the binomial coefficients for the row.

So, we can calculate the binomial coefficients for the two numbers in the last "row" that will appear. This means we'll be choosing numbers from len(s)-2.

**Approach**

<!-- Describe your approach to solving the problem. -->

We want to calculate the binomial coefficient for a given i. However, given the large numbers, this won't work. We can use lucas's theorem to make this faster and take advantage of the fact that a combination divisible by 10 won't contribute to the result.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(S)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-ii/solutions/6457349/)_

```python
import math


def lucas_theorem(n: int, k: int, p: int):
    # n choose k mod p
    # can be represented with the per-"bit" product
    # see https://en.wikipedia.org/wiki/Lucas%27s_theorem
    product = 1
    while n != 0 or k != 0:
        n_dig = n % p
        k_dig = k % p
        if k_dig > n_dig:
            return 0
        # small enough since we only have 5 and 2
        product *= math.comb(n_dig, k_dig)
        product %= p
        n //= p
        k //= p
    return product


def binom(n, k):
    # figure out the result mod 2 and mod 5
    m2 = lucas_theorem(n, k, 2)
    m5 = lucas_theorem(n, k, 5)

    # hacky way but it works...
    if m2 == 0:
        if m5 == 0:
            return 0
        if m5 == 1:
            return 6
        if m5 == 2:
            return 2
        if m5 == 3:
            return 8
        if m5 == 4:
            return 4
    else:  # m2 == 1
        if m5 == 0:
            return 5
        if m5 == 1:
            return 1
        if m5 == 2:
            return 7
        if m5 == 3:
            return 3
        if m5 == 4:
            return 9
    raise Exception("How??")


class Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach3:
    def hasSameDigits(self, s: str) -> bool:
        # doing it the brute force way is N**2 time
        # because we only remove one number each time

        # so when we do the reductions, it looks like just pascal's triangle
        # for the bottom two
        # ie if we have a b c d e
        # then bottom row compares
        # a + 3b + 3c + d vs b + 3c + 3d + e

        # similarly
        # a b c d
        # a + 2b + c vs b + 2c + d
        # and it also works for 6 numbers too
        # so let's just use that to figure out our last row's numbers
        # and then compare them
        # takes like O(N) time to generate each of these
        # so we good
        # the level of the triangle is of len(s) - 2
        # 1 4 6 4 1 -> is from level 4

        # so naive math.comb doesn't work
        # because gets to huge numbers
        # so what we notice is that if the combination is >= 10
        # then it will have no effect on the answer
        # since we only want the last digit
        # hmm
        # ok so let's use some textbook math
        # we can use an extension of lucas's theorem since we know that
        # 10 is exactly 2 * 5 (the product of 2 primes)
        # it'd be a lot easier if it was just a single prime...
        # but oh well we can do this

        n1 = 0
        n2 = 0
        for i in range(len(s) - 1):
            # multiple = math.comb(len(s) - 2, i)
            multiple = binom(len(s)-2, i)
            n1 += multiple * int(s[i]) % 10
            n1 %= 10
            n2 += multiple * int(s[i + 1]) % 10
            n2 %= 10
        return n1 == n2
```

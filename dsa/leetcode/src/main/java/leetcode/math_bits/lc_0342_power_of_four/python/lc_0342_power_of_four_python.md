[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #342 — Power of Four (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0342_PowerOfFour_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0342_power_of_four/Solution0342_PowerOfFour_Approach1_test.py) · [`Solution0342_PowerOfFour_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0342_power_of_four/Solution0342_PowerOfFour_Approach2_test.py) · [`Solution0342_PowerOfFour_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0342_power_of_four/Solution0342_PowerOfFour_Approach3_test.py)

### 🐍 Python 1: 【Video】Give me 3 minutes - without bitwise operations - Python, JavaScript, Java, C++ — [`Solution0342_PowerOfFour_Approach1.py`](./Solution0342_PowerOfFour_Approach1.py)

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

```python
class Solution0342_PowerOfFour_Approach1:
    def isPowerOfFour(self, n: int) -> bool:
        return n > 0 and (n & (n - 1)) == 0 and (n & 0x55555555) != 0
```

### 🐍 Python 2: 9 ways of Bit manipulation->1-liner||beats 100% — [`Solution0342_PowerOfFour_Approach2.py`](./Solution0342_PowerOfFour_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
There are many different solutions.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on the English subtitles if necessary. There are still other ways to solve this question in the video]
1st approach uses `31-countl_zero` applying to the input integer `n`, same as `exp=(int)log2(n)`. if it is even and `n==1<<exp` return true.

2nd approach uses `bitset` to convert `n` to its binary expression. If it has just 1 bit 1 other are 0, then check whether the index  `i` for this bit satisfying  `i%2==0`.

3rd approach is 1 line & based on the bit mask. `n` has just 1 bit iff `!(n & (n-1))`. And the number `0x55555555` is the 32-bit int number with all i-th bit set for i=0(mod 2).

4th solution is a variant for the 3rd one.

5th solution is to use `countl_zero` & `countr_zero`; even to change `int n` to `unsigned n` can save the checking `n>0`

and so on, and so forth

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(1) \sim O(\log(n))$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**2nd solution**

**3rd solution**

**4th solution**

**5th Solution**

**6th**

**7th**

**8th approach**

1. `n&-n` is to take the lowest bit whereas `n&(n-1)` is to remove the lowest bit.
2. if $n=4^e$=> $n-1=(4-1)(4^{e-1}+4^{e-2}+\cdots+1)$ =>(n-1) has 3 as factor; if $n=2^f$ but $n\not=4^e$; for $f=1,3,5,7,...,31$ n-1 is not divible by 3
3. An easy variant argument is: Consider $r=2^f\pmod{3}$, when $f=0, 2, 4\cdots$ r=1; when $f$ is odd, r=2.

**9th approach**

_Explanation source: [original post](https://leetcode.com/problems/power-of-four/solutions/7081839/)_

```python
class Solution0342_PowerOfFour_Approach2:
    def isPowerOfFour(self, n: int) -> bool:
        return n>0 and n==(n&-n) and (n-1)%3==0
```

### 🐍 Python 3: One Simple Trick || Power of 4 || with detailed proof  — [`Solution0342_PowerOfFour_Approach3.py`](./Solution0342_PowerOfFour_Approach3.py)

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

```python
class Solution0342_PowerOfFour_Approach3:
    def isPowerOfFour(self, n: int) -> bool:
        return (n & (n - 1)) == 0 and n % 3 == 1
```

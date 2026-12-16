[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #50 — Pow(x, n) (Python)

## 📖 Problem Statement

Implement [pow(x, n)](http://www.cplusplus.com/reference/valarray/pow/), which calculates `x` raised to the power `n` (i.e., `x^n`).

**Example 1:**
    
    
    **Input:** x = 2.00000, n = 10
    **Output:** 1024.00000
    

**Example 2:**
    
    
    **Input:** x = 2.10000, n = 3
    **Output:** 9.26100
    

**Example 3:**
    
    
    **Input:** x = 2.00000, n = -2
    **Output:** 0.25000
    **Explanation:** 2^-2 = 1/2^2 = 1/4 = 0.25
    

**Constraints:**

  * `-100.0 < x < 100.0`
  * `-2^31 <= n <= 2^31-1`
  * `n` is an integer.
  * Either `x` is not zero or `n > 0`.
  * `-10^4 <= x^n <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0050_PowXN_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0050_pow_x_n/Solution0050_PowXN_Approach1_test.py) · [`Solution0050_PowXN_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0050_pow_x_n/Solution0050_PowXN_Approach2_test.py) · [`Solution0050_PowXN_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0050_pow_x_n/Solution0050_PowXN_Approach3_test.py)

### 🐍 Python 1: [Python] Fast Pow O(1) in space + Follow up: Find nth root of a number — [`Solution0050_PowXN_Approach1.py`](./Solution0050_PowXN_Approach1.py)

#### 📝 Explanation

**✔️ Solution 1: Recursive**

Complexity:
- Time: `O(logN)`
- Space: `O(logN)`, it's the depth of the recursion stack

---
**✔️ Solution 2: Iterative (Space optimized)**
**Solution 1** also can be converted as:

Complexity:
- Time: `O(logN)`
- Space: `O(logN)`, it's the depth of the recursion stack

We can now easily convert that solution into Iterative as:

Complexity:
- Time: `O(logN)`
- Space: `O(1)`
----

**Follow-up Question: Find nth root of a number**
Problem statement:
> Many times, we need to re-implement basic functions without using any standard library functions already implemented. For example, when designing a chip that requires very little memory space.
>
> In this question we’ll implement a function root that calculates the n’th root of a number. The function takes a nonnegative number `x` and a positive integer `n`, and returns the positive `n’th` root of `x` within an error of 0.001 (i.e. suppose the real root is `y`, then the error is: `|y-root(x,n)|` and must satisfy `|y-root(x,n)| < 0.001)`.
>
> **Examples:**
> input:  x = 7, n = 3
> output: 1.913
>
> input:  x = 9, n = 2
> output: 3

Complexity:
- Time: `O(logX * logN)`
- Space: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/powx-n/solutions/1341862/)_

```python
class Solution0050_PowXN_Approach1:
    def myPow(self, x: float, n: int) -> float:
        if n == 0: return 1
        if n < 0: return self.myPow(1/x, -n)
        half = self.myPow(x, n // 2)
        if n & 1:  # if n is an odd number
            return half * half * x
        return half * half
```

### 🐍 Python 2: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript  — [`Solution0050_PowXN_Approach2.py`](./Solution0050_PowXN_Approach2.py)

#### 📝 Explanation

**Pow(x, n)**

**🧠 Intuition**

We need to calculate:

For example:

A simple approach would multiply `x` by itself `n` times:

But that takes:

time.

We can do much better using **recursion + divide and conquer**.

The important mathematical idea is:

For even `n`.

And for odd `n`:

So instead of solving a problem of size `n`, we solve a problem of size:

This gives:

time.

---

**Example**

**Example 1**

Because:

**Example 2**

Because:

**Example 3**

Because:

---

**⚙️ Approach 1: Brute Force**

**💡 Idea**

The straightforward solution is to multiply `x` by itself `n` times.

For example:

We calculate:

So:

If `n` is negative, we calculate the positive power first and then take the reciprocal:

---

**🔄 Algorithm**

**Step 1: Handle negative exponent**

If:

we need:

**Step 2: Multiply `x`, `n` times**

**Step 3: Return the answer**

For a negative exponent:

Otherwise:

---

**📌 Step-by-Step Example**

Initially:

**Step 1**

**Step 2**

**Step 3**

**Step 4**

**Step 5**

Final:

---

**⏱️ Complexity**

**Time Complexity**

We multiply `x` `n` times:

**Space Complexity**

Only a few variables are used:

This is too slow when `n` is very large.

---

**💻 Code**

---

**🚀 Approach 2: Optimal — Recursive Binary Exponentiation**

**🧠 Intuition**

Instead of calculating:

we repeatedly divide the exponent by `2`.

For example:

can be written as:

And:

And:

And:

So the exponent keeps becoming:

That's only a few recursive calls.

---

**🔄 Algorithm**

We create a recursive function:

which calculates:

**Step 1: Base Case**

If:

then:

So return:

---

**Step 2: Calculate `x^(n/2)`**

Notice that we call recursion **only once**.

This is important.

We do **not** do:

because that would calculate the same thing twice.

Instead:

and then reuse `temp`.

---

**Step 3: If `n` is even**

For example:

We know:

Therefore:

---

**Step 4: If `n` is odd**

For example:

We know:

Therefore:

---

**📌 Step-by-Step Example**

Let's calculate:

**First call**

Since `10` is not `0`:

---

**Second call**

---

**Third call**

---

**Fourth call**

---

**Base case**

returns:

Now recursion starts returning back.

---

**For n = 1**

`n` is odd:

So:

---

**For n = 2**

`n` is even:

So:

---

**For n = 5**

`n` is odd:

So:

---

**For n = 10**

`n` is even:

So:

Therefore:

---

**🔍 Handling Negative `n`**

This is an important edge case.

We know:

For example:

becomes:

which is:

So:

handles negative powers.

---

**⚠️ Why `long` Is Used**

There is an important Java edge case:

is:

If we simply write:

while `n` is an `int`, it can cause a problem because the positive value:

cannot fit inside an `int`.

Therefore, your solution correctly does:

First convert `n` to `long`, then take the absolute value.

This safely handles:

---

**⏱️ Complexity**

**Time Complexity**

Every recursive call divides `n` by `2`.

Therefore:

So the number of calls is:

**Space Complexity**

Because we use recursion, the call stack contains:

calls.

Therefore:

recursive space.

---

**💻 Code**

---

**🏆 Comparison**

| Approach | Time | Space | Main Idea |
|---|---:|---:|---|
| Brute Force | `O(n)` | `O(1)` | Multiply `x` repeatedly |
| Recursive Binary Exponentiation | `O(log n)` | `O(log n)` | Divide exponent by `2` |
| Iterative Binary Exponentiation | `O(log n)` | `O(1)` | Use binary exponentiation iteratively |

---

**🚀 Approach 3: Optimal — Iterative Binary Exponentiation**

The recursive solution is already **optimal in time**, but we can remove the recursion stack.

We use the same idea:

but perform it iteratively.

For every bit of the exponent:

- If the current exponent is odd, multiply the answer by `x`.
- Square `x`.
- Divide the exponent by `2`.

For example:

Binary representation:

We repeatedly process the bits of `n`.

---

**💻 Code**

---

**🔍 Comparison of Optimal Solutions**

| Solution | Time | Extra Space |
|---|---:|---:|
| Recursive Binary Exponentiation | `O(log n)` | `O(log n)` |
| Iterative Binary Exponentiation | `O(log n)` | `O(1)` |

So if we consider **both time and space**, the iterative binary exponentiation is the most optimized version.

Your recursive solution is still an excellent solution because it clearly demonstrates the **divide-and-conquer idea**.

---

**✅ Key Idea**

The most important formula is:

For even `n`:

For odd `n`:

And the exponent keeps getting divided:

That's why we get:

Your recursive solution also correctly handles:

using:

The key pattern to remember is:

Final:

---

_Explanation source: [original post](https://leetcode.com/problems/powx-n/solutions/8556948/)_

```python
class Solution0050_PowXN_Approach2:
    def myPow(self, x, n):

        N = abs(n)
        ans = 1

        for _ in range(N):
            ans *= x

        return 1 / ans if n < 0 else ans
```

### 🐍 Python 3: NeetCode Python — [`Solution0050_PowXN_Approach3.py`](./Solution0050_PowXN_Approach3.py)

```python
class Solution0050_PowXN_Approach3:
    def myPow(self, x: float, n: int) -> float:
        def helper(x, n):
            if x == 0:
                return 0
            if n == 0:
                return 1

            res = helper(x * x, n // 2)
            return x * res if n % 2 else res

        res = helper(x, abs(n))
        return res if n >= 0 else 1 / res
```

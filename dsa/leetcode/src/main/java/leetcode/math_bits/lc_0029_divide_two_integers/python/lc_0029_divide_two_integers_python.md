[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #29 — Divide Two Integers (Python)

## 📖 Problem Statement

Given two integers `dividend` and `divisor`, divide two integers **without** using multiplication, division, and mod operator.

The integer division should truncate toward zero, which means losing its fractional part. For example, `8.345` would be truncated to `8`, and `-2.7335` would be truncated to `-2`.

Return _the**quotient** after dividing _`dividend` _by_`divisor`.

**Note:** Assume we are dealing with an environment that could only store integers within the **32-bit** signed integer range: `[−2^31, 2^31 − 1]`. For this problem, if the quotient is **strictly greater than** `2^31 - 1`, then return `2^31 - 1`, and if the quotient is **strictly less than** `-2^31`, then return `-2^31`.

**Example 1:**
    
    
    **Input:** dividend = 10, divisor = 3
    **Output:** 3
    **Explanation:** 10/3 = 3.33333.. which is truncated to 3.
    

**Example 2:**
    
    
    **Input:** dividend = 7, divisor = -3
    **Output:** -2
    **Explanation:** 7/-3 = -2.33333.. which is truncated to -2.
    

**Constraints:**

  * `-2^31 <= dividend, divisor <= 2^31 - 1`
  * `divisor != 0`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0029_DivideTwoIntegers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0029_divide_two_integers/Solution0029_DivideTwoIntegers_Approach1_test.py) · [`Solution0029_DivideTwoIntegers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0029_divide_two_integers/Solution0029_DivideTwoIntegers_Approach2_test.py)

### 🐍 Python 1: ✅Simple 1ms Solution | Learn from Explanation | Java/C++/Python ♥ | — [`Solution0029_DivideTwoIntegers_Approach1.py`](./Solution0029_DivideTwoIntegers_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
*We optimize the process using bitwise shifting (<<), which allows us to subtract large multiples of the divisor at once, making the approach much faster (O(log N) time).*

<!-- Describe your approach to solving the problem. -->
**Approach**

1. **Handle Edge Cases**
   - If `dividend == divisor`, return `1` immediately.
   - If `dividend == Integer.MIN_VALUE` and `divisor == -1`, return `Integer.MAX_VALUE` to prevent overflow.
   - If `divisor == 1`, return `dividend` directly.

2. **Determine Sign of the Result**
   - Use XOR (`^`) to determine whether the result should be **positive** or **negative**:

   - Convert `dividend` and `divisor` to **positive** values using `Math.abs()` but store them as `long` to prevent overflow.

3. **Bitwise Division Using Left Shift (`<<`)**
   - Instead of repeatedly subtracting `divisor` from `dividend`, **double the divisor** at each step using left shifts (`d << p`).
   - Find the largest power of `2^p` where `divisor * 2^p` is still ≤ `dividend`.
   - Subtract `divisor * 2^p` from `dividend` and add `2^p` to the quotient.

4. **Return the Final Quotient**
   - Multiply the result by `sign`.
   - Clamp the result within **32-bit integer range** (`[-2³¹, 2³¹ - 1]`).

**Time complexity**

<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- The divisor doubles each iteration, reducing n in O(log N) steps.
- The inner loop finds p in O(log N) time.
- Thus, overall complexity is O(log² N) (can be improved to O(log N) with a better power calculation strategy).

**Space complexity**

<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- O(1) as only a few extra integer variables are used.

_Explanation source: [original post](https://leetcode.com/problems/divide-two-integers/solutions/6539835/)_

```python
class Solution0029_DivideTwoIntegers_Approach1:
    def divide(self, dividend: int, divisor: int) -> int:
        if dividend == divisor:
            return 1
        if dividend == -2**31 and divisor == -1:
            return (2**31) - 1 

        if divisor == 1:
            return dividend

        sign = -1 if (dividend < 0) ^ (divisor < 0) else 1

        n, d = abs(dividend), abs(divisor)
        ans = 0

        while n >= d:
            p = 0
            while n >= (d << p):
                p += 1

            p -= 1
            n -= (d << p)
            ans += (1 << p)

        return min(max(sign * ans, -2**31), 2**31 - 1)
```

### 🐍 Python 2: 💡Master Bit Manipulation |✅Beats 100%[0ms] — [`Solution0029_DivideTwoIntegers_Approach2.py`](./Solution0029_DivideTwoIntegers_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Every integer can be represented as a sum of powers of 2.

For example:

So when dividing, we try to subtract the largest possible chunks that are powers of the divisor, i.e.,
divisor × 2^k — instead of subtracting divisor one at a time.

Why?
➡️ This is much faster and mimics how computers handle numbers in binary.

 Analogy: How You'd Count Fast
Say you want to subtract 3 from 39. Instead of doing:

You do:

You used 3 powers of 2 (8, 4, 1) → so the answer is 8 + 4 + 1 = 13.

That’s bitwise division using left shifts!! Easy Right

---

**Step-by-Step Example**

Let’s divide:

Step 1: Convert both to positive
-
Already positive.

Step 2: Find largest 3 × 2^x ≤ 39
-
We try:

So largest power is 2^3 = 8, and we subtract 24 from 39
Add 8 to result

Remaining = 15

Step 3: Repeat
-

So final answer:
-

✅ Correct! 39 ÷ 3 = 13

---

**What are we actually doing(Algorithm):-**

<!-- Describe your approach to solving the problem. -->
1. Double the divisor using left shift divisor << shift until it's just under dividend.

2. Subtract that chunk from dividend.

3. Add the shift power (i.e., 1 << shift) to result.

4. Repeat with the reduced dividend.

🧠 Why This Works
-
- Every number is a sum of powers of 2 in binary.

- Left shift efficiently multiplies by powers of 2.

- Bitwise tricks are close to how CPUs divide without using /.

---
**Complexity**

Time complexity: O(Log n)
-
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Because we subtract using exponentially growing steps (powers of 2), which is very fast.

Space complexity: O(1)
-
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Everything is done in a constant space.

---

**✅ Please Upvote if you found this helpful📈**

_Explanation source: [original post](https://leetcode.com/problems/divide-two-integers/solutions/6795720/)_

```python
class Solution0029_DivideTwoIntegers_Approach2:
    def divide(self, dividend: int, divisor: int) -> int:
        # Handle overflow
        if dividend == -2**31 and divisor == -1:
            return 2**31 - 1

        a, b = abs(dividend), abs(divisor)
        result = 0

        while a >= b:
            temp = b
            multiple = 1

            while a >= (temp << 1):
                temp <<= 1
                multiple <<= 1

            a -= temp
            result += multiple

        # Apply sign
        if (dividend > 0) != (divisor > 0):
            result = -result

        return result
```

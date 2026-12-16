[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3099 — Harshad Number (Python)

## 📖 Problem Statement

An integer divisible by the **sum** of its digits is said to be a **Harshad** number. You are given an integer `x`. Return _the sum of the digits_ of __`x` __ if __`x` __ is a **Harshad** number, otherwise, return __`-1` _._

**Example 1:**

**Input:** x = 18

**Output:** 9

**Explanation:**

The sum of digits of `x` is `9`. `18` is divisible by `9`. So `18` is a Harshad number and the answer is `9`.

**Example 2:**

**Input:** x = 23

**Output:** -1

**Explanation:**

The sum of digits of `x` is `5`. `23` is not divisible by `5`. So `23` is not a Harshad number and the answer is `-1`.

**Constraints:**

  * `1 <= x <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3099_HarshadNumber_test.py`](../../../../../../test/python/math_bits/lc_3099_harshad_number/Solution3099_HarshadNumber_test.py)

### 🐍 Python 1: 😼 String vs Digit Math — [`Solution3099_HarshadNumber.py`](./Solution3099_HarshadNumber.py)

#### 📝 Explanation

**1 String Conversion**

The most direct way to get at each digit is to turn `x` into a string and walk over its characters. Subtracting `'0'` from a digit character gives its numeric value. Once we have the digit sum, we check whether `x` is divisible by it.

- **Time Complexity:** $O(\log_{10} x)$, one step per digit
- **Space Complexity:** $O(\log_{10} x)$ for the string

**Idea 1**

We don't need a string to read digits. `x % 10` gives the last digit, and `x / 10` (integer division) drops it. Repeat until nothing is left:

We loop on a copy `c`, because we still need the original `x` for the divisibility check.

**2 Digit Extraction Loop**

_Note: The `x <= 9` early return is only a shortcut. Without it the loop produces the same result, since a single digit number is its own digit sum._

- **Time Complexity:** $O(\log_{10} x)$
- **Space Complexity:** $O(1)$

**Idea 2**

The constraints say $1 \le x \le 100$, so `x` has at most 3 digits. Instead of looping, we can read all three positions directly:

$$
\text{sum} = \left\lfloor \frac{x}{100} \right\rfloor + \left( \left\lfloor \frac{x}{10} \right\rfloor \bmod 10 \right) + (x \bmod 10)
$$

If `x` has fewer digits, the missing positions are simply $0$, so no special cases are needed.

_Note: It is tempting to use `x / 10 + x % 10`, since almost every input has at most 2 digits. This breaks for `x = 100`: it computes $10 + 0 = 10$, while the real digit sum is $1$._

**3 Constraint Unrolled Math**

- **Time Complexity:** $O(1)$
- **Space Complexity:** $O(1)$

---

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/harshad-number/solutions/8620474/)_

```python
class Solution3099_HarshadNumber:
    def sumOfTheDigitsOfHarshadNumber(self, x):
        # Intuition: read every digit as a char and add it up
        s = str(x)
        sum = 0
        for c in s:
            sum += ord(c) - ord('0')
        return sum if x % sum == 0 else -1
```

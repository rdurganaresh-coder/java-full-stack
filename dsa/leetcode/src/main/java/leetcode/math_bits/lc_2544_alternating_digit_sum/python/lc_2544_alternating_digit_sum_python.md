[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2544 — Alternating Digit Sum (Python)

## 📖 Problem Statement

You are given a positive integer `n`. Each digit of `n` has a sign according to the following rules:

  * The **most significant digit** is assigned a **positive** sign.
  * Each other digit has an opposite sign to its adjacent digits.



Return _the sum of all digits with their corresponding sign_.

**Example 1:**
    
    
    **Input:** n = 521
    **Output:** 4
    **Explanation:** (+5) + (-2) + (+1) = 4.
    

**Example 2:**
    
    
    **Input:** n = 111
    **Output:** 1
    **Explanation:** (+1) + (-1) + (+1) = 1.
    

**Example 3:**
    
    
    **Input:** n = 886996
    **Output:** 0
    **Explanation:** (+8) + (-8) + (+6) + (-9) + (+9) + (-6) = 0.
    

**Constraints:**

  * `1 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2544_AlternatingDigitSum_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2544_alternating_digit_sum/Solution2544_AlternatingDigitSum_Approach1_test.py) · [`Solution2544_AlternatingDigitSum_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2544_alternating_digit_sum/Solution2544_AlternatingDigitSum_Approach2_test.py)

### 🐍 Python 1: 2544. Alternating Digit Sum, Time complexity: O(N), Space complexity: O(1) — [`Solution2544_AlternatingDigitSum_Approach1.py`](./Solution2544_AlternatingDigitSum_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/alternating-digit-sum/solutions/6176322/)_

```python
class Solution2544_AlternatingDigitSum_Approach1:
    def alternateDigitSum(self, num):
        num_str = str(num)
        digits = [int(d) for d in list(num_str)]
        len_digits = len(digits)

        ret_val = 0
        i = 0
        while (i < len_digits):
            ret_val += digits[i] if (i % 2 == 0) else - digits[i]
            i += 1

        return ret_val
```

### 🐍 Python 2: 💯 Beats 100% | No String Conversion | Beginner-Friendly Solution | Java | C++ | Python — [`Solution2544_AlternatingDigitSum_Approach2.py`](./Solution2544_AlternatingDigitSum_Approach2.py)

#### 📝 Explanation

**Intuition**

Many of the solutions convert the number to a string to iterate over its digits. However, that's unnecessary!
We can directly extract digits using the modulo (% 10) and division (/ 10) operations. We just need to alternate between adding and subtracting digits while traversing from the last digit to the first.

**Approach**

1. Initialize two sums: `sum0` for digits at even positions and `sum1` for digits at odd positions (counting from the rightmost digit).
2. Use a `count` variable to keep track of the position while extracting digits.
3. Loop while `n` is not zero:
   - If `count` is even, add the current digit (`n % 10`) to `sum0`.
   - Otherwise, add it to `sum1`.
   - Remove the last digit (`n /= 10`) and increment `count`.
4. Finally, depending on whether the total digit count is even or odd, return the alternating sum:
   - If even, return `sum1 - sum0`.
   - If odd, return `sum0 - sum1`.

**Complexity**

- Time complexity:
O(log₁₀(n)), because we process each digit once.

- Space complexity:
 O(1) , as we use only a few integer variables.

**Why This Beats 100%**

- **No string conversion** – Many solutions first convert `n` to a string, which adds extra time and memory overhead.
- **Pure arithmetic** – We only use `%` and `/`, making the solution both faster and memory-efficient.

---

**Why is this beginner-friendly?**

- It uses only **basic arithmetic operations** (`%` and `/`) instead of string manipulation.
- It’s intuitive and shows how to handle digits mathematically.

---

**Would love your feedback!** If this helped you, consider upvoting so other beginners can find it too. 🚀

_Explanation source: [original post](https://leetcode.com/problems/alternating-digit-sum/solutions/6999375/)_

```python
class Solution2544_AlternatingDigitSum_Approach2(object):
    def alternateDigitSum(self, n):
        sum0, sum1, count = 0, 0, 0
        while n != 0:
            if count % 2 == 0:
                sum0 += n % 10
            else:
                sum1 += n % 10
            n //= 10
            count += 1
        return (sum1 - sum0) if count % 2 == 0 else (sum0 - sum1)
```

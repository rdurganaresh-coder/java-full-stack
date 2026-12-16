[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2520 — Count the Digits That Divide a Number (Python)

## 📖 Problem Statement

Given an integer `num`, return _the number of digits in`num` that divide _`num`.

An integer `val` divides `nums` if `nums % val == 0`.

**Example 1:**
    
    
    **Input:** num = 7
    **Output:** 1
    **Explanation:** 7 divides itself, hence the answer is 1.
    

**Example 2:**
    
    
    **Input:** num = 121
    **Output:** 2
    **Explanation:** 121 is divisible by 1, but not 2. Since 1 occurs twice as a digit, we return 2.
    

**Example 3:**
    
    
    **Input:** num = 1248
    **Output:** 4
    **Explanation:** 1248 is divisible by all of its digits, hence the answer is 4.
    

**Constraints:**

  * `1 <= num <= 10^9`
  * `num` does not contain `0` as one of its digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2520_CountTheDigitsThatDivideANumber_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2520_count_the_digits_that_divide_a_number/Solution2520_CountTheDigitsThatDivideANumber_Approach1_test.py) · [`Solution2520_CountTheDigitsThatDivideANumber_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2520_count_the_digits_that_divide_a_number/Solution2520_CountTheDigitsThatDivideANumber_Approach2_test.py)

### 🐍 Python 1: Clean ✅ | Only 8 Lines ✍️ | Beats 100% 🚀 | Easy Explanation 🧠 | Beginner-Friendly 👶 — [`Solution2520_CountTheDigitsThatDivideANumber_Approach1.py`](./Solution2520_CountTheDigitsThatDivideANumber_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem asks us to count how many digits in a number can evenly divide the original number. We need to extract each digit from the number, then check if the original number is divisible by that digit. We use digit extraction through repeated division and modulo operations.

**Approach**

We'll use digit extraction with divisibility testing:
1. **Digit extraction loop**: Use modulo and integer division to extract digits from right to left
2. **Divisibility check**: For each extracted digit, test if the original number is divisible by it
3. **Counter increment**: Increase count when we find a digit that divides the number evenly
4. **Number reduction**: Remove the processed digit using integer division by 10
5. **Termination**: Continue until all digits are processed (temp becomes 0)

This approach processes each digit exactly once while maintaining the original number for divisibility checks.

**Complexity**

- Time complexity: $$O(d)$$
  Where d is the number of digits in the number, as we process each digit once.

- Space complexity: $$O(1)$$
  We only use a constant amount of extra variables for counting and digit extraction.

_Explanation source: [original post](https://leetcode.com/problems/count-the-digits-that-divide-a-number/solutions/7207127/)_

```python
class Solution2520_CountTheDigitsThatDivideANumber_Approach1:
    def countDigits(self, num):
        count = 0
        temp = num

        while temp > 0:
            digit = temp % 10
            if num % digit == 0:
                count += 1
            temp //= 10

        return count
```

### 🐍 Python 2: 2520. Count the Digits That Divide a Number, Time complexity: O(N), Space complexity: O(N) — [`Solution2520_CountTheDigitsThatDivideANumber_Approach2.py`](./Solution2520_CountTheDigitsThatDivideANumber_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-the-digits-that-divide-a-number/solutions/6176282/)_

```python
from collections import defaultdict

class Solution2520_CountTheDigitsThatDivideANumber_Approach2:
    def countDigits(self, num):
        num_str = str(num)
        digits = [int(d) for d in list(num_str)]
        digit_to_freq_map = defaultdict(int)
        for digit in digits:
            digit_to_freq_map[digit] += 1

        ret_val = 0
        for digit, freq in digit_to_freq_map.items():
            ret_val += freq if (num % digit == 0) else 0

        return ret_val
```

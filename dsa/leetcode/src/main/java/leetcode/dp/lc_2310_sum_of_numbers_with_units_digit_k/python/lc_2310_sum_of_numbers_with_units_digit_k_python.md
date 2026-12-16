[← Back to Dynamic Programming](../../README.md)

# 🧩 #2310 — Sum of Numbers With Units Digit K (Python)

## 📖 Problem Statement

Given two integers `num` and `k`, consider a set of positive integers with the following properties:

  * The units digit of each integer is `k`.
  * The sum of the integers is `num`.



Return _the**minimum** possible size of such a set, or _`-1` _if no such set exists._

Note:

  * The set can contain multiple instances of the same integer, and the sum of an empty set is considered `0`.
  * The **units digit** of a number is the rightmost digit of the number.



**Example 1:**
    
    
    **Input:** num = 58, k = 9
    **Output:** 2
    **Explanation:**
    One valid set is [9,49], as the sum is 58 and each integer has a units digit of 9.
    Another valid set is [19,39].
    It can be shown that 2 is the minimum possible size of a valid set.
    

**Example 2:**
    
    
    **Input:** num = 37, k = 2
    **Output:** -1
    **Explanation:** It is not possible to obtain a sum of 37 using only integers that have a units digit of 2.
    

**Example 3:**
    
    
    **Input:** num = 0, k = 7
    **Output:** 0
    **Explanation:** The sum of an empty set is considered 0.
    

**Constraints:**

  * `0 <= num <= 3000`
  * `0 <= k <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2310_SumOfNumbersWithUnitsDigitK_Approach1_test.py`](../../../../../../test/python/dp/lc_2310_sum_of_numbers_with_units_digit_k/Solution2310_SumOfNumbersWithUnitsDigitK_Approach1_test.py) · [`Solution2310_SumOfNumbersWithUnitsDigitK_Approach2_test.py`](../../../../../../test/python/dp/lc_2310_sum_of_numbers_with_units_digit_k/Solution2310_SumOfNumbersWithUnitsDigitK_Approach2_test.py)

### 🐍 Python 1: Simple Solution — [`Solution2310_SumOfNumbersWithUnitsDigitK_Approach1.py`](./Solution2310_SumOfNumbersWithUnitsDigitK_Approach1.py)

#### 📝 Explanation

**Int**

Numbers we are looking for:

Last digit is important is last digit sum matches then we can have a solution

So if we choose x numbers: Their last digits add up

To make total sum end with same digit as num:

We need:

**Please upvote**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-numbers-with-units-digit-k/solutions/8192977/)_

```python
class Solution2310_SumOfNumbersWithUnitsDigitK_Approach1:
    def minimumNumbers(self, num: int, k: int) -> int:
        # Empty set check
        if num == 0:
            return 0

        # Try all possible counts
        for x in range(1, 11):
            if (x * k) % 10 == num % 10 and x * k <= num:
                return x

        return -1
```

### 🐍 Python 2: 💡 Super Simple Math Trick to Solve This in O(1) ! || Beats 100% 🔥🔥🔥 — [`Solution2310_SumOfNumbersWithUnitsDigitK_Approach2.py`](./Solution2310_SumOfNumbersWithUnitsDigitK_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are given a number num and a digit k. We want to find the minimum number of positive integers, each ending in digit k, whose sum is exactly num. If it's not possible, we return -1.

Let’s break it down with an example:

**Example:**
- num = 58, k = 9
We need numbers ending in 9 whose sum is 58.

Check:

- 1 × 9 = 9 → units digit 9 ≠ 8 → ❌
- 2 × 9 = 18 → units digit 8 == 8 → ✅

So we can use two numbers ending in 9, such as 49 + 9 or 29 + 29. The key insight is:

Once the units digit of i × k matches the units digit of num, the rest of the digits can be adjusted using repetition.
We only need to check i = 1 to 10:

- Because units digits repeat every 10 steps.
- If no match found in 1–10, then it's impossible.

Also, if num == 0, we don't need any numbers.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Edge case: If num == 0, return 0.
2. Loop i from 1 to 10:
   - If i * k <= num and (i * k) % 10 == num % 10, return i.
3. If loop ends with no match, return -1.

**Complexity**

**Time complexity: **O(1)**

  We only check up to 10 values, so the runtime is constant.

**Space complexity: **O(1)**

   No extra space used.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-numbers-with-units-digit-k/solutions/6784379/)_

```python
class Solution2310_SumOfNumbersWithUnitsDigitK_Approach2:
    def minimumNumbers(self, num: int, k: int) -> int:
        if num==0:
            return 0

        for i in range(1,11):

            if i*k<=num and (i*k)%10==num%10:
                return i


        return -1
```

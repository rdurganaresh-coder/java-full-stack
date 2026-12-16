[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2894 — Divisible and Non-divisible Sums Difference (Python)

## 📖 Problem Statement

You are given positive integers `n` and `m`.

Define two integers as follows:

  * `num1`: The sum of all integers in the range `[1, n]` (both **inclusive**) that are **not divisible** by `m`.
  * `num2`: The sum of all integers in the range `[1, n]` (both **inclusive**) that are **divisible** by `m`.



Return _the integer_ `num1 - num2`.

**Example 1:**
    
    
    **Input:** n = 10, m = 3
    **Output:** 19
    **Explanation:** In the given example:
    - Integers in the range [1, 10] that are not divisible by 3 are [1,2,4,5,7,8,10], num1 is the sum of those integers = 37.
    - Integers in the range [1, 10] that are divisible by 3 are [3,6,9], num2 is the sum of those integers = 18.
    We return 37 - 18 = 19 as the answer.
    

**Example 2:**
    
    
    **Input:** n = 5, m = 6
    **Output:** 15
    **Explanation:** In the given example:
    - Integers in the range [1, 5] that are not divisible by 6 are [1,2,3,4,5], num1 is the sum of those integers = 15.
    - Integers in the range [1, 5] that are divisible by 6 are [], num2 is the sum of those integers = 0.
    We return 15 - 0 = 15 as the answer.
    

**Example 3:**
    
    
    **Input:** n = 5, m = 1
    **Output:** -15
    **Explanation:** In the given example:
    - Integers in the range [1, 5] that are not divisible by 1 are [], num1 is the sum of those integers = 0.
    - Integers in the range [1, 5] that are divisible by 1 are [1,2,3,4,5], num2 is the sum of those integers = 15.
    We return 0 - 15 = -15 as the answer.
    

**Constraints:**

  * `1 <= n, m <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2894_divisible_and_non_divisible_sums_difference/Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach1_test.py) · [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2894_divisible_and_non_divisible_sums_difference/Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2_test.py) · [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2894_divisible_and_non_divisible_sums_difference/Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach1.py`](./Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach1.py)

```python
class Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach1:
    def differenceOfSums(self, n: int, m: int) -> int:
        return sum(x if x % m != 0 else -x for x in range(1, n + 1))
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2.py`](./Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2.py)

```python
class Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2:
    def differenceOfSums(self, n: int, m: int) -> int:
        k = n // m
        return n * (n + 1) // 2 - k * (k + 1) * m
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 | SPACE O(1) | ✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3.py`](./Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3.py)

#### 📝 Explanation

-----

---

**APPROACH 1 (EASY)**

No explanation required, Therefore let's move to optimising it.

-----
**BRUTEFORCE**

----
**APPROACH 2**

----

**🧠 **Intuition**

The goal is to compute the difference between the sum of all numbers from `1` to `n` **that are not divisible by `m`**, and the sum of all numbers **that are divisible by `m`**.
Rather than iterating through all numbers, we can use **arithmetic series formulas** for constant-time computation.

---

**🧭 **Approach**

1. **Total sum** of numbers from `1` to `n` can be calculated using the formula:

   $$
   \text{totalSum} = \frac{n(n + 1)}{2}
   $$
2. **Sum of numbers divisible by `m`** in that range can also be computed using:

   * Count of divisible numbers:

     $$
     \text{divisibleCount} = \left\lfloor \frac{n}{m} \right\rfloor
     $$
   * Their sum:

     $$
     \text{divisibleSum} = m \cdot \frac{\text{divisibleCount} \cdot (\text{divisibleCount} + 1)}{2}
     $$
3. The required result is:

   $$
   \text{Sum of not divisible} - \text{Sum of divisible} = \text{totalSum} - 2 \cdot \text{divisibleSum}
   $$

---

**⏱️ **Complexity**

* **Time Complexity:**

  $$
  O(1)
  $$

  All operations are based on constant-time arithmetic.

* **Space Complexity:**

  $$
  O(1)
  $$

  Only a few variables are used.

---

**✅ **Code**

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/solutions/6785087/)_

```python
class Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3:
    def differenceOfSums(self, n: int, m: int) -> int:
        total_sum = n * (n + 1) // 2
        divisible_count = n // m
        divisible_sum = m * divisible_count * (divisible_count + 1) // 2
        return total_sum - 2 * divisible_sum
```

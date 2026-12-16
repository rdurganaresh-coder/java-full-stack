[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1837 — Sum of Digits in Base K (Python)

## 📖 Problem Statement

Given an integer `n` (in base `10`) and a base `k`, return _the**sum** of the digits of _`n` _**after** converting _`n` _from base_`10` _to base_`k`.

After converting, each digit should be interpreted as a base `10` number, and the sum should be returned in base `10`.

**Example 1:**
    
    
    **Input:** n = 34, k = 6
    **Output:** 9
    **Explanation:** 34 (base 10) expressed in base 6 is 54. 5 + 4 = 9.
    

**Example 2:**
    
    
    **Input:** n = 10, k = 10
    **Output:** 1
    **Explanation:** n is already in base 10. 1 + 0 = 1.
    

**Constraints:**

  * `1 <= n <= 100`
  * `2 <= k <= 10`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1837_SumOfDigitsInBaseK_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1837_sum_of_digits_in_base_k/Solution1837_SumOfDigitsInBaseK_Approach1_test.py) · [`Solution1837_SumOfDigitsInBaseK_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1837_sum_of_digits_in_base_k/Solution1837_SumOfDigitsInBaseK_Approach2_test.py)

### 🐍 Python 1: Base-K Breakdown - Python3 | Python | Java | C++ — [`Solution1837_SumOfDigitsInBaseK_Approach1.py`](./Solution1837_SumOfDigitsInBaseK_Approach1.py)

#### 📝 Explanation

**Intuition**

We need to convert the given decimal number `n` into base `k` and calculate the sum of its digits.

Instead of explicitly converting the number into a string, we can extract its digits directly using two mathematical operations:

- **Modulo (`%`)**: Extracts the last digit in base `k`.
- **Integer Division (`//`)**: Removes the last digit in base `k`.

We repeat these operations until `n` becomes 0 and add every extracted digit to `total`.

---

**Approach**

1. Initialize `total = 0` to store the sum of digits.
2. Run a `while` loop as long as `n > 0`.
3. Use `n % k` to extract the last digit in base `k`.
4. Add the extracted digit to `total`.
5. Use `n // k` to remove the last digit.
6. Repeat until `n` becomes 0.
7. Return `total`.

---

**Dry Run**

Input: `n = 34, k = 6`

| Iteration | n  | n % k | total | n // k |
| --------- | -- | ----- | ----- | ------ |
| 1         | 34 | 4     | 4     | 5      |
| 2         | 5  | 5     | 9     | 0      |

Output: 9

Explanation:

- 34 in base 6 = `54`
- Sum of digits = 5 + 4 = **9**

---

**Complexity**

- **Time Complexity:** $O(\log_k n)$

  Each iteration divides `n` by `k`. Therefore, the loop runs approximately $\log_k n$ times.

- **Space Complexity:** $O(1)$

  We use only one extra variable, `total`, and perform the calculations without creating additional data structures.

---

_Explanation source: [original post](https://leetcode.com/problems/sum-of-digits-in-base-k/solutions/8611546/)_

```python
class Solution1837_SumOfDigitsInBaseK_Approach1:
    def sumBase(self, n: int, k: int) -> int:
        total = 0
        while n > 0:
            total = n % k + total
            n //= k
        return total
```

### 🐍 Python 2: 🌟 Simplest Solution For Beginners | 100% Beats 💯🔥🗿 — [`Solution1837_SumOfDigitsInBaseK_Approach2.py`](./Solution1837_SumOfDigitsInBaseK_Approach2.py)

```python
class Solution1837_SumOfDigitsInBaseK_Approach2:
    def sumBase(self, n: int, k: int) -> int:
        digits = []
        while n > 0:
            digits.append(int(n % k))
            n //= k
        return sum(digits)
```

[← Back to Binary Search](../../README.md)

# 🧩 #633 — Sum of Square Numbers (Python)

## 📖 Problem Statement

Given a non-negative integer `c`, decide whether there're two integers `a` and `b` such that `a^2 + b^2 = c`.

**Example 1:**
    
    
    **Input:** c = 5
    **Output:** true
    **Explanation:** 1 * 1 + 2 * 2 = 5
    

**Example 2:**
    
    
    **Input:** c = 3
    **Output:** false
    

**Constraints:**

  * `0 <= c <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0633_SumOfSquareNumbers_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0633_sum_of_square_numbers/Solution0633_SumOfSquareNumbers_Approach1_test.py) · [`Solution0633_SumOfSquareNumbers_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0633_sum_of_square_numbers/Solution0633_SumOfSquareNumbers_Approach2_test.py) · [`Solution0633_SumOfSquareNumbers_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0633_sum_of_square_numbers/Solution0633_SumOfSquareNumbers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0633_SumOfSquareNumbers_Approach1.py`](./Solution0633_SumOfSquareNumbers_Approach1.py)

```python
class Solution0633_SumOfSquareNumbers_Approach1:
    def judgeSquareSum(self, c: int) -> bool:
        a = 0
        while a * a <= c:
            b = 0
            while b * b <= c:
                if a * a + b * b == c:
                    return True
                b += 1
            a += 1
        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0633_SumOfSquareNumbers_Approach2.py`](./Solution0633_SumOfSquareNumbers_Approach2.py)

```python
class Solution0633_SumOfSquareNumbers_Approach2:
    def judgeSquareSum(self, c: int) -> bool:
        a = 0
        while a * a <= c:
            b = c - a * a
            i = 1
            sum = 0
            while sum < b:
                sum += i
                i += 2
            if sum == b:
                return True
            a += 1
        return False
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0633_SumOfSquareNumbers_Approach3.py`](./Solution0633_SumOfSquareNumbers_Approach3.py)

```python
class Solution0633_SumOfSquareNumbers_Approach3:
    def judgeSquareSum(self, c):
        a = 0
        while a * a <= c:
            b = (c - a * a) ** 0.5
            if b == int(b):
                return True
            a += 1
        return False
```

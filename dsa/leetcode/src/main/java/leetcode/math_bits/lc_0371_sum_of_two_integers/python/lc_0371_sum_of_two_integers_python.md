[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #371 — Sum of Two Integers (Python)

## 📖 Problem Statement

Given two integers `a` and `b`, return _the sum of the two integers without using the operators_ `+` _and_ `-`.

**Example 1:**
    
    
    **Input:** a = 1, b = 2
    **Output:** 3
    

**Example 2:**
    
    
    **Input:** a = 2, b = 3
    **Output:** 5
    

**Constraints:**

  * `-1000 <= a, b <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0371_SumOfTwoIntegers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0371_sum_of_two_integers/Solution0371_SumOfTwoIntegers_Approach1_test.py) · [`Solution0371_SumOfTwoIntegers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0371_sum_of_two_integers/Solution0371_SumOfTwoIntegers_Approach2_test.py)

### 🐍 Python 1: [Python3] Math solution with explanation — [`Solution0371_SumOfTwoIntegers_Approach1.py`](./Solution0371_SumOfTwoIntegers_Approach1.py)

#### 📝 Explanation

The main idea is the school formulas for the logarithm:
1)
2)

The first gives us the opportunity to get the sum of the logarithms of numbers, and the second to get the numbers themselves directly.
math.log(x) method returns the natural logarithm of a number, or the logarithm of number to base math.log(x, base).
Once there were about 15 testcases for this task and there were no problems with zeros. So now I had to add a couple of conditions for such cases.

or even shorter:

**upd**: well, adding new test cases like a = 1000, b = 1 makes the above math solution irrelevant. We will either get an **overflow**, or get an error when we try to **logarithmize infinity**, or just get a **math range error**. So we have to change the **base of the logarithm** to fit the current constraints:

shorter version:

_Explanation source: [original post](https://leetcode.com/problems/sum-of-two-integers/solutions/3297819/)_

```python
class Solution0371_SumOfTwoIntegers_Approach1:
    def getSum(self, a: int, b: int) -> int:
        if a == 0 and b != 0:
            return b
        elif b == 0 and a != 0:
            return a

        return int(log(exp(a) * exp(b)))
```

### 🐍 Python 2: NeetCode Python — [`Solution0371_SumOfTwoIntegers_Approach2.py`](./Solution0371_SumOfTwoIntegers_Approach2.py)

```python
class Solution0371_SumOfTwoIntegers_Approach2:
    def getSum(self, a: int, b: int) -> int:
        def add(a, b):
            if not a or not b:
                return a or b
            return add(a ^ b, (a & b) << 1)

        if a * b < 0:  # assume a < 0, b > 0
            if a > 0:
                return self.getSum(b, a)
            if add(~a, 1) == b:  # -a == b
                return 0
            if add(~a, 1) < b:  # -a < b
                return add(~add(add(~a, 1), add(~b, 1)), 1)  # -add(-a, -b)

        return add(a, b)  # a*b >= 0 or (-a) > b > 0
```

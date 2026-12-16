[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2427 — Number of Common Factors (Python)

## 📖 Problem Statement

Given two positive integers `a` and `b`, return _the number of**common** factors of _`a` _and_`b`.

An integer `x` is a **common factor** of `a` and `b` if `x` divides both `a` and `b`.

**Example 1:**
    
    
    **Input:** a = 12, b = 6
    **Output:** 4
    **Explanation:** The common factors of 12 and 6 are 1, 2, 3, 6.
    

**Example 2:**
    
    
    **Input:** a = 25, b = 30
    **Output:** 2
    **Explanation:** The common factors of 25 and 30 are 1, 5.
    

**Constraints:**

  * `1 <= a, b <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2427_NumberOfCommonFactors_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2427_number_of_common_factors/Solution2427_NumberOfCommonFactors_Approach1_test.py) · [`Solution2427_NumberOfCommonFactors_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2427_number_of_common_factors/Solution2427_NumberOfCommonFactors_Approach2_test.py)

### 🐍 Python 1: 2427. Number of Common Factors, Time complexity: O(sqrt(N)), Space complexity: O(1) — [`Solution2427_NumberOfCommonFactors_Approach1.py`](./Solution2427_NumberOfCommonFactors_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(sqrt(N))
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-common-factors/solutions/6171871/)_

```python
import math

class Solution2427_NumberOfCommonFactors_Approach1:
    def commonFactors(self, num_1, num_2) -> int:
        divisors_1 = self.get_divisors(num_1)
        divisors_2 = self.get_divisors(num_2)

        return len(divisors_1.intersection(divisors_2))

    def get_divisors(self, num):
        ret_val = set()

        n = 1
        while n <= math.sqrt(num):
            if (num % n == 0) :
                if (num / n == n) :
                    ret_val.add(n)
                else :
                    ret_val.add(n)
                    ret_val.add(num//n)
            n = n + 1 

        return ret_val
```

### 🐍 Python 2: Number of Common Factors — [`Solution2427_NumberOfCommonFactors_Approach2.py`](./Solution2427_NumberOfCommonFactors_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem requires us to find the number of common factors (divisors) of two given numbers, a and b. A number x is a common factor of a and b if both a and b are divisible by x.

**Approach**

1. Identify the smaller of the two numbers (m = min(a, b)) because any common factor cannot be larger than this value.

2. Iterate from 1 to m, checking if i is a factor of both a and b.

3. If i divides both numbers, increment the counter.

4. Return the final count of common factors.

**Complexity**

- Time complexity: O(min(a,b))
We iterate up to the smaller of a and b, checking divisibility in each step.

    In the worst case (when a and b are equal), we check up to a or b.

- Space complexity: O(1)
Only a few integer variables (m, c, i) are used, requiring constant space.

_Explanation source: [original post](https://leetcode.com/problems/number-of-common-factors/solutions/6558414/)_

```python
class Solution2427_NumberOfCommonFactors_Approach2:
    def commonFactors(self, a: int, b: int) -> int:
        m = min(a,b)
        c = 0
        for i in range(1,m+1):
            if a%i==0 and b%i==0:
                c+=1
        return c
```

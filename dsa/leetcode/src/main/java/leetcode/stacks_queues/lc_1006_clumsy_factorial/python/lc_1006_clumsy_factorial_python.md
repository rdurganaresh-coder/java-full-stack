[← Back to Stacks & Queues](../../README.md)

# 🧩 #1006 — Clumsy Factorial (Python)

## 📖 Problem Statement

The **factorial** of a positive integer `n` is the product of all positive integers less than or equal to `n`.

  * For example, `factorial(10) = 10 * 9 * 8 * 7 * 6 * 5 * 4 * 3 * 2 * 1`.



We make a **clumsy factorial** using the integers in decreasing order by swapping out the multiply operations for a fixed rotation of operations with multiply `'*'`, divide `'/'`, add `'+'`, and subtract `'-'` in this order.

  * For example, `clumsy(10) = 10 * 9 / 8 + 7 - 6 * 5 / 4 + 3 - 2 * 1`.



However, these operations are still applied using the usual order of operations of arithmetic. We do all multiplication and division steps before any addition or subtraction steps, and multiplication and division steps are processed left to right.

Additionally, the division that we use is floor division such that `10 * 9 / 8 = 90 / 8 = 11`.

Given an integer `n`, return _the clumsy factorial of_`n`.

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** 7
    **Explanation:** 7 = 4 * 3 / 2 + 1
    

**Example 2:**
    
    
    **Input:** n = 10
    **Output:** 12
    **Explanation:** 12 = 10 * 9 / 8 + 7 - 6 * 5 / 4 + 3 - 2 * 1
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1006_ClumsyFactorial_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1006_clumsy_factorial/Solution1006_ClumsyFactorial_Approach1_test.py) · [`Solution1006_ClumsyFactorial_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1006_clumsy_factorial/Solution1006_ClumsyFactorial_Approach2_test.py)

### 🐍 Python 1: Beats 100% in 0ms using Python. — [`Solution1006_ClumsyFactorial_Approach1.py`](./Solution1006_ClumsyFactorial_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/clumsy-factorial/solutions/6248435/)_

```python
class Solution1006_ClumsyFactorial_Approach1:
    def clumsy(self, n: int) -> int:
        if n==4:
            return 7
        elif n==1:
            return 1
        elif n==2:
            return 2
        elif n==3:
            return 6
        if n%4==0:
            return (n+1)
        elif n%4==1:
            return (n+2)
        elif n%4==2:
            return (n+2)
        else:
            return (n-1)
```

### 🐍 Python 2: python3 — [`Solution1006_ClumsyFactorial_Approach2.py`](./Solution1006_ClumsyFactorial_Approach2.py)

```python
class Solution1006_ClumsyFactorial_Approach2(object):
    def clumsy(self, n):
       if n == 1:
            return 1
       elif n == 2:
            return 2
       elif n == 3:
            return 6
       elif n == 4:
            return 7
       else:
            if n % 4 == 0:
                return n + 1
            elif n % 4 <= 2:
                return n + 2
            else:
                return n - 1
```

[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2443 — Sum of Number and Its Reverse (Python)

## 📖 Problem Statement

Given a **non-negative** integer `num`, return `true` _if_`num` _can be expressed as the sum of any**non-negative** integer and its reverse, or _`false` _otherwise._

**Example 1:**

**Input:** num = 443

**Output:** true

**Explanation:**

172 + 271 = 443, where 271 is the reverse of 172. Therefore, we return true.

**Example 2:**

**Input:** num = 63

**Output:** false

**Explanation:**

63 cannot be expressed as the sum of a non-negative integer and its reverse. Therefore, we return false.

**Example 3:**

**Input:** num = 181

**Output:** true

**Explanation:**

140 + 041 = 181, where 041 represents 41, the reverse of 140. Reversed numbers may contain leading zeros. Therefore, we return true.

**Constraints:**

  * `0 <= num <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2443_SumOfNumberAndItsReverse_test.py`](../../../../../../test/python/math_bits/lc_2443_sum_of_number_and_its_reverse/Solution2443_SumOfNumberAndItsReverse_test.py)

### 🐍 Python 1: Simple Solution — [`Solution2443_SumOfNumberAndItsReverse.py`](./Solution2443_SumOfNumberAndItsReverse.py)

```python
class Solution2443_SumOfNumberAndItsReverse:
    def sumOfNumberAndReverse(self, num: int) -> bool:
        # Constraints are small so try every number
        if num == 0:
            return True
        for i in range(num):
            if i + int((str(i)[::-1])) == num:
                return True
        return False
```

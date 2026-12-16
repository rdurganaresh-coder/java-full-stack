[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2578 — Split With Minimum Sum (Python)

## 📖 Problem Statement

Given a positive integer `num`, split it into two non-negative integers `num1` and `num2` such that:

  * The concatenation of `num1` and `num2` is a permutation of `num`. 
    * In other words, the sum of the number of occurrences of each digit in `num1` and `num2` is equal to the number of occurrences of that digit in `num`.
  * `num1` and `num2` can contain leading zeros.



Return _the**minimum** possible sum of_ `num1` _and_ `num2`.

**Notes:**

  * It is guaranteed that `num` does not contain any leading zeros.
  * The order of occurrence of the digits in `num1` and `num2` may differ from the order of occurrence of `num`.



**Example 1:**
    
    
    **Input:** num = 4325
    **Output:** 59
    **Explanation:** We can split 4325 so that num1 is 24 and num2 is 35, giving a sum of 59. We can prove that 59 is indeed the minimal possible sum.
    

**Example 2:**
    
    
    **Input:** num = 687
    **Output:** 75
    **Explanation:** We can split 687 so that num1 is 68 and num2 is 7, which would give an optimal sum of 75.
    

**Constraints:**

  * `10 <= num <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2578_SplitWithMinimumSum_test.py`](../../../../../../test/python/math_bits/lc_2578_split_with_minimum_sum/Solution2578_SplitWithMinimumSum_test.py)

### 🐍 Python 1: 🌟 Simplest Solution Python3 💯🔥 — [`Solution2578_SplitWithMinimumSum.py`](./Solution2578_SplitWithMinimumSum.py)

```python
class Solution2578_SplitWithMinimumSum:
    def splitNum(self, num: int) -> int:
        nums = list(str(num))
        nums = sorted(nums)
        num1 = ""
        num2 = ""
        for i in range(1, len(nums)+1):
            if i % 2 !=0:
                num1 += nums[i-1]
            else:
                num2 += nums[i-1]
        return int(num1) + int(num2)
        print(num1)
        print(num2)
        print(nums)
```

[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2455 — Average Value of Even Numbers That Are Divisible by Three (Python)

## 📖 Problem Statement

Given an integer array `nums` of **positive** integers, return _the average value of all even integers that are divisible by_ `3` _._

Note that the **average** of `n` elements is the **sum** of the `n` elements divided by `n` and **rounded down** to the nearest integer.

**Example 1:**
    
    
    **Input:** nums = [1,3,6,10,12,15]
    **Output:** 9
    **Explanation:** 6 and 12 are even numbers that are divisible by 3. (6 + 12) / 2 = 9.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,4,7,10]
    **Output:** 0
    **Explanation:** There is no single number that satisfies the requirement, so return 0.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree_test.py`](../../../../../../test/python/math_bits/lc_2455_average_value_of_even_numbers_that_are_divisible_by_three/Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree_test.py)

### 🐍 Python 1: 2455. Average Value of Even Numbers That..., Time complexity: O(N), Space complexity: O(1) — [`Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree.py`](./Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/average-value-of-even-numbers-that-are-divisible-by-three/solutions/6172375/)_

```python
import math

class Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree:
    def averageValue(self, nums: List[int]) -> int:
        len_nums = len(nums)

        sum_even_nums_divisible_by_three = 0
        count_even_nums_divisible_by_three = 0
        i = 0
        while (i < len_nums):
            num = nums[i]
            if (num % 6 == 0):
                sum_even_nums_divisible_by_three += nums[i]
                count_even_nums_divisible_by_three += 1
            i += 1

        return math.floor(sum_even_nums_divisible_by_three / max(1, count_even_nums_divisible_by_three))
```

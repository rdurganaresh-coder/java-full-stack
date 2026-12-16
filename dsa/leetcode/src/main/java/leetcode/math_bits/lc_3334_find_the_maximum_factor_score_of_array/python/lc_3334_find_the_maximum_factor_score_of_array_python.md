[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3334 — Find the Maximum Factor Score of Array (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

The **factor score** of an array is defined as the _product_ of the LCM and GCD of all elements of that array.

Return the **maximum factor score** of `nums` after removing **at most** one element from it.

**Note** that _both_ the LCM and GCD of a single number are the number itself, and the _factor score_ of an **empty** array is 0.

**Example 1:**

**Input:** nums = [2,4,8,16]

**Output:** 64

**Explanation:**

On removing 2, the GCD of the rest of the elements is 4 while the LCM is 16, which gives a maximum factor score of `4 * 16 = 64`.

**Example 2:**

**Input:** nums = [1,2,3,4,5]

**Output:** 60

**Explanation:**

The maximum factor score of 60 can be obtained without removing any elements.

**Example 3:**

**Input:** nums = [3]

**Output:** 9

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 30`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3334_FindTheMaximumFactorScoreOfArray_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3334_find_the_maximum_factor_score_of_array/Solution3334_FindTheMaximumFactorScoreOfArray_Approach1_test.py) · [`Solution3334_FindTheMaximumFactorScoreOfArray_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3334_find_the_maximum_factor_score_of_array/Solution3334_FindTheMaximumFactorScoreOfArray_Approach2_test.py)

### 🐍 Python 1: Easy to follow Python Solution!!! — [`Solution3334_FindTheMaximumFactorScoreOfArray_Approach1.py`](./Solution3334_FindTheMaximumFactorScoreOfArray_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks for the maximum value of LCM(subarray) × GCD(subarray) after removing at most one element from the array. The natural idea is to try all possibilities: either remove no element or remove exactly one element at each position, then compute the LCM and GCD of the remaining array.
**Approach**

<!-- Describe your approach to solving the problem. -->
* If the array has only one element, the answer is simply nums[0] × nums[0].

* Initialize maxi to track the maximum product.

* First, compute the LCM and GCD of the entire array (without removing any element) and update maxi.

* Then, for each index i:

    * Create a temporary array tmp that excludes nums[i].

    * Compute the LCM and GCD of tmp by iterating through it.

    * Update maxi with LCM × GCD if it's larger.

    * Return maxi as the final answer.

* This brute-force approach checks all one-removal cases plus the no-removal case.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
* O(n**2) because for each of the n possible removals, we scan the remaining array to compute LCM and GCD
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
* O(n) because a temporary array of size up to n-1 is created for each removal.

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-factor-score-of-array/solutions/8351427/)_

```python
class Solution3334_FindTheMaximumFactorScoreOfArray_Approach1:
    def maxScore(self, nums: List[int]) -> int:
        from math import gcd, lcm
        lm = nums[0]
        gd = nums[0]
        maxi = -float('inf')
        n = len(nums)

        for i in range(1, n):
            lm = lcm(lm, nums[i])
            gd = gcd(gd, nums[i])
        maxi = max(maxi, lm*gd)

        if n == 1:
            return maxi

        for i in range(n):
            tmp = nums[:i] + nums[i+1:]
            lm = tmp[0]
            gd = tmp[0]
            for j in range(1, len(tmp)):
                lm = lcm(lm, tmp[j])
                gd = gcd(gd, tmp[j])
            maxi = max(maxi, lm*gd)

        return maxi
```

### 🐍 Python 2: Easiest Solution || Python ||  — [`Solution3334_FindTheMaximumFactorScoreOfArray_Approach2.py`](./Solution3334_FindTheMaximumFactorScoreOfArray_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-factor-score-of-array/solutions/6760924/)_

```python
import math
from functools import reduce

class Solution3334_FindTheMaximumFactorScoreOfArray_Approach2:
    def maxScore(self, nums: list[int]) -> int:
        if len(nums) == 1:
            return nums[0] * nums[0]
        if len(nums) == 0:
            return 0

        max_score = reduce(math.lcm, nums) * reduce(math.gcd, nums)
        lcm = gcd = 1

        for i in range(len(nums)):
            lcm = reduce(math.lcm, nums[:i] + nums[i+1:])
            gcd = reduce(math.gcd, nums[:i] + nums[i+1:])

            if lcm * gcd > max_score:
                max_score = lcm * gcd

        return max_score
```

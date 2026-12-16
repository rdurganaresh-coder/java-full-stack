[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2221 — Find Triangular Sum of an Array (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`, where `nums[i]` is a digit between `0` and `9` (**inclusive**).

The **triangular sum** of `nums` is the value of the only element present in `nums` after the following process terminates:

  1. Let `nums` comprise of `n` elements. If `n == 1`, **end** the process. Otherwise, **create** a new **0-indexed** integer array `newNums` of length `n - 1`.
  2. For each index `i`, where `0 <= i < n - 1`, **assign** the value of `newNums[i]` as `(nums[i] + nums[i+1]) % 10`, where `%` denotes modulo operator.
  3. **Replace** the array `nums` with `newNums`.
  4. **Repeat** the entire process starting from step 1.



Return _the triangular sum of_ `nums`.

**Example 1:**

![](../java/images/lc_2221_find_triangular_sum_of_an_array_img1.png)
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** 8
    **Explanation:**
    The above diagram depicts the process from which we obtain the triangular sum of the array.

**Example 2:**
    
    
    **Input:** nums = [5]
    **Output:** 5
    **Explanation:**
    Since there is only one element in nums, the triangular sum is the value of that element itself.

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2221_FindTriangularSumOfAnArray_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2221_find_triangular_sum_of_an_array/Solution2221_FindTriangularSumOfAnArray_Approach1_test.py) · [`Solution2221_FindTriangularSumOfAnArray_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2221_find_triangular_sum_of_an_array/Solution2221_FindTriangularSumOfAnArray_Approach2_test.py) · [`Solution2221_FindTriangularSumOfAnArray_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2221_find_triangular_sum_of_an_array/Solution2221_FindTriangularSumOfAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2221_FindTriangularSumOfAnArray_Approach1.py`](./Solution2221_FindTriangularSumOfAnArray_Approach1.py)

```python
class Solution2221_FindTriangularSumOfAnArray_Approach1:
    def triangularSum(self, nums: List[int]) -> int:
        while len(nums) > 1:
            new_nums = list()
            for i in range(len(nums) - 1):
                new_nums.append((nums[i] + nums[i + 1]) % 10)
            nums = new_nums
        return nums[0]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2221_FindTriangularSumOfAnArray_Approach2.py`](./Solution2221_FindTriangularSumOfAnArray_Approach2.py)

```python
class Solution2221_FindTriangularSumOfAnArray_Approach2:
    def triangularSum(self, nums: List[int]) -> int:
        n1 = len(nums) - 1

        # Precompute Pascal mod 5
        C5 = [[0]*5 for _ in range(5)]
        for i in range(5):
            C5[i][0] = 1
            C5[i][i] = 1
            for j in range(1, i):
                C5[i][j] = (C5[i-1][j-1] + C5[i-1][j]) % 5

        def comb_mod2(n, k):
            while n > 0 or k > 0:
                if k & 1 and not n & 1:
                    return 0
                n >>= 1
                k >>= 1
            return 1

        def comb_mod5(n, k):
            res = 1
            while n > 0 or k > 0:
                nd, kd = n % 5, k % 5
                if kd > nd:
                    return 0
                res = (res * C5[nd][kd]) % 5
                n //= 5
                k //= 5
            return res

        ans = 0
        for i, num in enumerate(nums):
            a2 = comb_mod2(n1, i)
            a5 = comb_mod5(n1, i)
            coeff_mod10 = (5 * a2 + 6 * a5) % 10
            ans = (ans + coeff_mod10 * num) % 10

        return ans
```

### 🐍 Python 3: Simple & Clean ✅ | Easy Explanation 📘 | Efficient ⚡ | Beats 100% 🚀 | Beginner-Friendly 👶 — [`Solution2221_FindTriangularSumOfAnArray_Approach3.py`](./Solution2221_FindTriangularSumOfAnArray_Approach3.py)

#### 📝 Explanation

**Intuition**

This problem asks us to find the final value after repeatedly reducing an array by creating a new array where each element is the sum of two adjacent elements from the previous array, continuing until a single element remains. The optimized approach uses Pascal's triangle coefficients - each element in the final result is determined by binomial coefficients multiplied by the original array values.

**Approach**

We'll use a mathematical optimization with combinatorics:
1. **Combinatorial insight**: The final value equals the sum of each original element multiplied by its binomial coefficient
2. **Coefficient calculation**: Use `comb(n-1, i)` to get the coefficient for position i
3. **Weighted sum**: Multiply each array element by its corresponding binomial coefficient
4. **Modulo operation**: Apply mod 10 at each step to keep values manageable
5. **Single-pass solution**: Calculate result directly without simulating intermediate arrays

This approach transforms an O(n²) simulation into an O(n) mathematical calculation by recognizing the underlying combinatorial pattern.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the array length, for computing binomial coefficients and weighted sum.

- Space complexity: $$O(1)$$
  We only use constant extra space for the accumulator, as binomial coefficient calculation is handled internally.

**Code (My initial approach but inefficient)**

**Code (Optimised)**

_Explanation source: [original post](https://leetcode.com/problems/find-triangular-sum-of-an-array/solutions/7234998/)_

```python
class Solution2221_FindTriangularSumOfAnArray_Approach3:
    def triangularSum(self, nums):
        l1 = []

        while len(nums) != 1:
            for i in range(len(nums)-1):
                number = (nums[i] + nums[i+1]) % 10
                l1.append(number)
            nums = l1[:]
            l1 = []
        return nums[0]
```

[← Back to Dynamic Programming](../../README.md)

# 🧩 #396 — Rotate Function (Python)

## 📖 Problem Statement

You are given an integer array `nums` of length `n`.

Assume `arr_k` to be an array obtained by rotating `nums` by `k` positions clock-wise. We define the **rotation function** `F` on `nums` as follow:

  * `F(k) = 0 * arr_k[0] + 1 * arr_k[1] + ... + (n - 1) * arr_k[n - 1].`



Return _the maximum value of_ `F(0), F(1), ..., F(n-1)`.

The test cases are generated so that the answer fits in a **32-bit** integer.

**Example 1:**
    
    
    **Input:** nums = [4,3,2,6]
    **Output:** 26
    **Explanation:**
    F(0) = (0 * 4) + (1 * 3) + (2 * 2) + (3 * 6) = 0 + 3 + 4 + 18 = 25
    F(1) = (0 * 6) + (1 * 4) + (2 * 3) + (3 * 2) = 0 + 4 + 6 + 6 = 16
    F(2) = (0 * 2) + (1 * 6) + (2 * 4) + (3 * 3) = 0 + 6 + 8 + 9 = 23
    F(3) = (0 * 3) + (1 * 2) + (2 * 6) + (3 * 4) = 0 + 2 + 12 + 12 = 26
    So the maximum value of F(0), F(1), F(2), F(3) is F(3) = 26.
    

**Example 2:**
    
    
    **Input:** nums = [100]
    **Output:** 0
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `-100 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0396_RotateFunction_Approach1_test.py`](../../../../../../test/python/dp/lc_0396_rotate_function/Solution0396_RotateFunction_Approach1_test.py) · [`Solution0396_RotateFunction_Approach2_test.py`](../../../../../../test/python/dp/lc_0396_rotate_function/Solution0396_RotateFunction_Approach2_test.py) · [`Solution0396_RotateFunction_Approach3_test.py`](../../../../../../test/python/dp/lc_0396_rotate_function/Solution0396_RotateFunction_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0396_RotateFunction_Approach1.py`](./Solution0396_RotateFunction_Approach1.py)

```python
class Solution0396_RotateFunction_Approach1:
    def maxRotateFunction(self, nums: List[int]) -> int:
        f, n, numSum = 0, len(nums), sum(nums)
        for i, num in enumerate(nums):
            f += i * num
        res = f
        for i in range(n - 1, 0, -1):
            f = f + numSum - n * nums[i]
            res = max(res, f)
        return res
```

### 🐍 Python 2: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0396_RotateFunction_Approach2.py`](./Solution0396_RotateFunction_Approach2.py)

#### 📝 Explanation

---

**Approach**

Let me define:

* `F(0)` = sum of `i * nums[i]`
* `sum` = total sum of all elements

Now I want to compute `F(1), F(2), ..., F(n-1)` efficiently.

After observing how rotation works, I realized:

When we move from `F(k)` to `F(k+1)`:

* Every element increases its index contribution by +1
* But the last element moves to index 0, so we need to subtract its contribution

So the formula becomes:

This means:

* Add total sum
* Subtract the element that moved from end to front multiplied by `n`

Steps:

1. Compute total sum of array
2. Compute `F(0)`
3. Use the formula to compute next values
4. Track maximum

---

_Explanation source: [original post](https://leetcode.com/problems/rotate-function/solutions/8120429/)_

```python
class Solution0396_RotateFunction_Approach2:
    def maxRotateFunction(self, nums: List[int]) -> int:
        n = len(nums)

        total_sum = 0
        F = 0

        for i in range(n):
            total_sum += nums[i]
            F += i * nums[i]

        result = F

        for k in range(1, n):
            F = F + total_sum - n * nums[n - k]
            result = max(result, F)

        return result
```

### 🐍 Python 3: beats 100% | Dynamic Programming + Math | Brute to optimal | video solution available — [`Solution0396_RotateFunction_Approach3.py`](./Solution0396_RotateFunction_Approach3.py)

#### 📝 Explanation

**Intuition**

steps:
1. compute sum = total sum of all elements and F(0) = sum (i*nums[i])
**2. formula: F(k) = F(k-1) + sum - n*nums[n-k] ***(explained in video how we get the formula)**

3. then iterate k from 1 to n-1 and find all values of F
4. update maximum everytime

_Explanation source: [original post](https://leetcode.com/problems/rotate-function/solutions/8120458/)_

```python
class Solution0396_RotateFunction_Approach3:
    def maxRotateFunction(self, nums: List[int]) -> int:
        n = len(nums)

        total_sum = sum(nums)
        F = sum(i * nums[i] for i in range(n))

        ans = F

        for k in range(1, n):
            F = F + total_sum - n * nums[n - k]
            ans = max(ans, F)

        return ans
```

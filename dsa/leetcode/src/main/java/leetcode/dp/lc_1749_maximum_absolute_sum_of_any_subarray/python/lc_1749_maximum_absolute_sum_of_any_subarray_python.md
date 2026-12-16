[← Back to Dynamic Programming](../../README.md)

# 🧩 #1749 — Maximum Absolute Sum of Any Subarray (Python)

## 📖 Problem Statement

You are given an integer array `nums`. The **absolute sum** of a subarray `[nums_l, nums_l+1, ..., nums_r-1, nums_r]` is `abs(nums_l + nums_l+1 + ... + nums_r-1 + nums_r)`.

Return _the**maximum** absolute sum of any **(possibly empty)** subarray of _`nums`.

Note that `abs(x)` is defined as follows:

  * If `x` is a negative integer, then `abs(x) = -x`.
  * If `x` is a non-negative integer, then `abs(x) = x`.



**Example 1:**
    
    
    **Input:** nums = [1,-3,2,3,-4]
    **Output:** 5
    **Explanation:** The subarray [2,3] has absolute sum = abs(2+3) = abs(5) = 5.
    

**Example 2:**
    
    
    **Input:** nums = [2,-5,1,-4,3,-2]
    **Output:** 8
    **Explanation:** The subarray [-5,1,-4] has absolute sum = abs(-5+1-4) = abs(-8) = 8.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach1_test.py`](../../../../../../test/python/dp/lc_1749_maximum_absolute_sum_of_any_subarray/Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach1_test.py) · [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2_test.py`](../../../../../../test/python/dp/lc_1749_maximum_absolute_sum_of_any_subarray/Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2_test.py) · [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3_test.py`](../../../../../../test/python/dp/lc_1749_maximum_absolute_sum_of_any_subarray/Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach1.py`](./Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach1.py)

```python
class Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach1:
    def maxAbsoluteSum(self, nums):
        min_prefix_sum = float("inf")
        max_prefix_sum = float("-inf")
        prefix_sum = 0
        max_abs_sum = 0

        for num in nums:
            # Prefix sum from index 0 to i
            prefix_sum += num

            # Minimum & Maximum prefix sum we have seen so far
            min_prefix_sum = min(min_prefix_sum, prefix_sum)
            max_prefix_sum = max(max_prefix_sum, prefix_sum)

            if prefix_sum >= 0:
                # If the prefix_sum is positive, we will get the difference
                # between prefix_sum & min_prefix_sum
                max_abs_sum = max(
                    max_abs_sum, max(prefix_sum, prefix_sum - min_prefix_sum)
                )
            elif prefix_sum <= 0:
                # If the prefix_sum is negative, we will get the absolute difference
                # between prefix_sum & max_prefix_sum
                max_abs_sum = max(
                    max_abs_sum,
                    max(abs(prefix_sum), abs(prefix_sum - max_prefix_sum)),
                )

        return max_abs_sum
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2.py`](./Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2.py)

```python
class Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2:
    def maxAbsoluteSum(self, nums):
        min_prefix_sum = 0
        max_prefix_sum = 0
        prefix_sum = 0

        for num in nums:
            prefix_sum += num

            min_prefix_sum = min(min_prefix_sum, prefix_sum)
            max_prefix_sum = max(max_prefix_sum, prefix_sum)

        return max_prefix_sum - min_prefix_sum
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3.py`](./Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3.py)

```python
class Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3:
    def maxAbsoluteSum(self, nums: List[int]) -> int:
        positive_sum = negative_sum = ans = 0
        for num in nums:
            positive_sum = max(0, positive_sum + num)
            negative_sum = min(0, negative_sum + num)
            ans = max(ans, positive_sum, abs(negative_sum))
        return ans
```

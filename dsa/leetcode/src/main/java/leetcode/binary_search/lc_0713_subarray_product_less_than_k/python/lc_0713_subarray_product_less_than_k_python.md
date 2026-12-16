[← Back to Binary Search](../../README.md)

# 🧩 #713 — Subarray Product Less Than K (Python)

## 📖 Problem Statement

You are given an array of integers `nums` and an integer `k`.

Return the number of contiguous subarrays where the **product** of all the elements in the **subarray** is **strictly less** than `k`.

**Example 1:**
    
    
    **Input:** nums = [10,5,2,6], k = 100
    **Output:** 8
    **Explanation:** The 8 subarrays that have product less than 100 are:
    [10], [5], [2], [6], [10, 5], [5, 2], [2, 6], [5, 2, 6]
    Note that [10, 5, 2] is not included as the product of 100 is not strictly less than k.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3], k = 0
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 3 * 10^4`
  * `1 <= nums[i] <= 1000`
  * `0 <= k <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0713_SubarrayProductLessThanK_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0713_subarray_product_less_than_k/Solution0713_SubarrayProductLessThanK_Approach1_test.py) · [`Solution0713_SubarrayProductLessThanK_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0713_subarray_product_less_than_k/Solution0713_SubarrayProductLessThanK_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0713_SubarrayProductLessThanK_Approach1.py`](./Solution0713_SubarrayProductLessThanK_Approach1.py)

```python
class Solution0713_SubarrayProductLessThanK_Approach1:
    def numSubarrayProductLessThanK(self, nums: List[int], k: int) -> int:
        # Handle edge cases where k is 0 or 1 (no subarrays possible)
        if k <= 1:
            return 0

        total_count = 0
        product = 1

        # Use two pointers to maintain a sliding window
        left = 0
        for right, num in enumerate(nums):
            product *= num  # Expand the window by including the element at the right pointer

            # Shrink the window from the left while the product is greater than or equal to k
            while product >= k:
                product //= nums[left]  # Remove the element at the left pointer from the product
                left += 1

            # Update the total count by adding the number of valid subarrays with the current window size
            total_count += right - left + 1  # right - left + 1 represents the current window size

        return total_count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0713_SubarrayProductLessThanK_Approach2.py`](./Solution0713_SubarrayProductLessThanK_Approach2.py)

```python
class Solution0713_SubarrayProductLessThanK_Approach2:
    def numSubarrayProductLessThanK(self, nums: List[int], k: int) -> int:
        if k == 0:
            return 0
        logK = math.log(k)

        # Calculate prefix sum of logarithms of elements
        logs_prefix_sum = [0]
        for num in nums:
            logs_prefix_sum.append(logs_prefix_sum[-1] + math.log(num))

        total_count = 0
        # Calculate subarray count with product less than k
        for i in range(len(logs_prefix_sum)):
            low, high = i + 1, len(logs_prefix_sum)
            while low < high:
                mid = (low + high) // 2
                if logs_prefix_sum[mid] < logs_prefix_sum[i] + logK - 1e-9:
                    low = mid + 1
                else:
                    high = mid
            total_count += low - i - 1

        return total_count
```

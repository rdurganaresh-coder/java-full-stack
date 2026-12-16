[← Back to Dynamic Programming](../../README.md)

# 🧩 #1746 — Maximum Subarray Sum After One Operation (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/maximum-subarray-sum-after-one-operation/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach1_test.py`](../../../../../../test/python/dp/lc_1746_maximum_subarray_sum_after_one_operation/Solution1746_MaximumSubarraySumAfterOneOperation_Approach1_test.py) · [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach2_test.py`](../../../../../../test/python/dp/lc_1746_maximum_subarray_sum_after_one_operation/Solution1746_MaximumSubarraySumAfterOneOperation_Approach2_test.py) · [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach3_test.py`](../../../../../../test/python/dp/lc_1746_maximum_subarray_sum_after_one_operation/Solution1746_MaximumSubarraySumAfterOneOperation_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach1.py`](./Solution1746_MaximumSubarraySumAfterOneOperation_Approach1.py)

```python
class Solution1746_MaximumSubarraySumAfterOneOperation_Approach1:
    def maxSumAfterOperation(self, nums: list[int]) -> int:
        n = len(nums)

        # Arrays to store the maximum sum of subarrays ending before and starting after each element
        max_left = [0] * n
        max_right = [0] * n

        # No subarray ends before the first element, so set max_left[0] to 0
        max_left[0] = 0
        for i in range(1, n):
            # Compute max_left[i]: the maximum subarray sum ending just before nums[i]
            max_left[i] = max(max_left[i - 1] + nums[i - 1], 0)

        # No subarray starts after the last element, so set max_right[n - 1] to 0
        max_right[n - 1] = 0
        for i in range(n - 2, -1, -1):
            # Compute max_right[i]: the maximum subarray sum starting just after nums[i]
            max_right[i] = max(max_right[i + 1] + nums[i + 1], 0)

        # Initialize the maximum sum as 0
        max_sum = 0

        # Iterate over each element in the array
        for i in range(n):
            # Calculate the maximum sum by combining the best left and right subarrays found for each element
            max_sum = max(max_sum, max_left[i] + nums[i] ** 2 + max_right[i])

        return max_sum
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach2.py`](./Solution1746_MaximumSubarraySumAfterOneOperation_Approach2.py)

```python
class Solution1746_MaximumSubarraySumAfterOneOperation_Approach2:
    def maxSumAfterOperation(self, nums):
        n = len(nums)
        # Initialize a DP table to store results of subproblems.
        dp = [[-1, -1] for _ in range(n)]

        max_sum = [0]

        # Call the recursive helper function to compute the result.
        self._get_max_sum_helper(0, nums, True, dp, max_sum)

        return max_sum[0]

    def _get_max_sum_helper(self, index, nums, can_square, dp, max_sum):
        if index == len(nums):
            return 0  # Base case: if we reach the end of the array, return 0.

        # If the result is already computed for this state, return it.
        if dp[index][1 if can_square else 0] != -1:
            return dp[index][1 if can_square else 0]

        # Case 1: Skip squaring the current element.
        next_sum_without_square = self._get_max_sum_helper(
            index + 1, nums, can_square, dp, max_sum
        )
        max_sum_without_square = nums[
            index
        ]  # The value itself if we don't square it.
        if next_sum_without_square > 0:
            max_sum_without_square += (
                next_sum_without_square  # Accumulate if positive.
            )

        # Case 2: Square the current element if allowed.
        max_sum_with_square = 0
        if can_square:
            max_sum_with_square = (
                nums[index] * nums[index]
            )  # Square the current element.
            next_sum_with_square = self._get_max_sum_helper(
                index + 1, nums, False, dp, max_sum
            )  # Don't square further.
            if next_sum_with_square > 0:
                max_sum_with_square += (
                    next_sum_with_square  # Accumulate if positive.
                )

        # Update the global max_sum if we find a better one.
        max_sum[0] = max(
            max_sum[0], max(max_sum_with_square, max_sum_without_square)
        )

        # Store the result in dp table and return the maximum of the two options.
        dp[index][1 if can_square else 0] = max(
            max_sum_with_square, max_sum_without_square
        )
        return dp[index][1 if can_square else 0]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1746_MaximumSubarraySumAfterOneOperation_Approach3.py`](./Solution1746_MaximumSubarraySumAfterOneOperation_Approach3.py)

```python
class Solution1746_MaximumSubarraySumAfterOneOperation_Approach3:
    def maxSumAfterOperation(self, nums: list[int]) -> int:
        n = len(nums)  # Get the size of the input array.

        # Initialize a DP table
        dp = [[0, 0] for _ in range(n)]

        # Base case
        dp[0][0] = nums[
            0
        ]  # Maximum sum with no squared element is just the first element.
        dp[0][1] = (
            nums[0] * nums[0]
        )  # Maximum sum with the first element squared.

        max_sum = dp[0][1]

        for index in range(1, n):
            # Option 1: Start a new subarray.
            # Option 2: Continue the previous subarray.
            dp[index][0] = max(nums[index], dp[index - 1][0] + nums[index])

            # Option 1: Start a new subarray.
            # Option 2: Square the current element.
            # Option 3: Do not square the element.
            dp[index][1] = max(
                max(
                    nums[index] * nums[index],
                    dp[index - 1][0] + nums[index] * nums[index],
                ),
                dp[index - 1][1] + nums[index],
            )

            # Update max_sum
            max_sum = max(max_sum, dp[index][1])

        return max_sum
```

[← Back to Dynamic Programming](../../README.md)

# 🧩 #494 — Target Sum (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `target`.

You want to build an **expression** out of nums by adding one of the symbols `'+'` and `'-'` before each integer in nums and then concatenate all the integers.

  * For example, if `nums = [2, 1]`, you can add a `'+'` before `2` and a `'-'` before `1` and concatenate them to build the expression `"+2-1"`.



Return the number of different **expressions** that you can build, which evaluates to `target`.

**Example 1:**
    
    
    **Input:** nums = [1,1,1,1,1], target = 3
    **Output:** 5
    **Explanation:** There are 5 ways to assign symbols to make the sum of nums be target 3.
    -1 + 1 + 1 + 1 + 1 = 3
    +1 - 1 + 1 + 1 + 1 = 3
    +1 + 1 - 1 + 1 + 1 = 3
    +1 + 1 + 1 - 1 + 1 = 3
    +1 + 1 + 1 + 1 - 1 = 3
    

**Example 2:**
    
    
    **Input:** nums = [1], target = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= nums.length <= 20`
  * `0 <= nums[i] <= 1000`
  * `0 <= sum(nums[i]) <= 1000`
  * `-1000 <= target <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0494_TargetSum_Approach1_test.py`](../../../../../../test/python/dp/lc_0494_target_sum/Solution0494_TargetSum_Approach1_test.py) · [`Solution0494_TargetSum_Approach2_test.py`](../../../../../../test/python/dp/lc_0494_target_sum/Solution0494_TargetSum_Approach2_test.py) · [`Solution0494_TargetSum_Approach3_test.py`](../../../../../../test/python/dp/lc_0494_target_sum/Solution0494_TargetSum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0494_TargetSum_Approach1.py`](./Solution0494_TargetSum_Approach1.py)

```python
class Solution0494_TargetSum_Approach1:
    def __init__(self):
        # Tracks the total number of ways to reach the target
        self.total_ways = 0

    def findTargetSumWays(self, nums: List[int], target: int) -> int:
        self.calculate_ways(nums, 0, 0, target)
        return self.total_ways

    def calculate_ways(
        self, nums: List[int], current_index: int, current_sum: int, target: int
    ):
        if current_index == len(nums):
            # Check if the current sum matches the target
            if current_sum == target:
                self.total_ways += 1
        else:

            # Include the current number with a positive sign
            self.calculate_ways(
                nums,
                current_index + 1,
                current_sum + nums[current_index],
                target,
            )

            # Include the current number with a negative sign
            self.calculate_ways(
                nums,
                current_index + 1,
                current_sum - nums[current_index],
                target,
            )
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0494_TargetSum_Approach2.py`](./Solution0494_TargetSum_Approach2.py)

```python
class Solution0494_TargetSum_Approach2:
    def findTargetSumWays(self, nums: List[int], target: int) -> int:
        self.total_sum = sum(nums)
        memo = [
            [float("-inf")] * (2 * self.total_sum + 1) for _ in range(len(nums))
        ]
        return self.calculate_ways(nums, 0, 0, target, memo)

    def calculate_ways(
        self,
        nums: List[int],
        current_index: int,
        current_sum: int,
        target: int,
        memo: List[List[int]],
    ) -> int:
        if current_index == len(nums):
            # Check if the current sum matches the target
            return 1 if current_sum == target else 0
        else:
            # Check if the result is already computed
            if memo[current_index][current_sum + self.total_sum] != float(
                "-inf"
            ):
                return memo[current_index][current_sum + self.total_sum]

            # Calculate ways by adding the current number
            add = self.calculate_ways(
                nums,
                current_index + 1,
                current_sum + nums[current_index],
                target,
                memo,
            )

            # Calculate ways by subtracting the current number
            subtract = self.calculate_ways(
                nums,
                current_index + 1,
                current_sum - nums[current_index],
                target,
                memo,
            )

            # Store the result in memoization table
            memo[current_index][current_sum + self.total_sum] = add + subtract

            return memo[current_index][current_sum + self.total_sum]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0494_TargetSum_Approach3.py`](./Solution0494_TargetSum_Approach3.py)

```python
class Solution0494_TargetSum_Approach3:
    def findTargetSumWays(self, nums: List[int], target: int) -> int:
        total_sum = sum(nums)
        dp = [[0] * (2 * total_sum + 1) for _ in range(len(nums))]

        # Initialize the first row of the DP table
        dp[0][nums[0] + total_sum] = 1
        dp[0][-nums[0] + total_sum] += 1

        # Fill the DP table
        for index in range(1, len(nums)):
            for sum_val in range(-total_sum, total_sum + 1):
                if dp[index - 1][sum_val + total_sum] > 0:
                    dp[index][sum_val + nums[index] + total_sum] += dp[
                        index - 1
                    ][sum_val + total_sum]
                    dp[index][sum_val - nums[index] + total_sum] += dp[
                        index - 1
                    ][sum_val + total_sum]

        # Return the result if the target is within the valid range
        return (
            0
            if abs(target) > total_sum
            else dp[len(nums) - 1][target + total_sum]
        )
```

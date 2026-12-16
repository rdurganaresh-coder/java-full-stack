[← Back to Dynamic Programming](../../README.md)

# 🧩 #689 — Maximum Sum of 3 Non-Overlapping Subarrays (Python)

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, find three non-overlapping subarrays of length `k` with maximum sum and return them.

Return the result as a list of indices representing the starting position of each interval (**0-indexed**). If there are multiple answers, return the lexicographically smallest one.

**Example 1:**
    
    
    **Input:** nums = [1,2,1,2,6,7,5,1], k = 2
    **Output:** [0,3,5]
    **Explanation:** Subarrays [1, 2], [2, 6], [7, 5] correspond to the starting indices [0, 3, 5].
    We could have also taken [2, 1], but an answer of [1, 3, 5] would be lexicographically larger.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,1,2,1,2,1,2,1], k = 2
    **Output:** [0,2,4]
    

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `1 <= nums[i] < 2^16`
  * `1 <= k <= floor(nums.length / 3)`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1_test.py`](../../../../../../test/python/dp/lc_0689_maximum_sum_of_3_non_overlapping_subarrays/Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1_test.py) · [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach2_test.py`](../../../../../../test/python/dp/lc_0689_maximum_sum_of_3_non_overlapping_subarrays/Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach2_test.py) · [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3_test.py`](../../../../../../test/python/dp/lc_0689_maximum_sum_of_3_non_overlapping_subarrays/Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1.py`](./Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1.py)

```python
class Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1:
    def maxSumOfThreeSubarrays(self, nums: List[int], k: int) -> List[int]:
        # Number of possible subarray starting positions
        n = len(nums) - k + 1

        # Calculate sum of all possible k-length subarrays
        sums = [sum(nums[:k])]
        for i in range(k, len(nums)):
            sums.append(sums[-1] - nums[i - k] + nums[i])

        # memo[i][j]: max sum possible starting from index i with j subarrays remaining
        memo = [[-1] * 4 for _ in range(n)]
        indices = []

        # First find optimal sum using DP
        self._dp(sums, k, 0, 3, memo)

        # Then reconstruct the path to find indices
        self._dfs(sums, k, 0, 3, memo, indices)

        return indices

    def _dp(self, sums, k, idx, rem, memo):
        if rem == 0:
            return 0
        if idx >= len(sums):
            return float("-inf") if rem > 0 else 0

        if memo[idx][rem] != -1:
            return memo[idx][rem]

        # Try taking current subarray vs skipping it
        with_current = sums[idx] + self._dp(sums, k, idx + k, rem - 1, memo)
        skip_current = self._dp(sums, k, idx + 1, rem, memo)

        memo[idx][rem] = max(with_current, skip_current)
        return memo[idx][rem]

    def _dfs(self, sums, k, idx, rem, memo, indices):
        if rem == 0 or idx >= len(sums):
            return

        with_current = sums[idx] + self._dp(sums, k, idx + k, rem - 1, memo)
        skip_current = self._dp(sums, k, idx + 1, rem, memo)

        # Choose path that gave optimal result in DP
        if with_current >= skip_current:  # Take current subarray
            indices.append(idx)
            self._dfs(sums, k, idx + k, rem - 1, memo, indices)
        else:  # Skip current subarray
            self._dfs(sums, k, idx + 1, rem, memo, indices)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach2.py`](./Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach2.py)

```python
class Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach2:

    def maxSumOfThreeSubarrays(self, nums: List[int], k: int) -> List[int]:
        n = len(nums)

        # Prefix sum array to calculate sum of any subarray in O(1) time
        prefix_sum = [0] * (n + 1)
        for i in range(1, n + 1):
            prefix_sum[i] = prefix_sum[i - 1] + nums[i - 1]

        # Arrays to store the best sum and starting indices for up to 3 subarrays
        best_sum = [[0] * (n + 1) for _ in range(4)]
        best_index = [[0] * (n + 1) for _ in range(4)]

        # Compute the best sum and indices for 1, 2, and 3 subarrays
        for t in range(1, 4):
            for i in range(k * t, n + 1):
                current_sum = (
                    prefix_sum[i] - prefix_sum[i - k] + best_sum[t - 1][i - k]
                )

                # Check if the current configuration gives a better sum
                if current_sum > best_sum[t][i - 1]:
                    best_sum[t][i] = current_sum
                    best_index[t][i] = i - k
                else:
                    best_sum[t][i] = best_sum[t][i - 1]
                    best_index[t][i] = best_index[t][i - 1]

        # Trace back the indices of the three subarrays
        result = [0] * 3
        end = n
        for t in range(3, 0, -1):
            result[t - 1] = best_index[t][end]
            end = result[t - 1]

        return result
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3.py`](./Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3.py)

```python
class Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3:
    def maxSumOfThreeSubarrays(self, nums: List[int], k: int) -> List[int]:
        n = len(nums)
        max_sum = 0

        # Create prefix sum array using accumulate
        prefix_sum = [0] + list(accumulate(nums))

        # Initialize arrays for best indices
        left_max_idx = [0] * n
        right_max_idx = [0] * n
        result = [0] * 3

        # Calculate best left subarray positions
        curr_max_sum = prefix_sum[k] - prefix_sum[0]
        for i in range(k, n):
            curr_sum = prefix_sum[i + 1] - prefix_sum[i + 1 - k]
            if curr_sum > curr_max_sum:
                left_max_idx[i] = i + 1 - k
                curr_max_sum = curr_sum
            else:
                left_max_idx[i] = left_max_idx[i - 1]

        # Calculate best right subarray positions
        right_max_idx[n - k] = n - k
        curr_max_sum = prefix_sum[n] - prefix_sum[n - k]
        for i in range(n - k - 1, -1, -1):
            curr_sum = prefix_sum[i + k] - prefix_sum[i]
            if curr_sum >= curr_max_sum:
                right_max_idx[i] = i
                curr_max_sum = curr_sum
            else:
                right_max_idx[i] = right_max_idx[i + 1]

        # Find optimal middle position
        for i in range(k, n - 2 * k + 1):
            left_idx = left_max_idx[i - 1]
            right_idx = right_max_idx[i + k]
            total_sum = (
                prefix_sum[i + k]
                - prefix_sum[i]
                + prefix_sum[left_idx + k]
                - prefix_sum[left_idx]
                + prefix_sum[right_idx + k]
                - prefix_sum[right_idx]
            )

            if total_sum > max_sum:
                max_sum = total_sum
                result = [left_idx, i, right_idx]

        return result
```

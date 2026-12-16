[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1438 — Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit (Python)

## 📖 Problem Statement

You are given an array of integers `nums` and an integer `limit`.

Return the size of the **longest non-empty subarray** such that the **absolute** difference between **every pair of elements** in this **subarray** is **less than or equal** to `limit` _._

**Example 1:**

**Input:** nums = [8,2,4,7], limit = 4

**Output:** 2

**Explanation:**

Checking every subarray, where the absolute difference is taken over all pairs of its elements:  
`[8]` with maximum absolute diff `|8-8| = 0 <= 4`.  
`[8,2]` with maximum absolute diff `|8-2| = 6 > 4`.  
`[8,2,4]` with maximum absolute diff `|8-2| = 6 > 4`.  
`[8,2,4,7]` with maximum absolute diff `|8-2| = 6 > 4`.  
`[2]` with maximum absolute diff `|2-2| = 0 <= 4`.  
`[2,4]` with maximum absolute diff `|4-2| = 2 <= 4`.  
`[2,4,7]` with maximum absolute diff `|7-2| = 5 > 4`. Note that the pair `(2, 7)` is not adjacent, but it is still compared.  
`[4]` with maximum absolute diff `|4-4| = 0 <= 4`.  
`[4,7]` with maximum absolute diff `|7-4| = 3 <= 4`.  
`[7]` with maximum absolute diff `|7-7| = 0 <= 4`.  
Therefore, the size of the longest subarray is 2.

**Example 2:**

**Input:** nums = [10,1,2,4,7,2], limit = 5

**Output:** 4

**Explanation:**

The subarray `[2,4,7,2]` is valid because every pair of its elements differs by at most `5`, the largest being `|7-2| = 5`.

It cannot be extended to the left, since `[1,2,4,7,2]` contains the pair `(1, 7)` with `|7-1| = 6 > 5`. Therefore, the size of the longest subarray is 4.

**Example 3:**

**Input:** nums = [4,2,2,2,4,4,2,2], limit = 0

**Output:** 3

**Explanation:**

Since `limit = 0`, every pair of elements in the subarray must be equal, so only runs of identical values qualify.

The longest such run is `[2,2,2]`, of size 3.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `0 <= limit <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1_test.py`](../../../../../../test/python/heaps/lc_1438_longest_continuous_subarray_with_absolute_diff_less_than_or_eq/Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1_test.py) · [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2_test.py`](../../../../../../test/python/heaps/lc_1438_longest_continuous_subarray_with_absolute_diff_less_than_or_eq/Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2_test.py) · [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach3_test.py`](../../../../../../test/python/heaps/lc_1438_longest_continuous_subarray_with_absolute_diff_less_than_or_eq/Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1.py`](./Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1.py)

```python
class Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1:
    def longestSubarray(self, nums, limit):
        max_heap = []
        min_heap = []

        left = 0
        max_length = 0

        for right in range(len(nums)):
            heapq.heappush(max_heap, (-nums[right], right))
            heapq.heappush(min_heap, (nums[right], right))

            # Check if the absolute difference between the maximum and minimum values in the current window exceeds the limit
            while -max_heap[0][0] - min_heap[0][0] > limit:
                # Move the left pointer to the right until the condition is satisfied.
                # This ensures we remove the element causing the violation
                left = min(max_heap[0][1], min_heap[0][1]) + 1

                # Remove elements from the heaps that are outside the current window
                while max_heap[0][1] < left:
                    heapq.heappop(max_heap)
                while min_heap[0][1] < left:
                    heapq.heappop(min_heap)

            # Update max_length with the length of the current valid window
            max_length = max(max_length, right - left + 1)

        return max_length
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2.py`](./Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2.py)

```python
from sortedcontainers import SortedDict


class Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2:
    def longestSubarray(self, nums: List[int], limit: int) -> int:
        # SortedDict to maintain the elements within the current window
        window = SortedDict()
        left = 0
        max_length = 0

        for right in range(len(nums)):
            if nums[right] in window:
                window[nums[right]] += 1
            else:
                window[nums[right]] = 1

            # Check if the absolute difference between the maximum and minimum values in the current window exceed the limit
            while window.peekitem(-1)[0] - window.peekitem(0)[0] > limit:
                # Remove the element at the left pointer from the SortedDict
                window[nums[left]] -= 1
                if window[nums[left]] == 0:
                    window.pop(nums[left])
                # Move the left pointer to the right to exclude the element causing the violation
                left += 1

            # Update maxLength with the length of the current valid window
            max_length = max(max_length, right - left + 1)

        return max_length
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach3.py`](./Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach3.py)

```python
class Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach3:
    def longestSubarray(self, nums: List[int], limit: int) -> int:
        max_deque = deque()
        min_deque = deque()
        left = 0
        max_length = 0

        for right in range(len(nums)):
            # Maintain the max_deque in decreasing order
            while max_deque and max_deque[-1] < nums[right]:
                max_deque.pop()
            max_deque.append(nums[right])

            # Maintain the min_deque in increasing order
            while min_deque and min_deque[-1] > nums[right]:
                min_deque.pop()
            min_deque.append(nums[right])

            # Check if the current window exceeds the limit
            while max_deque[0] - min_deque[0] > limit:
                # Remove the elements that are out of the current window
                if max_deque[0] == nums[left]:
                    max_deque.popleft()
                if min_deque[0] == nums[left]:
                    min_deque.popleft()
                left += 1

            max_length = max(max_length, right - left + 1)

        return max_length
```

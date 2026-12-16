[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2762 — Continuous Subarrays (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. A subarray of `nums` is called **continuous** if:

  * Let `i`, `i + 1`, ..., `j`_ be the indices in the subarray. Then, for each pair of indices `i <= i_1, i_2 <= j`, `0 <= |nums[i_1] - nums[i_2]| <= 2`.



Return _the total number of**continuous** subarrays._

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [5,4,2,4]
    **Output:** 8
    **Explanation:** 
    Continuous subarray of size 1: [5], [4], [2], [4].
    Continuous subarray of size 2: [5,4], [4,2], [2,4].
    Continuous subarray of size 3: [4,2,4].
    There are no subarrys of size 4.
    Total continuous subarrays = 4 + 3 + 1 = 8.
    It can be shown that there are no more continuous subarrays.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 6
    **Explanation:** 
    Continuous subarray of size 1: [1], [2], [3].
    Continuous subarray of size 2: [1,2], [2,3].
    Continuous subarray of size 3: [1,2,3].
    Total continuous subarrays = 3 + 2 + 1 = 6.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2762_ContinuousSubarrays_Approach1_test.py`](../../../../../../test/python/heaps/lc_2762_continuous_subarrays/Solution2762_ContinuousSubarrays_Approach1_test.py) · [`Solution2762_ContinuousSubarrays_Approach2_test.py`](../../../../../../test/python/heaps/lc_2762_continuous_subarrays/Solution2762_ContinuousSubarrays_Approach2_test.py) · [`Solution2762_ContinuousSubarrays_Approach3_test.py`](../../../../../../test/python/heaps/lc_2762_continuous_subarrays/Solution2762_ContinuousSubarrays_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2762_ContinuousSubarrays_Approach1.py`](./Solution2762_ContinuousSubarrays_Approach1.py)

```python
class Solution2762_ContinuousSubarrays_Approach1:
    def continuousSubarrays(self, nums: List[int]) -> int:
        # Map to maintain sorted frequency map of current window
        freq = {}
        left = right = 0
        count = 0  # Total count of valid subarrays

        while right < len(nums):
            # Add current element to frequency map
            freq[nums[right]] = freq.get(nums[right], 0) + 1

            # While window violates the condition |nums[i] - nums[j]| ≤ 2
            # Shrink window from left
            while max(freq) - min(freq) > 2:
                # Remove leftmost element from frequency map
                freq[nums[left]] -= 1
                if freq[nums[left]] == 0:
                    del freq[nums[left]]
                left += 1

            # Add count of all valid subarrays ending at right
            count += right - left + 1
            right += 1

        return count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2762_ContinuousSubarrays_Approach2.py`](./Solution2762_ContinuousSubarrays_Approach2.py)

```python
class Solution2762_ContinuousSubarrays_Approach2:
    def continuousSubarrays(self, nums: List[int]) -> int:
        # Two heaps to track min/max indices, sorted by nums[index]
        min_heap = []  # (nums[i], i) tuples for min tracking
        max_heap = []  # (-nums[i], i) tuples for max tracking
        left = right = 0
        count = 0

        while right < len(nums):
            # Add current index to both heaps
            # For max heap, negate value to convert min heap to max heap
            heapq.heappush(min_heap, (nums[right], right))
            heapq.heappush(max_heap, (-nums[right], right))

            # While window violates |nums[i] - nums[j]| ≤ 2
            # Shrink window from left and remove outdated indices
            while left < right and -max_heap[0][0] - min_heap[0][0] > 2:
                left += 1

                # Remove indices outside window from both heaps
                while min_heap and min_heap[0][1] < left:
                    heapq.heappop(min_heap)
                while max_heap and max_heap[0][1] < left:
                    heapq.heappop(max_heap)

            count += right - left + 1
            right += 1

        return count
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2762_ContinuousSubarrays_Approach3.py`](./Solution2762_ContinuousSubarrays_Approach3.py)

```python
class Solution2762_ContinuousSubarrays_Approach3:
    def continuousSubarrays(self, nums: List[int]) -> int:
        # Monotonic deque to track maximum and minimum elements
        max_q = deque()
        min_q = deque()
        left = 0
        count = 0

        for right, num in enumerate(nums):
            # Maintain decreasing monotonic deque for maximum values
            while max_q and nums[max_q[-1]] < num:
                max_q.pop()
            max_q.append(right)

            # Maintain increasing monotonic deque for minimum values
            while min_q and nums[min_q[-1]] > num:
                min_q.pop()
            min_q.append(right)

            # Shrink window if max-min difference exceeds 2
            while max_q and min_q and nums[max_q[0]] - nums[min_q[0]] > 2:
                # Move left pointer past the element that breaks the condition
                if max_q[0] < min_q[0]:
                    left = max_q[0] + 1
                    max_q.popleft()
                else:
                    left = min_q[0] + 1
                    min_q.popleft()

            # Add count of all valid subarrays ending at current right pointer
            count += right - left + 1

        return count
```

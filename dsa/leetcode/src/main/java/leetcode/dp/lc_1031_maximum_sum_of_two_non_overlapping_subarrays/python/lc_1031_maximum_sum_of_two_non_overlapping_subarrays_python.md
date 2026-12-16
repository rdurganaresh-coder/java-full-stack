[← Back to Dynamic Programming](../../README.md)

# 🧩 #1031 — Maximum Sum of Two Non-Overlapping Subarrays (Python)

## 📖 Problem Statement

Given an integer array `nums` and two integers `firstLen` and `secondLen`, return _the maximum sum of elements in two non-overlapping**subarrays** with lengths _`firstLen` _and_`secondLen`.

The array with length `firstLen` could occur before or after the array with length `secondLen`, but they have to be non-overlapping.

A **subarray** is a **contiguous** part of an array.

**Example 1:**
    
    
    **Input:** nums = [0,6,5,2,2,5,1,9,4], firstLen = 1, secondLen = 2
    **Output:** 20
    **Explanation:** One choice of subarrays is [9] with length 1, and [6,5] with length 2.
    

**Example 2:**
    
    
    **Input:** nums = [3,8,1,3,2,1,8,9,0], firstLen = 3, secondLen = 2
    **Output:** 29
    **Explanation:** One choice of subarrays is [3,8,1] with length 3, and [8,9] with length 2.
    

**Example 3:**
    
    
    **Input:** nums = [2,1,5,6,0,9,5,0,3,8], firstLen = 4, secondLen = 3
    **Output:** 31
    **Explanation:** One choice of subarrays is [5,6,0,9] with length 4, and [0,3,8] with length 3.
    

**Constraints:**

  * `1 <= firstLen, secondLen <= 1000`
  * `2 <= firstLen + secondLen <= 1000`
  * `firstLen + secondLen <= nums.length <= 1000`
  * `0 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1031_MaximumSumOfTwoNonOverlappingSubarrays_test.py`](../../../../../../test/python/dp/lc_1031_maximum_sum_of_two_non_overlapping_subarrays/Solution1031_MaximumSumOfTwoNonOverlappingSubarrays_test.py)

### 🐍 Python 1: Two Windows, One Pass — O(N) Sliding Window Explained || Python3 || Beats 100 %  — [`Solution1031_MaximumSumOfTwoNonOverlappingSubarrays.py`](./Solution1031_MaximumSumOfTwoNonOverlappingSubarrays.py)

#### 📝 Explanation

**Maximum Sum of Two Non-Overlapping Subarrays (LeetCode 1031)**

**Intuition**

We need to find two non-overlapping subarrays that maximize the total sum. The key insight is that for any valid pair, one subarray must come **before** the other. So we can:

1. Fix the position of the **right** window
2. Track the **best left window** that ends before the right window starts
3. Combine them for the maximum sum

Since either window length could come first, we run this process twice (swapping the roles) and take the maximum.

---

**Approach**

**Why Sliding Window Works**

At each step, we maintain:

- `max_left`: The maximum sum of **any** left window of size `l1` that ends **at or before** the current boundary
- `curr_right`: The current right window of size `l2` starting **immediately after** that boundary

This guarantees non-overlapping windows because:

- `max_left` only considers windows ending at position `i` or earlier
- `curr_right` starts at position `i + 1`

**Algorithm**

1. Initialize the first valid pair: left window `[0, l1-1]` and right window `[l1, l1+l2-1]`
2. Slide both windows forward:
   - Update `curr_left` (window ending at `i`) and track `max_left`
   - Update `curr_right` (window starting at `i + 1`)
   - Record `max_left + curr_right` as a candidate answer
3. Run the same logic with swapped window lengths (to cover cases where the longer window comes second)

**Visual Example**

---

**Complexity**

- **Time complexity:** O(N)
  Single pass through the array for each configuration, and we only run two configurations.

- **Space complexity:** O(1)
  Only tracking a few variables (no prefix array needed for this approach).

---

**Key Insight**

The critical detail is using `max_left + curr_right` (not `max_left + max_right`).

Using `max_right` would be incorrect because it tracks the best right window across **all** iterations—which could overlap with the best left window. By using `curr_right` (the current right window position), we guarantee non-overlapping since `max_left` only includes windows ending **before** `curr_right` starts.

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-two-non-overlapping-subarrays/solutions/7396573/)_

```python
class Solution1031_MaximumSumOfTwoNonOverlappingSubarrays:
    def maxSumTwoNoOverlap(self, nums: List[int], firstLen: int, secondLen: int) -> int:

        def sliding_window_solution(l1: int, l2: int) -> int:
            """
            Find max sum where left window (size l1) comes before right window (size l2).
            """
            # Initialize first valid non-overlapping pair
            max_left = curr_left = sum(nums[:l1])      # left window: [0, l1-1]
            curr_right = sum(nums[l1:l1 + l2])         # right window: [l1, l1+l2-1]
            ans = max_left + curr_right

            # Slide windows: left ends at i, right starts at i+1
            for i in range(l1, len(nums) - l2):
                # Slide left window to end at i
                curr_left += nums[i] - nums[i - l1]
                max_left = max(max_left, curr_left)

                # Slide right window to start at i+1
                curr_right += nums[i + l2] - nums[i]

                # Combine best left (ending ≤ i) with current right (starting at i+1)
                ans = max(ans, max_left + curr_right)

            return ans

        # Try both orderings: (firstLen first) and (secondLen first)
        return max(
            sliding_window_solution(firstLen, secondLen),
            sliding_window_solution(secondLen, firstLen)
        )
```

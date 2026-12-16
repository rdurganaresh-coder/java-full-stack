[← Back to Stacks & Queues](../../README.md)

# 🧩 #581 — Shortest Unsorted Continuous Subarray (Python)

## 📖 Problem Statement

Given an integer array `nums`, you need to find one **continuous subarray** such that if you only sort this subarray in non-decreasing order, then the whole array will be sorted in non-decreasing order.

Return _the shortest such subarray and output its length_.

**Example 1:**
    
    
    **Input:** nums = [2,6,4,8,10,9,15]
    **Output:** 5
    **Explanation:** You need to sort [6, 4, 8, 10, 9] in ascending order to make the whole array sorted in ascending order.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** nums = [1]
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^5 <= nums[i] <= 10^5`



**Follow up:** Can you solve it in `O(n)` time complexity?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0581_ShortestUnsortedContinuousSubarray_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0581_shortest_unsorted_continuous_subarray/Solution0581_ShortestUnsortedContinuousSubarray_Approach1_test.py) · [`Solution0581_ShortestUnsortedContinuousSubarray_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0581_shortest_unsorted_continuous_subarray/Solution0581_ShortestUnsortedContinuousSubarray_Approach2_test.py)

### 🐍 Python 1: Python3 | Forget about Sorting -> Optimal Greedy Approach 🔥🔥 — [`Solution0581_ShortestUnsortedContinuousSubarray_Approach1.py`](./Solution0581_ShortestUnsortedContinuousSubarray_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this question with a greedy approach.

The optimal greedy approach I used here do not require sorting. The idea here sounds very much like a two pointer approach, but we do two sweeps of the array. First time from left to right, and second time from right to left. For each of the sweeps, all we need to figure out the furthest index from the starting index that is not in a sorted order. We take the two indices, and apply the formula for caculating how many elements in between to figure out the answer.

- `greatest` is to help keep track the correct proceeding value in a sorted manner in the left-to-right sweep.
- `smallest` is to help keep track the correct proceeding value in a sorted manner in the right-to-left sweep.
- `left` is the resulting index of the second sweep.
- `right` is the resulting index of the first sweep.
- The formula is $$i_2 - i_1 + 1$$. $$i$$ is for index

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/shortest-unsorted-continuous-subarray/solutions/7493076/)_

```python
class Solution0581_ShortestUnsortedContinuousSubarray_Approach1:
    def findUnsortedSubarray(self, nums: List[int]) -> int:
        n = len(nums)
        greatest = float('-inf')
        smallest = float('inf')
        left = right = 0
        for i in range(n):
            if nums[i] >= greatest:
                greatest = nums[i]
            else:
                right = i

        for i in range(n - 1, -1, -1):
            if nums[i] <= smallest:
                smallest = nums[i]
            else:
                left = i

        return right - left + 1 if right != 0 or left != 0 else 0
```

### 🐍 Python 2: Find Disorder + Expand Boundaries  O(N) — [`Solution0581_ShortestUnsortedContinuousSubarray_Approach2.py`](./Solution0581_ShortestUnsortedContinuousSubarray_Approach2.py)

#### 📝 Explanation

**Intuition**

The key insight is that if we need to sort a subarray to make the entire array sorted, then:
1. There must be elements that are "out of place" - smaller elements appearing after larger ones
2. The boundaries of our subarray must extend to include all elements that would end up in different positions after sorting

My first thought was to find where the array starts becoming unsorted and where it stops being unsorted, but that's not enough. We also need to consider that elements outside our initial boundaries might need to be included if they're larger/smaller than elements in our unsorted region.

**Approach**

The solution uses a two-phase approach:

**Phase 1: Find Initial Boundaries**
- Scan left to right to find the first position where `nums[i] < nums[i-1]` (leftmost disorder)
- Scan right to left to find the first position where `nums[i] > nums[i+1]` (rightmost disorder)
- If no disorder is found, the array is already sorted

**Phase 2: Expand Boundaries (Critical Step)**
- Find the minimum and maximum values in the initially identified unsorted region
- Expand the left boundary: move left while elements are greater than the minimum of unsorted region
- Expand the right boundary: move right while elements are smaller than the maximum of unsorted region

**Why do we need to expand boundaries?**
Consider the array `[1, 3, 2, 4, 5]`:
- Initial scan finds disorder at indices 1-2 (elements 3,2)
- But after sorting this region to get `[1, 2, 3, 4, 5]`, element 3 moves to index 2
- So we actually need to include index 2 in our subarray to sort
- The minimum in region [3,2] is 2, and nums[0]=1 is not > 2, so left boundary stays at 1
- The maximum in region [3,2] is 3, and nums[3]=4 is not < 3, so right boundary stays at 2
- Final subarray length: 2-1+1 = 2

A more complex example `[1, 3, 2, 0, 4, 5]`:
- Initial disorder: indices 1-3 (elements 3,2,0)
- Min=0, Max=3 in this region
- Expand left: nums[0]=1 > 0 (min), so include index 0
- Expand right: nums[4]=4 not < 3 (max), so boundary stays at 3
- Final subarray: indices 0-3, length = 4

**Complexity**

- Time complexity: $$O(n)$$
  - We scan the array at most 4 times: initial left scan, initial right scan, finding min/max, and boundary expansion

- Space complexity: $$O(1)$$
  - Only using a constant amount of extra variables

**Key Insights**

1. **Two-phase approach**: First find obvious disorder, then expand based on actual values that need repositioning
2. **Boundary expansion is crucial**: Elements outside the initial disordered region might still need to move to accommodate the sorted order
3. **The algorithm handles edge cases**: Already sorted arrays return 0, single-element arrays work correctly
4. **Linear time complexity**: Each phase scans the array at most once

_Explanation source: [original post](https://leetcode.com/problems/shortest-unsorted-continuous-subarray/solutions/6775299/)_

```python
class Solution0581_ShortestUnsortedContinuousSubarray_Approach2:
    def findUnsortedSubarray(self, nums: List[int]) -> int:
        n = len(nums)
        left_boundary, right_boundary = -1, -1

        # Phase 1: Find initial boundaries of disorder
        # Scan left to right to find leftmost out-of-place element
        for i in range(1, n):
            if nums[i] < nums[i-1]:
                left_boundary = i - 1
                break

        # If no disorder found, array is already sorted
        if left_boundary == -1:
            return 0

        # Scan right to left to find rightmost out-of-place element  
        for i in range(n-2, -1, -1):
            if nums[i] > nums[i+1]:
                right_boundary = i + 1
                break

        # Phase 2: Expand boundaries based on min/max of unsorted region
        # Find min and max values in the initially identified unsorted portion
        unsorted_min = min(nums[left_boundary:right_boundary+1])
        unsorted_max = max(nums[left_boundary:right_boundary+1])

        # Expand left boundary: include elements greater than minimum
        while left_boundary > 0 and nums[left_boundary-1] > unsorted_min:
            left_boundary -= 1

        # Expand right boundary: include elements smaller than maximum  
        while right_boundary < n-1 and nums[right_boundary+1] < unsorted_max:
            right_boundary += 1

        return right_boundary - left_boundary + 1
```

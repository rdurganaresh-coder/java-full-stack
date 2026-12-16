[← Back to Binary Search](../../README.md)

# 🧩 #3134 — Find the Median of the Uniqueness Array (Python)

## 📖 Problem Statement

You are given an integer array `nums`. The **uniqueness array** of `nums` is the sorted array that contains the number of distinct elements of all the subarrays of `nums`. In other words, it is a sorted array consisting of `distinct(nums[i..j])`, for all `0 <= i <= j < nums.length`.

Here, `distinct(nums[i..j])` denotes the number of distinct elements in the subarray that starts at index `i` and ends at index `j`.

Return the **median** of the **uniqueness array** of `nums`.

**Note** that the **median** of an array is defined as the middle element of the array when it is sorted in non-decreasing order. If there are two choices for a median, the **smaller** of the two values is taken.

**Example 1:**

**Input:** nums = [1,2,3]

**Output:** 1

**Explanation:**

The uniqueness array of `nums` is `[distinct(nums[0..0]), distinct(nums[1..1]), distinct(nums[2..2]), distinct(nums[0..1]), distinct(nums[1..2]), distinct(nums[0..2])]` which is equal to `[1, 1, 1, 2, 2, 3]`. The uniqueness array has a median of 1. Therefore, the answer is 1.

**Example 2:**

**Input:** nums = [3,4,3,4,5]

**Output:** 2

**Explanation:**

The uniqueness array of `nums` is `[1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3]`. The uniqueness array has a median of 2. Therefore, the answer is 2.

**Example 3:**

**Input:** nums = [4,3,5,4]

**Output:** 2

**Explanation:**

The uniqueness array of `nums` is `[1, 1, 1, 1, 2, 2, 2, 3, 3, 3]`. The uniqueness array has a median of 2. Therefore, the answer is 2.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3134_FindTheMedianOfTheUniquenessArray_test.py`](../../../../../../test/python/binary_search/lc_3134_find_the_median_of_the_uniqueness_array/Solution3134_FindTheMedianOfTheUniquenessArray_test.py)

### 🐍 Python 1: Binary Search in Non-Sorted Scenarios: A Unique Approach — [`Solution3134_FindTheMedianOfTheUniquenessArray.py`](./Solution3134_FindTheMedianOfTheUniquenessArray.py)

#### 📝 Explanation

**Intuition**

The problem involves finding the smallest number of unique elements in subarrays such that the median count of subarrays is achieved. The intuition comes from realizing that subarray uniqueness can be managed using a sliding window approach combined with binary search. By systematically narrowing down the range of possible unique counts, we can efficiently find the result.

---

**Approach**

The solution is divided into three key parts:

1. **Sliding Window (Two-Pointer Technique)**:
   - Use a sliding window to calculate the number of subarrays with at most `max_unique` distinct elements. This ensures that subarrays are counted efficiently.
   - Maintain a frequency tracker (`defaultdict`) to keep track of unique elements within the current window.

2. **Binary Search**:
   - Use binary search on the possible range of unique element counts (from 1 to the number of distinct elements in the input array).
   - For each midpoint in the binary search, use the sliding window function to check if the count of subarrays with that maximum uniqueness is greater or less than the desired median subarray count.

3. **Median Calculation**:
   - Compute the total number of subarrays using the formula $$\text{total\_subarrays} = n \cdot (n+1) / 2$$, where `n` is the length of the array.
   - The median index is calculated as $$\text{target\_median} = (\text{total\_subarrays} + 1) / 2$$.

---

**Complexity**

- **Time Complexity**:
   - Sliding window computation for each element takes $$O(n)$$.
   - Binary search is performed over a range of size $$O(\log(k))$$, where `k` is the number of distinct elements.
   - Overall complexity: $$O(n \cdot \log(k))$$.

- **Space Complexity**:
   - The sliding window uses a `defaultdict` to store frequencies, which at most takes $$O(k)$$ space, where `k` is the number of distinct elements.
   - Overall complexity: $$O(k)$$.

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-median-of-the-uniqueness-array/solutions/6601468/)_

```python
from typing import List
from collections import defaultdict

class Solution3134_FindTheMedianOfTheUniquenessArray:
    def medianOfUniquenessArray(self, nums: List[int]) -> int:
        def count_subarrays(max_unique: int) -> int:
            # Counts the number of subarrays with at most `max_unique` unique elements
            tracker = defaultdict(int)
            left = 0
            count = 0

            for right in range(len(nums)):
                tracker[nums[right]] += 1

                # Shrink the window until unique elements are within the limit
                while len(tracker) > max_unique:
                    tracker[nums[left]] -= 1
                    if tracker[nums[left]] == 0:
                        del tracker[nums[left]]
                    left += 1

                count += right - left + 1  # Total subarrays ending at `right`

            return count

        # Initialization of binary search bounds
        left, right = 1, len(set(nums))  # Min and max possible unique elements
        total_subarrays = (len(nums) * (len(nums) + 1)) // 2
        target_median = (total_subarrays + 1) // 2

        # Perform binary search
        while left <= right:
            mid = (left + right) // 2

            if count_subarrays(mid) < target_median:
                left = mid + 1
            else:
                right = mid - 1

        return left
```

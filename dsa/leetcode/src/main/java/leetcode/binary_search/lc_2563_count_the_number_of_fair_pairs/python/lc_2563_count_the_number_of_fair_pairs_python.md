[← Back to Binary Search](../../README.md)

# 🧩 #2563 — Count the Number of Fair Pairs (Python)

## 📖 Problem Statement

Given a **0-indexed** integer array `nums` of size `n` and two integers `lower` and `upper`, return _the number of fair pairs_.

A pair `(i, j)` is **fair** if:

  * `0 <= i < j < n`, and
  * `lower <= nums[i] + nums[j] <= upper`



**Example 1:**
    
    
    **Input:** nums = [0,1,7,4,4,5], lower = 3, upper = 6
    **Output:** 6
    **Explanation:** There are 6 fair pairs: (0,3), (0,4), (0,5), (1,3), (1,4), and (1,5).
    

**Example 2:**
    
    
    **Input:** nums = [1,7,9,2,5], lower = 11, upper = 11
    **Output:** 1
    **Explanation:** There is a single fair pair: (2,3).
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums.length == n`
  * `-10^9 <= nums[i] <= 10^9`
  * `-10^9 <= lower <= upper <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2563_CountTheNumberOfFairPairs_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2563_count_the_number_of_fair_pairs/Solution2563_CountTheNumberOfFairPairs_Approach1_test.py) · [`Solution2563_CountTheNumberOfFairPairs_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2563_count_the_number_of_fair_pairs/Solution2563_CountTheNumberOfFairPairs_Approach2_test.py) · [`Solution2563_CountTheNumberOfFairPairs_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2563_count_the_number_of_fair_pairs/Solution2563_CountTheNumberOfFairPairs_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2563_CountTheNumberOfFairPairs_Approach1.py`](./Solution2563_CountTheNumberOfFairPairs_Approach1.py)

```python
class Solution2563_CountTheNumberOfFairPairs_Approach1:
    def lower_bound(self, nums, low, high, element):
        while low <= high:
            mid = low + ((high - low) // 2)
            if nums[mid] >= element:
                high = mid - 1
            else:
                low = mid + 1
        return low

    def countFairPairs(self, nums, lower, upper):
        nums.sort()
        ans = 0
        for i in range(len(nums)):
            # Assume we have picked nums[i] as the first pair element.

            # `low` indicates the number of possible pairs with sum < lower.
            low = self.lower_bound(nums, i + 1, len(nums) - 1, lower - nums[i])

            # `high` indicates the number of possible pairs with sum <= upper.
            high = self.lower_bound(
                nums, i + 1, len(nums) - 1, upper - nums[i] + 1
            )

            # Their difference gives the number of elements with sum in the
            # given range.
            ans += high - low

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2563_CountTheNumberOfFairPairs_Approach2.py`](./Solution2563_CountTheNumberOfFairPairs_Approach2.py)

```python
class Solution2563_CountTheNumberOfFairPairs_Approach2:
    def countFairPairs(self, nums: List[int], lower: int, upper: int) -> int:
        nums.sort()
        return self.lower_bound(nums, upper + 1) - self.lower_bound(nums, lower)

    # Calculate the number of pairs with sum less than `value`.
    def lower_bound(self, nums: List[int], value: int) -> int:
        left = 0
        right = len(nums) - 1
        result = 0
        while left < right:
            sum = nums[left] + nums[right]
            # If sum is less than value, add the size of window to result and move to the
            # next index.
            if sum < value:
                result += right - left
                left += 1
            else:
                # Otherwise, shift the right pointer backwards, until we get a valid window.
                right -= 1
        return result
```

### 🐍 Python 3: Efficient Pair Count Using Two-Pointer Technique on Sorted Array for Range Sum Constraints — [`Solution2563_CountTheNumberOfFairPairs_Approach3.py`](./Solution2563_CountTheNumberOfFairPairs_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The problem asks to count how many pairs (i, j) from the sorted list `nums` have their sum between the `lower` and `upper` bounds.
- Sorting the array helps to apply the two-pointer technique efficiently.
With two pointers, we can avoid checking every possible pair, which would be inefficient in larger datasets.
- The two-pointer method allows us to traverse the list in linear time after sorting, ensuring the solution is efficient.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Sort the array. Sorting the array is key to making the two-pointer approach work.
2. Count pairs where the sum is less than or equal to `upper`.
- For each pair, if the sum of `nums[left] + nums[right]` is less than or equal  to `upper`, we count how many valid pairs exist between `left` and `right`.
 - The idea is to count all possible pairs (nums[left], nums[i]) where `left < i < right`  by incrementing `count_within_upper` by `(right - left)`.
 3. Count pairs where the sum is strictly less than `lower`.
  - Similarly, we count pairs where the sum is strictly less than the `lower` value.
4. The final result is the difference between the counts obtained in steps 2 and 3.
**Complexity**

 - Time Complexity: O(n log n), as the main time cost is the sorting step. After sorting, we use a linear traversal with the two-pointer technique, which takes O(n).
- Space Complexity: O(1), since we only use a few variables to track the pointers and counts.

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-fair-pairs/solutions/6665302/)_

```python
class Solution2563_CountTheNumberOfFairPairs_Approach3:
    def countFairPairs(self, nums, lower, upper):
        # Step 1: Sort the input array in ascending order.
        # Sorting is crucial because it allows us to efficiently count valid pairs using the two-pointer technique.
        nums.sort()

        # Initialize two pointers for counting pairs where the sum is less than or equal to `upper`.
        left = 0
        right = len(nums) - 1
        count_within_upper = 0

        # Step 2: Count pairs where the sum is less than or equal to the upper bound.
        # The two-pointer approach works by checking if the sum of `nums[left] + nums[right]` is within the upper bound.
        # If the sum is within bounds, all pairs (nums[left], nums[i]) where left < i < right are valid, so we count them.
        while left < right:
            if nums[left] + nums[right] <= upper:
                # If the current pair is valid, then all the pairs from left to right-1 are also valid.
                # We count the number of such pairs: (nums[left], nums[left+1]...), (nums[left], nums[right])
                count_within_upper += (right - left)
                left += 1  # Move left pointer to the right since we've counted all valid pairs with `nums[left]`.
            else:
                # If the sum exceeds the upper bound, we move the right pointer left to reduce the sum.
                right -= 1

        # Re-initialize pointers for counting pairs where the sum is strictly less than `lower`.
        left = 0
        right = len(nums) - 1
        count_below_lower = 0

        # Step 3: Count pairs where the sum is strictly less than the lower bound.
        while left < right:
            if nums[left] + nums[right] < lower:
                # If the sum is below the lower bound, then all pairs from left to right-1 are valid.
                count_below_lower += (right - left)
                left += 1  # Move left pointer to the right since we've counted all valid pairs with `nums[left]`.
            else:
                # If the sum exceeds or equals the lower bound, move the right pointer left to reduce the sum.
                right -= 1

        # Step 4: Return the difference between pairs within the upper bound and those below the lower bound.
        # This gives us the number of pairs whose sum is within the [lower, upper] range.
        return count_within_upper - count_below_lower

# \U0001f680\U0001f525 Keep coding and stay awesome!
```

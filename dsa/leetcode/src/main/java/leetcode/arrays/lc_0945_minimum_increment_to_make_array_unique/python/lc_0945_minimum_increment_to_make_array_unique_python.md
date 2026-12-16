[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #945 — Minimum Increment to Make Array Unique (Python)

## 📖 Problem Statement

You are given an integer array `nums`. In one move, you can pick an index `i` where `0 <= i < nums.length` and increment `nums[i]` by `1`.

Return _the minimum number of moves to make every value in_`nums` _**unique**_.

The test cases are generated so that the answer fits in a 32-bit integer.

**Example 1:**
    
    
    **Input:** nums = [1,2,2]
    **Output:** 1
    **Explanation:** After 1 move, the array could be [1, 2, 3].
    

**Example 2:**
    
    
    **Input:** nums = [3,2,1,2,1,7]
    **Output:** 6
    **Explanation:** After 6 moves, the array could be [3, 4, 1, 2, 5, 7].
    It can be shown that it is impossible for the array to have all unique values with 5 or less moves.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0945_MinimumIncrementToMakeArrayUnique_Approach1_test.py`](../../../../../../test/python/arrays/lc_0945_minimum_increment_to_make_array_unique/Solution0945_MinimumIncrementToMakeArrayUnique_Approach1_test.py) · [`Solution0945_MinimumIncrementToMakeArrayUnique_Approach2_test.py`](../../../../../../test/python/arrays/lc_0945_minimum_increment_to_make_array_unique/Solution0945_MinimumIncrementToMakeArrayUnique_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0945_MinimumIncrementToMakeArrayUnique_Approach1.py`](./Solution0945_MinimumIncrementToMakeArrayUnique_Approach1.py)

```python
class Solution0945_MinimumIncrementToMakeArrayUnique_Approach1:
    def minIncrementForUnique(self, nums: List[int]) -> int:
        min_increments = 0

        nums.sort()

        for i in range(1, len(nums)):
            # Ensure each element is greater than its previous
            if nums[i] <= nums[i - 1]:
                # Add the required increment to minIncrements
                increment = nums[i - 1] + 1 - nums[i]
                min_increments += increment

                # Set the element to be greater than its previous
                nums[i] = nums[i - 1] + 1

        return min_increments
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0945_MinimumIncrementToMakeArrayUnique_Approach2.py`](./Solution0945_MinimumIncrementToMakeArrayUnique_Approach2.py)

```python
class Solution0945_MinimumIncrementToMakeArrayUnique_Approach2:
    def minIncrementForUnique(self, nums: List[int]) -> int:
        n = len(nums)
        max_val = max(nums)
        min_increments = 0

        # Create a frequencyCount array to store the frequency of each value in nums
        frequency_count = [0] * (n + max_val)

        # Populate frequencyCount array with the frequency of each value in nums
        for val in nums:
            frequency_count[val] += 1

        # Iterate over the frequencyCount array to make all values unique
        for i in range(len(frequency_count)):
            if frequency_count[i] <= 1:
                continue

            # Determine excess occurrences, carry them over to the next value,
            # ensure single occurrence for current value, and update min_increments.
            duplicates = frequency_count[i] - 1
            frequency_count[i + 1] += duplicates
            frequency_count[i] = 1
            min_increments += duplicates

        return min_increments
```

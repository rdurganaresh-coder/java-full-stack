[← Back to Dynamic Programming](../../README.md)

# 🧩 #2501 — Longest Square Streak in an Array (Python)

## 📖 Problem Statement

You are given an integer array `nums`. A subsequence of `nums` is called a **square streak** if:

  * The length of the subsequence is at least `2`, and
  * **after** sorting the subsequence, each element (except the first element) is the **square** of the previous number.



Return _the length of the**longest square streak** in _`nums` _, or return_`-1` _if there is no**square streak**._

A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** nums = [4,3,6,16,8,2]
    **Output:** 3
    **Explanation:** Choose the subsequence [4,16,2]. After sorting it, it becomes [2,4,16].
    - 4 = 2 * 2.
    - 16 = 4 * 4.
    Therefore, [4,16,2] is a square streak.
    It can be shown that every subsequence of length 4 is not a square streak.
    

**Example 2:**
    
    
    **Input:** nums = [2,3,5,6,7]
    **Output:** -1
    **Explanation:** There is no square streak in nums so return -1.
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `2 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2501_LongestSquareStreakInAnArray_Approach1_test.py`](../../../../../../test/python/dp/lc_2501_longest_square_streak_in_an_array/Solution2501_LongestSquareStreakInAnArray_Approach1_test.py) · [`Solution2501_LongestSquareStreakInAnArray_Approach2_test.py`](../../../../../../test/python/dp/lc_2501_longest_square_streak_in_an_array/Solution2501_LongestSquareStreakInAnArray_Approach2_test.py) · [`Solution2501_LongestSquareStreakInAnArray_Approach3_test.py`](../../../../../../test/python/dp/lc_2501_longest_square_streak_in_an_array/Solution2501_LongestSquareStreakInAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2501_LongestSquareStreakInAnArray_Approach1.py`](./Solution2501_LongestSquareStreakInAnArray_Approach1.py)

```python
class Solution2501_LongestSquareStreakInAnArray_Approach1:
    def longestSquareStreak(self, nums: List[int]) -> int:
        # Sort the array in ascending order
        nums.sort()

        # Set to keep track of numbers we've already processed
        processed_numbers = set()

        longest_streak = 0

        # Iterate through each number in the sorted array
        for current in nums:
            # Skip if we've already processed this number
            if current in processed_numbers:
                continue

            streak = current
            streak_length = 1

            # Continue the streak as long as we can find the square of the current number
            while streak * streak <= 10**5:
                if self._binary_search(nums, streak * streak):
                    streak *= streak
                    processed_numbers.add(streak)
                    streak_length += 1
                else:
                    break

            # Update the longest streak if necessary
            longest_streak = max(longest_streak, streak_length)

        # Return -1 if no valid streak found, otherwise return the longest streak
        return longest_streak if longest_streak >= 2 else -1

    # Binary search helper function to efficiently find a value in the sorted array
    def _binary_search(self, nums: List[int], target: int) -> bool:
        left, right = 0, len(nums) - 1

        while left <= right:
            mid = (left + right) // 2
            if nums[mid] == target:
                return True
            elif nums[mid] < target:
                left = mid + 1
            else:
                right = mid - 1

        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2501_LongestSquareStreakInAnArray_Approach2.py`](./Solution2501_LongestSquareStreakInAnArray_Approach2.py)

```python
class Solution2501_LongestSquareStreakInAnArray_Approach2:
    def longestSquareStreak(self, nums: List[int]) -> int:
        longest_streak = 0

        # Create a set to store all unique numbers from the input array
        unique_numbers = set(nums)

        # Iterate through each number in the input array
        for start_number in nums:
            current_streak = 0
            current = start_number

            # Continue the streak as long as we can find the next square in the set
            while current in unique_numbers:
                current_streak += 1

                # Break if the next square would be larger than 10^5 (problem constraint)
                if current * current > 10**5:
                    break

                current *= current

            # Update the longest streak if necessary
            longest_streak = max(longest_streak, current_streak)

        # Return -1 if no valid streak found, otherwise return the longest streak
        return longest_streak if longest_streak >= 2 else -1
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2501_LongestSquareStreakInAnArray_Approach3.py`](./Solution2501_LongestSquareStreakInAnArray_Approach3.py)

```python
class Solution2501_LongestSquareStreakInAnArray_Approach3:
    def longestSquareStreak(self, nums: List[int]) -> int:
        # Dictionary to store the length of square streak for each number
        streak_lengths = {}

        nums.sort()

        for number in nums:
            root = int(number**0.5)

            # Check if the number is a perfect square and its square root is in the dictionary
            if root * root == number and root in streak_lengths:
                # Extend the streak from its square root
                streak_lengths[number] = streak_lengths[root] + 1
            else:
                # Start a new streak
                streak_lengths[number] = 1

        # Find the maximum streak length
        longest_streak = max(streak_lengths.values(), default=0)

        # Return -1 if no valid streak found, otherwise return the longest streak
        return longest_streak if longest_streak > 1 else -1
```

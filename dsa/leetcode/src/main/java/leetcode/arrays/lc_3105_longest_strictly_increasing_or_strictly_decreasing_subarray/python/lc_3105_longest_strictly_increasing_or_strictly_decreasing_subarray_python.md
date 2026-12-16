[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3105 — Longest Strictly Increasing or Strictly Decreasing Subarray (Python)

## 📖 Problem Statement

You are given an array of integers `nums`. Return _the length of the**longest** subarray of _`nums` _which is either**strictly increasing** or **strictly decreasing**_.

**Example 1:**

**Input:** nums = [1,4,3,3,2]

**Output:** 2

**Explanation:**

The strictly increasing subarrays of `nums` are `[1]`, `[2]`, `[3]`, `[3]`, `[4]`, and `[1,4]`.

The strictly decreasing subarrays of `nums` are `[1]`, `[2]`, `[3]`, `[3]`, `[4]`, `[3,2]`, and `[4,3]`.

Hence, we return `2`.

**Example 2:**

**Input:** nums = [3,3,3,3]

**Output:** 1

**Explanation:**

The strictly increasing subarrays of `nums` are `[3]`, `[3]`, `[3]`, and `[3]`.

The strictly decreasing subarrays of `nums` are `[3]`, `[3]`, `[3]`, and `[3]`.

Hence, we return `1`.

**Example 3:**

**Input:** nums = [3,2,1]

**Output:** 3

**Explanation:**

The strictly increasing subarrays of `nums` are `[3]`, `[2]`, and `[1]`.

The strictly decreasing subarrays of `nums` are `[3]`, `[2]`, `[1]`, `[3,2]`, `[2,1]`, and `[3,2,1]`.

Hence, we return `3`.

**Constraints:**

  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach1_test.py`](../../../../../../test/python/arrays/lc_3105_longest_strictly_increasing_or_strictly_decreasing_subarray/Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach1_test.py) · [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2_test.py`](../../../../../../test/python/arrays/lc_3105_longest_strictly_increasing_or_strictly_decreasing_subarray/Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2_test.py) · [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3_test.py`](../../../../../../test/python/arrays/lc_3105_longest_strictly_increasing_or_strictly_decreasing_subarray/Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach1.py`](./Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach1.py)

```python
class Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach1:
    def longestMonotonicSubarray(self, nums: list[int]) -> int:
        max_length = 0

        # Find longest strictly increasing subarray
        for start in range(len(nums)):
            curr_length = 1
            for pos in range(start + 1, len(nums)):
                # Extend subarray if next element is larger
                if nums[pos] > nums[pos - 1]:
                    curr_length += 1
                else:
                    # Break if sequence is not increasing anymore
                    break
            max_length = max(max_length, curr_length)

        # Find longest strictly decreasing subarray
        for start in range(len(nums)):
            curr_length = 1
            for pos in range(start + 1, len(nums)):
                # Extend subarray if next element is smaller
                if nums[pos] < nums[pos - 1]:
                    curr_length += 1
                else:
                    # Break if sequence is not decreasing anymore
                    break
            max_length = max(max_length, curr_length)

        return max_length  # Return the longer of increasing or decreasing sequences
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2.py`](./Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2.py)

```python
class Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2:
    def longestMonotonicSubarray(self, nums: list[int]) -> int:
        # Track current lengths of increasing and decreasing sequences
        inc_length = dec_length = max_length = 1

        # Iterate through array comparing adjacent elements
        for pos in range(len(nums) - 1):
            if nums[pos + 1] > nums[pos]:
                # If next element is larger, extend increasing sequence
                inc_length += 1
                dec_length = 1  # Reset decreasing sequence
            elif nums[pos + 1] < nums[pos]:
                # If next element is smaller, extend decreasing sequence
                dec_length += 1
                inc_length = 1  # Reset increasing sequence
            else:
                # If elements are equal, reset both sequences
                inc_length = dec_length = 1

            # Update max length considering both sequences
            max_length = max(max_length, inc_length, dec_length)

        return max_length
```

### 🐍 Python 3: ✅ Keep the Streak Alive | One Pass — [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3.py`](./Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3.py)

#### 📝 Explanation

For each number,  and  are the lengths of the increasing and decreasing streaks that end there. They work just like LeetCode streak: a step in the right direction keeps the streak alive, a wrong step breaks it back to 1:

The answer is the longest streak: 4, for . Hope this one keeps your streak alive too!

**Complexity**

$$O(n)$$ Time and $$O(1)$$ Space

-----

**Bonus: Group the Arrows**

Every step between neighbours is an arrow: up, down or flat. A strictly monotone subarray is a streak of equal arrows, and k arrows cover k + 1 numbers:

So the answer is the longest non-flat streak plus one, which is exactly what  gives:

A single number or an all-flat array has no non-flat streak, so  gives 1.

**Complexity**

$$O(n)$$ Time and $$O(n)$$ Space

_Explanation source: [original post](https://leetcode.com/problems/longest-strictly-increasing-or-strictly-decreasing-subarray/solutions/8609693/)_

```python
class Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3:
    def longestMonotonicSubarray(self, nums: list[int]) -> int:
        best = up = down = 1
        for a, b in pairwise(nums):
            up = up + 1 if a < b else 1  # increasing streak ending at b
            down = down + 1 if a > b else 1  # decreasing streak ending at b
            best = max(best, up, down)
        return best
```

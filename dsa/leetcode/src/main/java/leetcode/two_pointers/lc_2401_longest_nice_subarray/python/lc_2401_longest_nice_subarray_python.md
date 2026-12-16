[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2401 — Longest Nice Subarray (Python)

## 📖 Problem Statement

You are given an array `nums` consisting of **positive** integers.

We call a subarray of `nums` **nice** if the bitwise **AND** of every pair of elements that are in **different** positions in the subarray is equal to `0`.

Return _the length of the**longest** nice subarray_.

A **subarray** is a **contiguous** part of an array.

**Note** that subarrays of length `1` are always considered nice.

**Example 1:**
    
    
    **Input:** nums = [1,3,8,48,10]
    **Output:** 3
    **Explanation:** The longest nice subarray is [3,8,48]. This subarray satisfies the conditions:
    - 3 AND 8 = 0.
    - 3 AND 48 = 0.
    - 8 AND 48 = 0.
    It can be proven that no longer nice subarray can be obtained, so we return 3.

**Example 2:**
    
    
    **Input:** nums = [3,1,5,11,13]
    **Output:** 1
    **Explanation:** The length of the longest nice subarray is 1. Any subarray of length 1 can be chosen.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2401_LongestNiceSubarray_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2401_longest_nice_subarray/Solution2401_LongestNiceSubarray_Approach1_test.py) · [`Solution2401_LongestNiceSubarray_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2401_longest_nice_subarray/Solution2401_LongestNiceSubarray_Approach2_test.py) · [`Solution2401_LongestNiceSubarray_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2401_longest_nice_subarray/Solution2401_LongestNiceSubarray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2401_LongestNiceSubarray_Approach1.py`](./Solution2401_LongestNiceSubarray_Approach1.py)

```python
class Solution2401_LongestNiceSubarray_Approach1:
    def longestNiceSubarray(self, nums: list[int]) -> int:
        max_length = 1  # Track the maximum nice subarray length found

        for start in range(len(nums) - max_length):
            current_length = 1  # Length of current nice subarray
            used_bits = nums[start]  # Track which bits are used in our subarray

            # Try to extend the subarray
            for end in range(start + 1, len(nums)):
                # If no bits overlap between current number and used bits, we can extend
                if (used_bits & nums[end]) == 0:
                    used_bits |= nums[
                        end
                    ]  # Add new number's bits to our tracker
                    current_length += 1
                # If bits overlap, this number can't be part of our nice subarray
                else:
                    break

            # Update max length if we found a longer nice subarray
            max_length = max(max_length, current_length)

        return max_length
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2401_LongestNiceSubarray_Approach2.py`](./Solution2401_LongestNiceSubarray_Approach2.py)

```python
class Solution2401_LongestNiceSubarray_Approach2:
    def longestNiceSubarray(self, nums: list[int]) -> int:
        used_bits = 0  # Tracks bits used in current window
        window_start = 0  # Start position of current window
        max_length = 0  # Length of longest nice subarray found

        for window_end in range(len(nums)):
            # If current number shares bits with window, shrink window from left
            # until there's no bit conflict
            while used_bits & nums[window_end] != 0:
                used_bits ^= nums[
                    window_start
                ]  # Remove leftmost element's bits
                window_start += 1  # Shrink window from left

            # Add current number to the window
            used_bits |= nums[window_end]

            # Update max length if current window is longer
            max_length = max(max_length, window_end - window_start + 1)

        return max_length
```

### 🐍 Python 3: ✔️ Sliding Window | Python | C++ | Java | JS | C# | Go | Rust | Swift — [`Solution2401_LongestNiceSubarray_Approach3.py`](./Solution2401_LongestNiceSubarray_Approach3.py)

#### 📝 Explanation

**Support by Upvoting the Post ⬆️**

**Intuition**

The key insight for this problem is understanding what makes a subarray "nice" - for any two distinct elements in the subarray, **their bitwise AND should be 0**. This means no two elements in the subarray can have a common set bit. In other words, each bit position can be set in at most one element within the nice subarray.
We can think of this as a "bit usage" problem - once an element uses certain bits (has 1s in certain positions), no other element in our nice subarray can use those same bits.

**Approach**

I'll use a **sliding window** technique with these steps:
1. Maintain a variable `used_bits` that tracks which bits are currently "used" by elements in our window
2. For each element:
    - If it doesn't share bits with `used_bits`, add it to our window
    - If it shares bits, shrink the window from the left until there's no conflict
3. Keep track of the maximum window size seen

The key operations are:
  - `used_bits & nums[right] != 0`: Checks if the current number shares any bits with our window
  - `used_bits ^= nums[left]`: Removes the leftmost element's bits from our tracking
  - `used_bits |= nums[right]`: Adds the current element's bits to our tracking

**Complexity**

- Time complexity: `O(n)`

- Space complexity: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/longest-nice-subarray/solutions/6549421/)_

```python
class Solution2401_LongestNiceSubarray_Approach3:
    def longestNiceSubarray(self, nums: List[int]) -> int:
        n = len(nums)
        max_length = 1

        left = 0
        used_bits = 0

        for right in range(n):
            while used_bits & nums[right] != 0:
                used_bits ^= nums[left]
                left += 1

            used_bits |= nums[right]

            max_length = max(max_length, right - left + 1)

        return max_length
```

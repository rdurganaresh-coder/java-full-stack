[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #674 — Longest Continuous Increasing Subsequence (Python)

## 📖 Problem Statement

Given an unsorted array of integers `nums`, return _the length of the longest**continuous increasing subsequence** (i.e. subarray)_. The subsequence must be **strictly** increasing.

A **continuous increasing subsequence** is defined by two indices `l` and `r` (`l < r`) such that it is `[nums[l], nums[l + 1], ..., nums[r - 1], nums[r]]` and for each `l <= i < r`, `nums[i] < nums[i + 1]`.

**Example 1:**
    
    
    **Input:** nums = [1,3,5,4,7]
    **Output:** 3
    **Explanation:** The longest continuous increasing subsequence is [1,3,5] with length 3.
    Even though [1,3,5,7] is an increasing subsequence, it is not continuous as elements 5 and 7 are separated by element
    4.
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2,2,2]
    **Output:** 1
    **Explanation:** The longest continuous increasing subsequence is [2] with length 1. Note that it must be strictly
    increasing.
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^9 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0674_LongestContinuousIncreasingSubsequence_Approach1_test.py`](../../../../../../test/python/arrays/lc_0674_longest_continuous_increasing_subsequence/Solution0674_LongestContinuousIncreasingSubsequence_Approach1_test.py) · [`Solution0674_LongestContinuousIncreasingSubsequence_Approach2_test.py`](../../../../../../test/python/arrays/lc_0674_longest_continuous_increasing_subsequence/Solution0674_LongestContinuousIncreasingSubsequence_Approach2_test.py) · [`Solution0674_LongestContinuousIncreasingSubsequence_Approach3_test.py`](../../../../../../test/python/arrays/lc_0674_longest_continuous_increasing_subsequence/Solution0674_LongestContinuousIncreasingSubsequence_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0674_LongestContinuousIncreasingSubsequence_Approach1.py`](./Solution0674_LongestContinuousIncreasingSubsequence_Approach1.py)

```python
class Solution0674_LongestContinuousIncreasingSubsequence_Approach1(object):
    def findLengthOfLCIS(self, nums):
        ans = anchor = 0
        for i in range(len(nums)):
            if i and nums[i-1] >= nums[i]: anchor = i
            ans = max(ans, i - anchor + 1)
        return ans
```

### 🐍 Python 2: Python 🔥 || Linear Scan 🧠 || Sliding Window Logic 🚀 || Beginner Friendly ⛳️ — [`Solution0674_LongestContinuousIncreasingSubsequence_Approach2.py`](./Solution0674_LongestContinuousIncreasingSubsequence_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem asks for the **Longest Continuous Increasing Subsequence**. The keyword here is "Continuous." This means we don't need complex recursion or dynamic programming; we just need to look at adjacent numbers. If the current number is greater than the previous one, our "streak" continues. If it isn't, our streak breaks, and we have to start counting again from 1.

**Approach**

1.  **Initialize Counters:** We start with two variables:
      * `max_len`: To keep track of the longest streak we've seen so far.
      * `curr_len`: To count the length of the streak we are currently on.
        Both start at 1 (since any single number is a sequence of length 1).
2.  **Iterate through the Array:** We start a loop from the second element (index 1) to the end of the array.
3.  **Check Continuity:** \* If `nums[i] > nums[i-1]`, it means the sequence is still increasing. We increment `curr_len` by 1.
      * Otherwise, the "increasing" chain is broken. We reset `curr_len` back to 1.
4.  **Update Global Maximum:** At every step, we update `max_len` to be the maximum of itself and `curr_len`.
5.  **Return:** Once the loop finishes, `max_len` holds the answer.

**Complexity**

  - Time complexity: $$O(n)$$
    *We traverse the array exactly once.*
  - Space complexity: $$O(1)$$
    *We only use two integer variables, regardless of the size of the input.*

_Explanation source: [original post](https://leetcode.com/problems/longest-continuous-increasing-subsequence/solutions/7991771/)_

```python
class Solution0674_LongestContinuousIncreasingSubsequence_Approach2:
    def findLengthOfLCIS(self, nums: List[int]) -> int:
        if not nums:
            return 0

        n = len(nums)
        max_len = 1
        curr_len = 1

        # Scan the array once
        for i in range(1, n):
            # If current element is greater than the previous, increment streak
            if nums[i-1] < nums[i]:
                curr_len += 1
            else:
                # Streak broken, reset to 1
                curr_len = 1

            # Keep track of the highest streak found
            max_len = max(max_len, curr_len)

        return max_len
```

### 🐍 Python 3: Simple Python Solution - Beats 100% — [`Solution0674_LongestContinuousIncreasingSubsequence_Approach3.py`](./Solution0674_LongestContinuousIncreasingSubsequence_Approach3.py)

```python
class Solution0674_LongestContinuousIncreasingSubsequence_Approach3:
    def findLengthOfLCIS(self, nums: list[int]) -> int:
        n = len(nums)
        long = 1
        currLen = 1
        for i in range(1, n):
            if nums[i] > nums[i - 1]:
                currLen += 1
                long = max(long, currLen)
            else:
                currLen = 1
        return long
```

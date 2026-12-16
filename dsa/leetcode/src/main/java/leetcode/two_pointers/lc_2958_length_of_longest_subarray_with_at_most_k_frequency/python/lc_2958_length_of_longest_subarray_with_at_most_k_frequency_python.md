[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2958 — Length of Longest Subarray With at Most K Frequency (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

The **frequency** of an element `x` is the number of times it occurs in an array.

An array is called **good** if the frequency of each element in this array is **less than or equal** to `k`.

Return _the length of the**longest** **good** subarray of_ `nums` _._

A **subarray** is a contiguous non-empty sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,1,2,3,1,2], k = 2
    **Output:** 6
    **Explanation:** The longest possible good subarray is [1,2,3,1,2,3] since the values 1, 2, and 3 occur at most twice in this subarray. Note that the subarrays [2,3,1,2,3,1] and [3,1,2,3,1,2] are also good.
    It can be shown that there are no good subarrays with length more than 6.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,1,2,1,2,1,2], k = 1
    **Output:** 2
    **Explanation:** The longest possible good subarray is [1,2] since the values 1 and 2 occur at most once in this subarray. Note that the subarray [2,1] is also good.
    It can be shown that there are no good subarrays with length more than 2.
    

**Example 3:**
    
    
    **Input:** nums = [5,5,5,5,5,5,5], k = 4
    **Output:** 4
    **Explanation:** The longest possible good subarray is [5,5,5,5] since the value 5 occurs 4 times in this subarray.
    It can be shown that there are no good subarrays with length more than 4.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2958_length_of_longest_subarray_with_at_most_k_frequency/Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1_test.py) · [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2958_length_of_longest_subarray_with_at_most_k_frequency/Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2_test.py) · [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2958_length_of_longest_subarray_with_at_most_k_frequency/Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1.py`](./Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1.py)

```python
class Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1:
    def maxSubarrayLength(self, nums: List[int], k: int) -> int:
        ans, start = 0, -1
        frequency = Counter()
        for end in range(len(nums)):
            frequency[nums[end]] += 1
            while frequency[nums[end]] > k:
                start += 1
                frequency[nums[start]] -= 1
            ans = max(ans, end - start)
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2.py`](./Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2.py)

```python
class Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2:
    def maxSubarrayLength(self, nums: List[int], k: int) -> int:
        n = len(nums)
        frequency = Counter()
        start = 0
        chars_with_freq_over_k = 0
        for end in range(n):
            frequency[nums[end]] += 1
            if frequency[nums[end]] == k + 1:
                chars_with_freq_over_k += 1
            if chars_with_freq_over_k:
                frequency[nums[start]] -= 1
                if frequency[nums[start]] == k:
                    chars_with_freq_over_k -= 1
                start += 1
        return n - start
```

### 🐍 Python 3: Easy Sliding Window | O(n) Time  — [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach3.py`](./Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach3.py)

#### 📝 Explanation

**Approach**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to find the longest subarray where every number appears at most `k` times. We use the sliding window technique with two pointers:

`i` → left end of the window
`j` → right end of the window
`m` → stores the frequency of every number inside the current window

We expand the window by moving `j`:

Whenever we add `nums[j]`, increase its frequency. If its frequency becomes greater than `k`, the current window is invalid.
So we move `i` forward and decrease the frequencies until the window becomes valid again (frequency remains equal to or less than `k` ).

Then we calculate the length:

and keep the maximum.

---

**Complexity**

- Time complexity: $O(n)$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(n)$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

_Explanation source: [original post](https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/solutions/8456130/)_

```python
class Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach3:
    def maxSubarrayLength(self, nums, k):
        m = {}

        i = 0
        res = 0

        for j in range(len(nums)):
            m[nums[j]] = m.get(nums[j], 0) + 1

            while m[nums[j]] > k:
                m[nums[i]] -= 1
                i += 1

            res = max(res, j - i + 1)

        return res
```

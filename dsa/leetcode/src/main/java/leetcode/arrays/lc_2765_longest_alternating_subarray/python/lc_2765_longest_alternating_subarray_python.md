[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2765 — Longest Alternating Subarray (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. A subarray `s` of length `m` is called **alternating** if:

  * `m` is greater than `1`.
  * `s_1 = s_0 + 1`.
  * The **0-indexed** subarray `s` looks like `[s_0, s_1, s_0, s_1,...,s_(m-1) % 2]`. In other words, `s_1 - s_0 = 1`, `s_2 - s_1 = -1`, `s_3 - s_2 = 1`, `s_4 - s_3 = -1`, and so on up to `s[m - 1] - s[m - 2] = (-1)^m`.



Return _the maximum length of all**alternating** subarrays present in _`nums` _or_`-1` _if no such subarray exists_ _._

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**

**Input:** nums = [2,3,4,3,4]

**Output:** 4

**Explanation:**

The alternating subarrays are `[2, 3]`, `[3,4]`, `[3,4,3]`, and `[3,4,3,4]`. The longest of these is `[3,4,3,4]`, which is of length 4.

**Example 2:**

**Input:** nums = [4,5,6]

**Output:** 2

**Explanation:**

`[4,5]` and `[5,6]` are the only two alternating subarrays. They are both of length 2.

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2765_LongestAlternatingSubarray_test.py`](../../../../../../test/python/arrays/lc_2765_longest_alternating_subarray/Solution2765_LongestAlternatingSubarray_test.py)

### 🐍 Python 1: 2765. Longest Alternating Subarray, Time complexity: O(N), Space complexity: O(1) — [`Solution2765_LongestAlternatingSubarray.py`](./Solution2765_LongestAlternatingSubarray.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-alternating-subarray/solutions/6177465/)_

```python
class Solution2765_LongestAlternatingSubarray:
    def alternatingSubarray(self, nums):
        max_len_alt_subarray = None
        running_len_alt_subarray = None

        len_nums = len(nums)

        i = 0
        while (i < len_nums):
            if (running_len_alt_subarray is not None and i >= 2 and nums[i-2] == nums[i]):
                running_len_alt_subarray += 1
            elif (i >= 1 and nums[i-1] == nums[i] - 1):
                running_len_alt_subarray = 2
            else:
                running_len_alt_subarray = None

            if ((max_len_alt_subarray is None and running_len_alt_subarray is not None) or (max_len_alt_subarray is not None and running_len_alt_subarray is not None and running_len_alt_subarray > max_len_alt_subarray)):
                max_len_alt_subarray = running_len_alt_subarray
            i += 1

        if (max_len_alt_subarray is not None):
            return max_len_alt_subarray
        else:
            return -1
```

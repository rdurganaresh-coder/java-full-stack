[← Back to Dynamic Programming](../../README.md)

# 🧩 #2750 — Ways to Split Array Into Good Subarrays (Python)

## 📖 Problem Statement

You are given a binary array `nums`.

A subarray of an array is **good** if it contains **exactly** **one** element with the value `1`.

Return _an integer denoting the number of ways to split the array_`nums` _into**good** subarrays_. As the number may be too large, return it **modulo** `10^9 + 7`.

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [0,1,0,0,1]
    **Output:** 3
    **Explanation:** There are 3 ways to split nums into good subarrays:
    - [0,1] [0,0,1]
    - [0,1,0] [0,1]
    - [0,1,0,0] [1]
    

**Example 2:**
    
    
    **Input:** nums = [0,1,0]
    **Output:** 1
    **Explanation:** There is 1 way to split nums into good subarrays:
    - [0,1,0]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2750_WaysToSplitArrayIntoGoodSubarrays_test.py`](../../../../../../test/python/dp/lc_2750_ways_to_split_array_into_good_subarrays/Solution2750_WaysToSplitArrayIntoGoodSubarrays_test.py)

### 🐍 Python 1: O(n) Count Gaps Between 1's — [`Solution2750_WaysToSplitArrayIntoGoodSubarrays.py`](./Solution2750_WaysToSplitArrayIntoGoodSubarrays.py)

#### 📝 Explanation

**Intuition**

We want to count how many ways we can split the array into **non-empty subarrays** such that **each subarray contains exactly one `1`**.

To understand the logic, imagine the array is like this:

We see that there are two `1`s in this array. Between each pair of `1`s, the number of ways to split is determined by the number of zeros between them **plus one**. This is because every position between the `1`s gives us a new way to split.

In our example:

- The first `1` is at index 1.
- The next `1` is at index 4.
- There are 2 zeros between them (at index 2 and 3).
- That gives us `4 - 1 = 3` ways to split between them.

So for each gap between two `1`s, we multiply the answer by the distance between their indices. This gives us all the combinations of how we can place the cuts between the `1`s to form valid subarrays.

If there are **no `1`s**, we cannot make any valid split, so we return 0.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/ways-to-split-array-into-good-subarrays/solutions/6651641/)_

```python
class Solution2750_WaysToSplitArrayIntoGoodSubarrays:
    def numberOfGoodSubarraySplits(self, nums: List[int]) -> int:       
        last_idx = -1
        ans = 1
        mod = 1_000_000_007

        for i in range(len(nums)):
            if last_idx == -1 and nums[i] == 1:
                last_idx = i
            elif last_idx != -1 and nums[i] == 1:
                ans = (ans * (i - last_idx)) % mod
                last_idx = i

        return ans if last_idx != -1 else 0
```

[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3255 — Find the Power of K-Size Subarrays II (Python)

## 📖 Problem Statement

You are given an array of integers `nums` of length `n` and a _positive_ integer `k`.

The **power** of an array is defined as:

  * Its **maximum** element if _all_ of its elements are **consecutive** and **sorted** in **ascending** order.
  * -1 otherwise.



You need to find the **power** of all subarrays of `nums` of size `k`.

Return an integer array `results` of size `n - k + 1`, where `results[i]` is the _power_ of `nums[i..(i + k - 1)]`.

**Example 1:**

**Input:** nums = [1,2,3,4,3,2,5], k = 3

**Output:** [3,4,-1,-1,-1]

**Explanation:**

There are 5 subarrays of `nums` of size 3:

  * `[1, 2, 3]` with the maximum element 3.
  * `[2, 3, 4]` with the maximum element 4.
  * `[3, 4, 3]` whose elements are **not** consecutive.
  * `[4, 3, 2]` whose elements are **not** sorted.
  * `[3, 2, 5]` whose elements are **not** consecutive.



**Example 2:**

**Input:** nums = [2,2,2,2,2], k = 4

**Output:** [-1,-1]

**Example 3:**

**Input:** nums = [3,2,3,2,3,2], k = 2

**Output:** [-1,3,-1,3,-1]

**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`
  * `1 <= k <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3255_FindThePowerOfKSizeSubarraysIi_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3255_find_the_power_of_k_size_subarrays_ii/Solution3255_FindThePowerOfKSizeSubarraysIi_Approach1_test.py) · [`Solution3255_FindThePowerOfKSizeSubarraysIi_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3255_find_the_power_of_k_size_subarrays_ii/Solution3255_FindThePowerOfKSizeSubarraysIi_Approach2_test.py)

### 🐍 Python 1: Friendly Code &  ✅Simple Solution beat 100%✅ both space & time ✅ — [`Solution3255_FindThePowerOfKSizeSubarraysIi_Approach1.py`](./Solution3255_FindThePowerOfKSizeSubarraysIi_Approach1.py)

```python
class Solution3255_FindThePowerOfKSizeSubarraysIi_Approach1:
    def resultsArray(self, nums: List[int], k: int) -> List[int]:
        n = len(nums)
        result = []
        valid = True
        for i in range(1, k):
            if nums[i] != nums[i - 1] + 1:
                valid = False
                break
        result.append(nums[k - 1] if valid else -1)

        for i in range(k, n):
            if nums[i] != nums[i - 1] + 1:
                valid = False
            if nums[i - k + 1] != nums[i - k] + 1:
                valid = True
                for j in range(i - k + 2, i + 1):
                    if nums[j] != nums[j - 1] + 1:
                        valid = False
                        break
            result.append(nums[i] if valid else -1)

        return result
```

### 🐍 Python 2: 🚀 O(n) Solution with Clear Explanation | Sliding Window Approach — [`Solution3255_FindThePowerOfKSizeSubarraysIi_Approach2.py`](./Solution3255_FindThePowerOfKSizeSubarraysIi_Approach2.py)

#### 📝 Explanation

**Intuition**

When I first saw this problem, I noticed that we need to check two things for each subarray:
1. Are all elements consecutive? (like [1,2,3] or [4,5,6])
2. Are they in ascending order?

The key insight is that we can track consecutive numbers using a sliding window approach. If numbers aren't consecutive, we can reset our window start position.

**Approach**

I used a sliding window technique with two pointers:
- `l` (left pointer): Marks the start of our current consecutive sequence
- `r` (right pointer): Moves through the array element by element

Here's how it works:
1. We move the right pointer `r` through the array
2. If we find a number that's not consecutive with the previous one (nums[r-1] + 1 != nums[r]), we reset our left pointer to the current position
3. When our window size (r - l + 1) reaches k, we check if we have a valid subarray
4. For a valid subarray, we take its maximum value (which is nums[r] since it's sorted and consecutive)
5. If invalid, we keep the default -1 value

**Complexity**

- Time complexity: $$O(n)$$ where n is the length of nums
  * We only traverse the array once with our two pointers
- Space complexity: $$O(n-k+1)$$ for the result array
  * We only need to store the results for each valid window position

_Explanation source: [original post](https://leetcode.com/problems/find-the-power-of-k-size-subarrays-ii/solutions/6452881/)_

```python
class Solution3255_FindThePowerOfKSizeSubarraysIi_Approach2:
    def resultsArray(self, nums: List[int], k: int) -> List[int]:
        l = 0
        r = 0
        res = [-1] * (len(nums) - k + 1)
        while r < len(nums):
            if r > 0 and nums[r - 1] + 1 != nums[r]:
                l = r
            if r - l + 1 >= k:
                res[r - (k - 1)] = nums[r]
            r += 1
        return res
```

[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2760 — Longest Even Odd Subarray With Threshold (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `threshold`.

Find the length of the **longest subarray** of `nums` starting at index `l` and ending at index `r` `(0 <= l <= r < nums.length)` that satisfies the following conditions:

  * `nums[l] % 2 == 0`
  * For all indices `i` in the range `[l, r - 1]`, `nums[i] % 2 != nums[i + 1] % 2`
  * For all indices `i` in the range `[l, r]`, `nums[i] <= threshold`



Return _an integer denoting the length of the longest such subarray._

**Note:** A **subarray** is a contiguous non-empty sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [3,2,5,4], threshold = 5
    **Output:** 3
    **Explanation:** In this example, we can select the subarray that starts at l = 1 and ends at r = 3 => [2,5,4]. This subarray satisfies the conditions.
    Hence, the answer is the length of the subarray, 3. We can show that 3 is the maximum possible achievable length.

**Example 2:**
    
    
    **Input:** nums = [1,2], threshold = 2
    **Output:** 1
    **Explanation:** In this example, we can select the subarray that starts at l = 1 and ends at r = 1 => [2]. 
    It satisfies all the conditions and we can show that 1 is the maximum possible achievable length.
    

**Example 3:**
    
    
    **Input:** nums = [2,3,4,5], threshold = 4
    **Output:** 3
    **Explanation:** In this example, we can select the subarray that starts at l = 0 and ends at r = 2 => [2,3,4]. 
    It satisfies all the conditions.
    Hence, the answer is the length of the subarray, 3. We can show that 3 is the maximum possible achievable length.
    

**Constraints:**

  * `1 <= nums.length <= 100 `
  * `1 <= nums[i] <= 100 `
  * `1 <= threshold <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2760_LongestEvenOddSubarrayWithThreshold_test.py`](../../../../../../test/python/two_pointers/lc_2760_longest_even_odd_subarray_with_threshold/Solution2760_LongestEvenOddSubarrayWithThreshold_test.py)

### 🐍 Python 1: Python 3   ||   12 lines,  w/ explanation   ||   T/M: 90% / 85% — [`Solution2760_LongestEvenOddSubarrayWithThreshold.py`](./Solution2760_LongestEvenOddSubarrayWithThreshold.py)

#### 📝 Explanation

Here's the plan:

The variables `ans` and `cnt` are initialized to 0. `ans` stores the length of the current longest subarray, and `cnt` will keep track of the length of the current subarray being examined.

We iterate over the elements of`nums`, noting which of three conditions, which determines the length of the current subarray:

- If `num` is greater than threshold, it means the current subarray cannot continue, so `cnt` is reset to 0.

- If cnt is non-zero (c`nt != 0`) and the parity (even/odd) of the previous number (`parity`) is different from the parity of the current number (`num%2`), it means the current subarray can continue, so `cnt` is incremented by 1. The parity is updated by XORing (`parity^= 1`) the current parity value with 1.

- If the above conditions are not met, it means a new subarray with a different parity needs to be started. The current number determines the parity, and `cnt` is set to the opposite parity (`parity^1`).

After updating `cnt` based on the conditions, the code updates`ans`.

Once the loop is finished, the code returns`ans`, which represents the length of the longest subarray satisfying the conditions.

[https://leetcode.com/problems/longest-even-odd-subarray-with-threshold/submissions/1297892182/?submissionId=984648317](https://leetcode.com/problems/longest-even-odd-subarray-with-threshold/submissions/1297892182/?submissionId=984648317)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~`len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/longest-even-odd-subarray-with-threshold/solutions/3709278/)_

```python
class Solution2760_LongestEvenOddSubarrayWithThreshold:
    def longestAlternatingSubarray(self, nums: List[int], threshold: int) -> int:

        ans, cnt = 0, 0

        for i, num in enumerate(nums):

            if num > threshold:
                cnt = 0

            elif cnt and parity != num%2:
                parity^= 1
                cnt+= 1

            else:
                parity = num%2
                cnt = parity^1

            ans = max(ans, cnt)

        return ans
```

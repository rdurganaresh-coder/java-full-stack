[← Back to Dynamic Programming](../../README.md)

# 🧩 #2321 — Maximum Score Of Spliced Array (Python)

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `nums1` and `nums2`, both of length `n`.

You can choose two integers `left` and `right` where `0 <= left <= right < n` and **swap** the subarray `nums1[left...right]` with the subarray `nums2[left...right]`.

  * For example, if `nums1 = [1,2,3,4,5]` and `nums2 = [11,12,13,14,15]` and you choose `left = 1` and `right = 2`, `nums1` becomes `[1,**_12,13_** ,4,5]` and `nums2` becomes `[11,**_2,3_** ,14,15]`.



You may choose to apply the mentioned operation **once** or not do anything.

The **score** of the arrays is the **maximum** of `sum(nums1)` and `sum(nums2)`, where `sum(arr)` is the sum of all the elements in the array `arr`.

Return _the**maximum possible score**_.

A **subarray** is a contiguous sequence of elements within an array. `arr[left...right]` denotes the subarray that contains the elements of `nums` between indices `left` and `right` (**inclusive**).

**Example 1:**
    
    
    **Input:** nums1 = [60,60,60], nums2 = [10,90,10]
    **Output:** 210
    **Explanation:** Choosing left = 1 and right = 1, we have nums1 = [60,_**90**_ ,60] and nums2 = [10,_**60**_ ,10].
    The score is max(sum(nums1), sum(nums2)) = max(210, 80) = 210.

**Example 2:**
    
    
    **Input:** nums1 = [20,40,20,70,30], nums2 = [50,20,50,40,20]
    **Output:** 220
    **Explanation:** Choosing left = 3, right = 4, we have nums1 = [20,40,20,_**40,20**_] and nums2 = [50,20,50,_**70,30**_].
    The score is max(sum(nums1), sum(nums2)) = max(140, 220) = 220.
    

**Example 3:**
    
    
    **Input:** nums1 = [7,11,13], nums2 = [1,1,1]
    **Output:** 31
    **Explanation:** We choose not to swap any subarray.
    The score is max(sum(nums1), sum(nums2)) = max(31, 3) = 31.
    

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `1 <= n <= 10^5`
  * `1 <= nums1[i], nums2[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2321_MaximumScoreOfSplicedArray_test.py`](../../../../../../test/python/dp/lc_2321_maximum_score_of_spliced_array/Solution2321_MaximumScoreOfSplicedArray_test.py)

### 🐍 Python 1: Maximum Score After Subarray Swap (Kadane Optimization) — [`Solution2321_MaximumScoreOfSplicedArray.py`](./Solution2321_MaximumScoreOfSplicedArray.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are allowed to swap exactly one contiguous subarray between nums1 and nums2 to maximize the final sum of either array.

Instead of physically trying all subarrays (which would be too slow), we think in terms of net gain:

- If we swap index i, the gain for nums1 is:

- Similarly, the gain for nums2 is:

Then swapping a subarray [l…r] increases the sum of nums1 by:

So the problem reduces to:

Find the maximum subarray sum in the gain array.

**This is exactly Kadane’s Algorithm.**

---

We do this for both directions:

- Swap into nums1

- Swap into nums2

Then return the maximum possible result.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Compute the base answer without swapping:

2. Traverse both arrays simultaneously.

3. Maintain two running gains:

    - gain1 → running gain if swapping into nums1

    - gain2 → running gain if swapping into nums2

4. Use Kadane’s idea:

   - Add current gain

   - Update maximum gain seen so far

    - Reset running gain to 0 if it becomes negative

5. Add the best gain to original sums:

6. Return the maximum among all possibilities.
**Complexity**

- Time complexity: O(n)
  - Single pass through arrays.

  - Each element processed once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
    - Only a few variables used.

    - No extra arrays created.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-score-of-spliced-array/solutions/7573713/)_

```python
class Solution2321_MaximumScoreOfSplicedArray:
    def maximumsSplicedArray(self, nums1: List[int], nums2: List[int]) -> int:


        res = max(sum(nums1), sum(nums2))

        gain1 = gain2 = 0
        max1 = max2 = 0

        for num1, num2 in zip(nums1, nums2):

            gain1 += num2 - num1
            gain2 += num1 - num2

            max1 = max(max1, gain1)
            max2 = max(max2, gain2)

            if gain1 < 0:
                gain1 = 0

            if gain2 < 0:
                gain2 = 0

        res = max(res, sum(nums1) + max1)
        res = max(res, sum(nums2) + max2)

        return res
```

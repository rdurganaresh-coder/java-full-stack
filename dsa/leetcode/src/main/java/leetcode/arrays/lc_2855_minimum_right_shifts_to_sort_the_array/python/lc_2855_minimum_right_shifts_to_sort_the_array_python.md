[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2855 — Minimum Right Shifts to Sort the Array (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of length `n` containing **distinct** positive integers. Return _the**minimum** number of **right shifts** required to sort _`nums` _and_`-1` _if this is not possible._

A **right shift** is defined as shifting the element at index `i` to index `(i + 1) % n`, for all indices.

**Example 1:**
    
    
    **Input:** nums = [3,4,5,1,2]
    **Output:** 2
    **Explanation:** 
    After the first right shift, nums = [2,3,4,5,1].
    After the second right shift, nums = [1,2,3,4,5].
    Now nums is sorted; therefore the answer is 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,3,5]
    **Output:** 0
    **Explanation:** nums is already sorted therefore, the answer is 0.

**Example 3:**
    
    
    **Input:** nums = [2,1,4]
    **Output:** -1
    **Explanation:** It's impossible to sort the array using right shifts.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`
  * `nums` contains distinct integers.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2855_MinimumRightShiftsToSortTheArray_test.py`](../../../../../../test/python/arrays/lc_2855_minimum_right_shifts_to_sort_the_array/Solution2855_MinimumRightShiftsToSortTheArray_test.py)

### 🐍 Python 1: Python 3 || 6 lines,  slice once & check   ||   T/S: 99% / 99% — [`Solution2855_MinimumRightShiftsToSortTheArray.py`](./Solution2855_MinimumRightShiftsToSortTheArray.py)

#### 📝 Explanation

[https://leetcode.com/problems/minimum-right-shifts-to-sort-the-array/submissions/1623047111/](https://leetcode.com/problems/minimum-right-shifts-to-sort-the-array/submissions/1623047111/)

I could be wrong, but I think that time complexity is *O*(*N*log*N*) and space complexity is *O*(*N*), in which *N* ~ `len(nums)`.

(Two thoughts:
(1) TC could in practice be better than *O*(*N*log*N*) because for a number of testcases, the sum of the slices will be sorted already; and
(b) the only data structure is the sum of the slices, which then immediately overwrites 'nums`, so an argument could be made for SC being closer to *O*(1))

_Explanation source: [original post](https://leetcode.com/problems/minimum-right-shifts-to-sort-the-array/solutions/4052829/)_

```python
class Solution2855_MinimumRightShiftsToSortTheArray:
    def minimumRightShifts(self, nums: List[int]) -> int:

        n = len(nums)

        for i in range(1, n):
            if nums[i] < nums[i-1]:

                    nums = nums[i:]+nums[:i]
                    return n-i if nums == sorted(nums) else -1

        return 0
```

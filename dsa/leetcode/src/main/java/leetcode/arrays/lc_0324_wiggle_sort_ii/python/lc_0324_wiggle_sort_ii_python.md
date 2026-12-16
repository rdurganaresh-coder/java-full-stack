[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #324 — Wiggle Sort II (Python)

## 📖 Problem Statement

Given an integer array `nums`, reorder it such that `nums[0] < nums[1] > nums[2] < nums[3]...`.

You may assume the input array always has a valid answer.

**Example 1:**
    
    
    **Input:** nums = [1,5,1,1,6,4]
    **Output:** [1,6,1,5,1,4]
    **Explanation:** [1,4,1,5,1,6] is also accepted.
    

**Example 2:**
    
    
    **Input:** nums = [1,3,2,2,3,1]
    **Output:** [2,3,1,3,1,2]
    

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `0 <= nums[i] <= 5000`
  * It is guaranteed that there will be an answer for the given input `nums`.



**Follow Up:** Can you do it in `O(n)` time and/or **in-place** with `O(1)` extra space?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0324_WiggleSortIi_test.py`](../../../../../../test/python/arrays/lc_0324_wiggle_sort_ii/Solution0324_WiggleSortIi_test.py)

### 🐍 Python 1: 🔥BEATS 💯 % 🎯 |✨SUPER EASY FOR BEGINNERS 👏 — [`Solution0324_WiggleSortIi.py`](./Solution0324_WiggleSortIi.py)

```python
class Solution0324_WiggleSortIi:
    def wiggleSort(self, nums: List[int]) -> None:

        nums.sort()
        mid = (len(nums)-1) // 2
        # print(nums[::2], nums[1::2], nums[mid::-1], nums[:mid:-1])
        nums[::2], nums[1::2] = nums[mid::-1], nums[:mid:-1]
```

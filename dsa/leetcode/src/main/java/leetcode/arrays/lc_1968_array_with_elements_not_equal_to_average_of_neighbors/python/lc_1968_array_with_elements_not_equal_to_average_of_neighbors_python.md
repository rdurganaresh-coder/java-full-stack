[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1968 — Array With Elements Not Equal to Average of Neighbors (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of **distinct** integers. You want to rearrange the elements in the array such that every element in the rearranged array is **not** equal to the **average** of its neighbors.

More formally, the rearranged array should have the property such that for every `i` in the range `1 <= i < nums.length - 1`, `(nums[i-1] + nums[i+1]) / 2` is **not** equal to `nums[i]`.

Return _**any** rearrangement of _`nums` _that meets the requirements_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** [1,2,4,5,3]
    **Explanation:**
    When i=1, nums[i] = 2, and the average of its neighbors is (1+4) / 2 = 2.5.
    When i=2, nums[i] = 4, and the average of its neighbors is (2+5) / 2 = 3.5.
    When i=3, nums[i] = 5, and the average of its neighbors is (4+3) / 2 = 3.5.
    

**Example 2:**
    
    
    **Input:** nums = [6,2,0,9,7]
    **Output:** [9,7,6,2,0]
    **Explanation:**
    When i=1, nums[i] = 7, and the average of its neighbors is (9+6) / 2 = 7.5.
    When i=2, nums[i] = 6, and the average of its neighbors is (7+2) / 2 = 4.5.
    When i=3, nums[i] = 2, and the average of its neighbors is (6+0) / 2 = 3.
    Note that the original array [6,2,0,9,7] also satisfies the conditions.

**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_test.py`](../../../../../../test/python/arrays/lc_1968_array_with_elements_not_equal_to_average_of_neighbors/Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors.py`](./Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors.py)

```python
class Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors:
    # Solution 1: Sort and fill
    # Intuition:
    # Ensure the below pattern (no Avg number can form at nums[i]:
    # nums[i-1] < nums[i] > nums[i+1]

    # Input: nums = [6,2,0,9,7]
    # Sorted nums = [0,2,6,7,9]
    # 1st Filled arr = [0,_,2,_,6]
    # 2nd Filled arr = [0,7,2,9,6]

    def rearrangeArray(self, nums: List[int]) -> List[int]:
        nums.sort()

        i, j, n = 0, 0, len(nums)
        ans = [0]*n

        while i < n and j < n:
            ans[i] = nums[j]
            i = i + 2
            j = j + 1

        i = 1
        while i < n and j < n:
            ans[i] = nums[j]
            i = i + 2
            j = j + 1

        return ans
```

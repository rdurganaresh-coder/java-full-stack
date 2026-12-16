[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1509 — Minimum Difference Between Largest and Smallest Value in Three Moves (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

In one move, you can choose one element of `nums` and change it to **any value**.

Return _the minimum difference between the largest and smallest value of`nums` **after performing at most three moves**_.

**Example 1:**
    
    
    **Input:** nums = [5,3,2,4]
    **Output:** 0
    **Explanation:** We can make at most 3 moves.
    In the first move, change 2 to 3. nums becomes [5,3,3,4].
    In the second move, change 4 to 3. nums becomes [5,3,3,3].
    In the third move, change 5 to 3. nums becomes [3,3,3,3].
    After performing 3 moves, the difference between the minimum and maximum is 3 - 3 = 0.
    

**Example 2:**
    
    
    **Input:** nums = [1,5,0,10,14]
    **Output:** 1
    **Explanation:** We can make at most 3 moves.
    In the first move, change 5 to 0. nums becomes [1,0,0,10,14].
    In the second move, change 10 to 0. nums becomes [1,0,0,0,14].
    In the third move, change 14 to 1. nums becomes [1,0,0,0,1].
    After performing 3 moves, the difference between the minimum and maximum is 1 - 0 = 1.
    It can be shown that there is no way to make the difference 0 in 3 moves.

**Example 3:**
    
    
    **Input:** nums = [3,100,20]
    **Output:** 0
    **Explanation:** We can make at most 3 moves.
    In the first move, change 100 to 7. nums becomes [3,7,20].
    In the second move, change 20 to 7. nums becomes [3,7,7].
    In the third move, change 3 to 7. nums becomes [7,7,7].
    After performing 3 moves, the difference between the minimum and maximum is 7 - 7 = 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1_test.py`](../../../../../../test/python/arrays/lc_1509_minimum_difference_between_largest_and_smallest_value_in_three/Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1_test.py) · [`Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach2_test.py`](../../../../../../test/python/arrays/lc_1509_minimum_difference_between_largest_and_smallest_value_in_three/Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1.py`](./Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1.py)

```python
class Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1:
    def minDifference(self, nums: List[int]) -> int:
        nums_size = len(nums)

        # If the array has 4 or fewer elements, return 0
        if nums_size <= 4:
            return 0

        nums.sort()

        min_diff = float("inf")

        # Four scenarios to compute the minimum difference
        for left in range(4):
            right = nums_size - 4 + left
            min_diff = min(min_diff, nums[right] - nums[left])

        return min_diff
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach2.py`](./Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach2.py)

```python
class Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach2:
    def minDifference(self, nums: List[int]) -> int:
        nums_size = len(nums)
        if nums_size <= 4:
            return 0

        # Find the four smallest elements
        smallest_four = sorted(heapq.nsmallest(4, nums))

        # Find the four largest elements
        largest_four = sorted(heapq.nlargest(4, nums))

        min_diff = float("inf")
        # Four scenarios to compute the minimum difference
        for i in range(4):
            min_diff = min(min_diff, largest_four[i] - smallest_four[i])

        return min_diff
```

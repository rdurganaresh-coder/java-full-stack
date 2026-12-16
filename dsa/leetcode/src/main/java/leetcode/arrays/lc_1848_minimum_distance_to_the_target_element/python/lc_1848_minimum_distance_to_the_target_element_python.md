[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1848 — Minimum Distance to the Target Element (Python)

## 📖 Problem Statement

Given an integer array `nums` **(0-indexed)** and two integers `target` and `start`, find an index `i` such that `nums[i] == target` and `abs(i - start)` is **minimized**. Note that `abs(x)` is the absolute value of `x`.

Return `abs(i - start)`.

It is **guaranteed** that `target` exists in `nums`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5], target = 5, start = 3
    **Output:** 1
    **Explanation:** nums[4] = 5 is the only value equal to target, so the answer is abs(4 - 3) = 1.
    

**Example 2:**
    
    
    **Input:** nums = [1], target = 1, start = 0
    **Output:** 0
    **Explanation:** nums[0] = 1 is the only value equal to target, so the answer is abs(0 - 0) = 0.
    

**Example 3:**
    
    
    **Input:** nums = [1,1,1,1,1,1,1,1,1,1], target = 1, start = 0
    **Output:** 0
    **Explanation:** Every value of nums is 1, but nums[0] minimizes abs(i - start), which is abs(0 - 0) = 0.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 10^4`
  * `0 <= start < nums.length`
  * `target` is in `nums`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1848_MinimumDistanceToTheTargetElement_Approach1_test.py`](../../../../../../test/python/arrays/lc_1848_minimum_distance_to_the_target_element/Solution1848_MinimumDistanceToTheTargetElement_Approach1_test.py) · [`Solution1848_MinimumDistanceToTheTargetElement_Approach2_test.py`](../../../../../../test/python/arrays/lc_1848_minimum_distance_to_the_target_element/Solution1848_MinimumDistanceToTheTargetElement_Approach2_test.py) · [`Solution1848_MinimumDistanceToTheTargetElement_Approach3_test.py`](../../../../../../test/python/arrays/lc_1848_minimum_distance_to_the_target_element/Solution1848_MinimumDistanceToTheTargetElement_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1848_MinimumDistanceToTheTargetElement_Approach1.py`](./Solution1848_MinimumDistanceToTheTargetElement_Approach1.py)

```python
class Solution1848_MinimumDistanceToTheTargetElement_Approach1:
    def getMinDistance(self, nums: List[int], target: int, start: int) -> int:
        res = len(nums)
        for i, num in enumerate(nums):
            if num == target:
                res = min(res, abs(i - start))
        return res
```

### 🐍 Python 2: two different approaches | video solution available — [`Solution1848_MinimumDistanceToTheTargetElement_Approach2.py`](./Solution1848_MinimumDistanceToTheTargetElement_Approach2.py)

#### 📝 Explanation

**Intuition**

***Approach 1: Scan whole array***
**Approach 2: move outward from start**

_Explanation source: [original post](https://leetcode.com/problems/minimum-distance-to-the-target-element/solutions/7884482/)_

```python
class Solution1848_MinimumDistanceToTheTargetElement_Approach2:
    def getMinDistance(self, nums: list[int], target: int, start: int) -> int:

        result = len(nums)

        for i in range(len(nums)):
            if nums[i] == target:
                result = min(result, abs(i - start))

        return result
```

### 🐍 Python 3: Simple Traverse | Beats 100% — [`Solution1848_MinimumDistanceToTheTargetElement_Approach3.py`](./Solution1848_MinimumDistanceToTheTargetElement_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Think of this problem like standing on a street (the array) at a specific house number (**start**). You are looking for a specific shop (**target**). To find the closest one, you could walk in both directions—left and right—until you hit the target.

The distance is simply how many "houses" away the shop is from your starting point. Since we want the minimum distance, we simply check every occurrence of the target in the array, calculate its distance from our starting position using $|i - start|$, and keep track of the smallest value found.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-distance-to-the-target-element/solutions/7886540/)_

```python
class Solution1848_MinimumDistanceToTheTargetElement_Approach3:
    def getMinDistance(self, nums: list[int], target: int, start: int) -> int:
        mindist = float('inf')
        for i, num in enumerate(nums):
            if num == target:
                mindist = min(mindist, abs(i - start))
        return mindist
```

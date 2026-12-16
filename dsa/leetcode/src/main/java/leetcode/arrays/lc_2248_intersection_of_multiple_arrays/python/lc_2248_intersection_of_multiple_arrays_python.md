[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2248 — Intersection of Multiple Arrays (Python)

## 📖 Problem Statement

Given a 2D integer array `nums` where `nums[i]` is a non-empty array of **distinct** positive integers, return _the list of integers that are present in**each array** of_ `nums` _sorted in**ascending order**_. 

**Example 1:**
    
    
    **Input:** nums = [[_**3**_ ,1,2,_**4**_ ,5],[1,2,_**3**_ ,_**4**_],[_**3**_ ,_**4**_ ,5,6]]
    **Output:** [3,4]
    **Explanation:** 
    The only integers present in each of nums[0] = [_**3**_ ,1,2,_**4**_ ,5], nums[1] = [1,2,_**3**_ ,_**4**_], and nums[2] = [_**3**_ ,_**4**_ ,5,6] are 3 and 4, so we return [3,4].

**Example 2:**
    
    
    **Input:** nums = [[1,2,3],[4,5,6]]
    **Output:** []
    **Explanation:** 
    There does not exist any integer present both in nums[0] and nums[1], so we return an empty list [].
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= sum(nums[i].length) <= 1000`
  * `1 <= nums[i][j] <= 1000`
  * All the values of `nums[i]` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2248_IntersectionOfMultipleArrays_test.py`](../../../../../../test/python/arrays/lc_2248_intersection_of_multiple_arrays/Solution2248_IntersectionOfMultipleArrays_test.py)

### 🐍 Python 1: Python Elegant & Short | 1-Line — [`Solution2248_IntersectionOfMultipleArrays.py`](./Solution2248_IntersectionOfMultipleArrays.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n*m)$$
- Space complexity: $$O(m)$$

_Explanation source: [original post](https://leetcode.com/problems/intersection-of-multiple-arrays/solutions/6390433/)_

```python
from functools import reduce
from operator import and_


class Solution2248_IntersectionOfMultipleArrays:
    def intersection(self, arrays: list[list[int]]) -> list[int]:
        return sorted(reduce(and_, map(set, arrays)))
```

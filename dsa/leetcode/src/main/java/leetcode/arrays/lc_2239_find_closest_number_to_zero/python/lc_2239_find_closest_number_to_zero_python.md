[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2239 — Find Closest Number to Zero (Python)

## 📖 Problem Statement

Given an integer array `nums` of size `n`, return _the number with the value**closest** to _`0` _in_`nums`. If there are multiple answers, return _the number with the**largest** value_.

**Example 1:**
    
    
    **Input:** nums = [-4,-2,1,4,8]
    **Output:** 1
    **Explanation:**
    The distance from -4 to 0 is |-4| = 4.
    The distance from -2 to 0 is |-2| = 2.
    The distance from 1 to 0 is |1| = 1.
    The distance from 4 to 0 is |4| = 4.
    The distance from 8 to 0 is |8| = 8.
    Thus, the closest number to 0 in the array is 1.
    

**Example 2:**
    
    
    **Input:** nums = [2,-1,1]
    **Output:** 1
    **Explanation:** 1 and -1 are both the closest numbers to 0, so 1 being larger is returned.
    

**Constraints:**

  * `1 <= n <= 1000`
  * `-10^5 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2239_FindClosestNumberToZero_Approach1_test.py`](../../../../../../test/python/arrays/lc_2239_find_closest_number_to_zero/Solution2239_FindClosestNumberToZero_Approach1_test.py) · [`Solution2239_FindClosestNumberToZero_Approach2_test.py`](../../../../../../test/python/arrays/lc_2239_find_closest_number_to_zero/Solution2239_FindClosestNumberToZero_Approach2_test.py)

### 🐍 Python 1: 2239. Find Closest Number to Zero, Time complexity: O(N), Space complexity: O(1) — [`Solution2239_FindClosestNumberToZero_Approach1.py`](./Solution2239_FindClosestNumberToZero_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-closest-number-to-zero/solutions/6169128/)_

```python
class Solution2239_FindClosestNumberToZero_Approach1:
    def findClosestNumber(self, nums):
        len_nums = len(nums)

        min_dist_to_zero = None
        closest_to_zero_num = None

        i = 0
        while (i < len_nums):
            num = nums[i]

            if (min_dist_to_zero is None or abs(num-0) <= min_dist_to_zero):
                closest_to_zero_num = max(num, closest_to_zero_num) if min_dist_to_zero == abs(num-0) else num
                min_dist_to_zero = abs(num-0)

            i += 1

        return closest_to_zero_num
```

### 🐍 Python 2: Optimal Solution Just 4 Lines  T.C  O(N) & S.C O(1)  — [`Solution2239_FindClosestNumberToZero_Approach2.py`](./Solution2239_FindClosestNumberToZero_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-closest-number-to-zero/solutions/6895949/)_

```python
class Solution2239_FindClosestNumberToZero_Approach2:
    def findClosestNumber(self, nums: List[int]) -> int:
        ans=float('inf')
        for num in nums:
            ans=min(abs(num),ans) 
        return ans if ans in nums else -ans
```

[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1995 — Count Special Quadruplets (Python)

## 📖 Problem Statement

Given a **0-indexed** integer array `nums`, return _the number of**distinct** quadruplets_ `(a, b, c, d)` _such that:_

  * `nums[a] + nums[b] + nums[c] == nums[d]`, and
  * `a < b < c < d`



**Example 1:**
    
    
    **Input:** nums = [1,2,3,6]
    **Output:** 1
    **Explanation:** The only quadruplet that satisfies the requirement is (0, 1, 2, 3) because 1 + 2 + 3 == 6.
    

**Example 2:**
    
    
    **Input:** nums = [3,3,6,4,5]
    **Output:** 0
    **Explanation:** There are no such quadruplets in [3,3,6,4,5].
    

**Example 3:**
    
    
    **Input:** nums = [1,1,1,3,5]
    **Output:** 4
    **Explanation:** The 4 quadruplets that satisfy the requirement are:
    - (0, 1, 2, 3): 1 + 1 + 1 == 3
    - (0, 1, 3, 4): 1 + 1 + 3 == 5
    - (0, 2, 3, 4): 1 + 1 + 3 == 5
    - (1, 2, 3, 4): 1 + 1 + 3 == 5
    

**Constraints:**

  * `4 <= nums.length <= 50`
  * `1 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1995_CountSpecialQuadruplets_test.py`](../../../../../../test/python/arrays/lc_1995_count_special_quadruplets/Solution1995_CountSpecialQuadruplets_test.py)

### 🐍 Python 1: Most easiest solution using hashmap(dictionary) — [`Solution1995_CountSpecialQuadruplets.py`](./Solution1995_CountSpecialQuadruplets.py)

#### 📝 Explanation

**Complexity**

- Time complexity:O(N*n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-special-quadruplets/solutions/6206363/)_

```python
class Solution1995_CountSpecialQuadruplets:
    def countQuadruplets(self, nums: List[int]) -> int:
        count = 0
        numbers = {}
        for i in range(len(nums) - 1):
            for j in range(i + 1, len(nums)):
                s = nums[j] + nums[i]
                if s not in numbers:
                    numbers[s] = []
                numbers[s].append(j)

        for i in range(2, len(nums) - 1):
            for j in range(i + 1, len(nums)):
                target = nums[j] - nums[i]
                if target in numbers:
                    for idx in numbers[target]:
                        if idx < i:
                            count += 1
        return count
```

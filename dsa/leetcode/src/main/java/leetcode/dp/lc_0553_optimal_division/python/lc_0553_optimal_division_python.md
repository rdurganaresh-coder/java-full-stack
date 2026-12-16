[← Back to Dynamic Programming](../../README.md)

# 🧩 #553 — Optimal Division (Python)

## 📖 Problem Statement

You are given an integer array `nums`. The adjacent integers in `nums` will perform the float division.

  * For example, for `nums = [2,3,4]`, we will evaluate the expression `"2/3/4"`.



However, you can add any number of parenthesis at any position to change the priority of operations. You want to add these parentheses such the value of the expression after the evaluation is maximum.

Return _the corresponding expression that has the maximum value in string format_.

**Note:** your expression should not contain redundant parenthesis.

**Example 1:**
    
    
    **Input:** nums = [1000,100,10,2]
    **Output:** "1000/(100/10/2)"
    **Explanation:** 1000/(100/10/2) = 1000/((100/10)/2) = 200
    However, the bold parenthesis in "1000/(**(** 100/10**)** /2)" are redundant since they do not influence the operation priority.
    So you should return "1000/(100/10/2)".
    Other cases:
    1000/(100/10)/2 = 50
    1000/(100/(10/2)) = 50
    1000/100/10/2 = 0.5
    1000/100/(10/2) = 2
    

**Example 2:**
    
    
    **Input:** nums = [2,3,4]
    **Output:** "2/(3/4)"
    **Explanation:** (2/(3/4)) = 8/3 = 2.667
    It can be shown that after trying all possibilities, we cannot get an expression with evaluation greater than 2.667
    

**Constraints:**

  * `1 <= nums.length <= 10`
  * `2 <= nums[i] <= 1000`
  * There is only one optimal division for the given input.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0553_OptimalDivision_test.py`](../../../../../../test/python/dp/lc_0553_optimal_division/Solution0553_OptimalDivision_test.py)

### 🐍 Python 1: Optimal Division — Greedy Expression Construction & Mathematical Optimization. — [`Solution0553_OptimalDivision.py`](./Solution0553_OptimalDivision.py)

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

_Explanation source: [original post](https://leetcode.com/problems/optimal-division/solutions/8101633/)_

```python
class Solution0553_OptimalDivision:
    def optimalDivision(self, nums: List[int]) -> str:
        n = len(nums)
        if n == 1:
            return str(nums[0])
        elif n == 2:
            return f"{nums[0]}/{nums[1]}"
        else:
            return f"{nums[0]}/({'/'.join(map(str, nums[1:]))})"
```

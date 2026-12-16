[← Back to Dynamic Programming](../../README.md)

# 🧩 #2708 — Maximum Strength of a Group (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` representing the score of students in an exam. The teacher would like to form one **non-empty** group of students with maximal **strength** , where the strength of a group of students of indices `i_0`, `i_1`, `i_2`, ... , `i_k` is defined as `nums[i_0] * nums[i_1] * nums[i_2] * ... * nums[i_k​]`.

Return _the maximum strength of a group the teacher can create_.

**Example 1:**
    
    
    **Input:** nums = [3,-1,-5,2,5,-9]
    **Output:** 1350
    **Explanation:** One way to form a group of maximal strength is to group the students at indices [0,2,3,4,5]. Their strength is 3 * (-5) * 2 * 5 * (-9) = 1350, which we can show is optimal.
    

**Example 2:**
    
    
    **Input:** nums = [-4,-5,-4]
    **Output:** 20
    **Explanation:** Group the students at indices [0, 1] . Then, we’ll have a resulting strength of 20. We cannot achieve greater strength.
    

**Constraints:**

  * `1 <= nums.length <= 13`
  * `-9 <= nums[i] <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2708_MaximumStrengthOfAGroup_test.py`](../../../../../../test/python/dp/lc_2708_maximum_strength_of_a_group/Solution2708_MaximumStrengthOfAGroup_test.py)

### 🐍 Python 1: Easy solution Python — [`Solution2708_MaximumStrengthOfAGroup.py`](./Solution2708_MaximumStrengthOfAGroup.py)

#### 📝 Explanation

**Intuition**

Easy solution NlogN

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(nlogn)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-strength-of-a-group/solutions/7033813/)_

```python
class Solution2708_MaximumStrengthOfAGroup:
    def maxStrength(self, nums: List[int]) -> int:
        total = 1
        positive = [num for num in nums if num > 0]
        negative = [num for num in nums if num < 0]
        if len(negative) % 2 != 0:
            negative.sort()
            negative.pop()
        if not positive and not negative:
            return max(nums)
        for num in positive:
            total *= num
        for num in negative:
            total *= num
        return total
```

[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1365 — How Many Numbers Are Smaller Than the Current Number (Python)

## 📖 Problem Statement

Given the array `nums`, for each `nums[i]` find out how many numbers in the array are smaller than it. That is, for each `nums[i]` you have to count the number of valid `j's` such that `j != i` **and** `nums[j] < nums[i]`.

Return the answer in an array.

**Example 1:**
    
    
    **Input:** nums = [8,1,2,2,3]
    **Output:** [4,0,1,1,3]
    **Explanation:** 
    For nums[0]=8 there exist four smaller numbers than it (1, 2, 2 and 3). 
    For nums[1]=1 does not exist any smaller number than it.
    For nums[2]=2 there exist one smaller number than it (1). 
    For nums[3]=2 there exist one smaller number than it (1). 
    For nums[4]=3 there exist three smaller numbers than it (1, 2 and 2).
    

**Example 2:**
    
    
    **Input:** nums = [6,5,4,8]
    **Output:** [2,1,0,3]
    

**Example 3:**
    
    
    **Input:** nums = [7,7,7,7]
    **Output:** [0,0,0,0]
    

**Constraints:**

  * `2 <= nums.length <= 500`
  * `0 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_test.py`](../../../../../../test/python/arrays/lc_1365_how_many_numbers_are_smaller_than_the_current_number/Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_test.py)

### 🐍 Python 1: The Worst Solution (Beats Nobody) — [`Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber.py`](./Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber.py)

#### 📝 Explanation

<!-- # Intuition -->

<!-- Describe your first thoughts on how to solve this problem. -->

<!-- # Approach -->
<!-- Describe your approach to solving the problem. -->
<!--
**Complexity**

- Time complexity: -->
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

<!-- - Space complexity: -->
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

_Explanation source: [original post](https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/solutions/6416577/)_

```python
class Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber:
    def smallerNumbersThanCurrent(self, nums: List[int]) -> List[int]:

        res = []
        i = j = 0
        n = len(nums)
        count = 0
        while j < n:

            if i < n and nums[j] > nums[i]:
                count+=1
                i+=1
            elif i < n and nums[j] <= nums[i]:
                i+=1
            elif i == n:
                res.append(count)
                count = 0
                i = 0
                j +=1
        return res
```

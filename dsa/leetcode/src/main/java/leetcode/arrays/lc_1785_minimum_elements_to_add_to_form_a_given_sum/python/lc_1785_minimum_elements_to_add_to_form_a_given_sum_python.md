[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1785 — Minimum Elements to Add to Form a Given Sum (Python)

## 📖 Problem Statement

You are given an integer array `nums` and two integers `limit` and `goal`. The array `nums` has an interesting property that `abs(nums[i]) <= limit`.

Return _the minimum number of elements you need to add to make the sum of the array equal to_`goal`. The array must maintain its property that `abs(nums[i]) <= limit`.

Note that `abs(x)` equals `x` if `x >= 0`, and `-x` otherwise.

**Example 1:**
    
    
    **Input:** nums = [1,-1,1], limit = 3, goal = -4
    **Output:** 2
    **Explanation:** You can add -2 and -3, then the sum of the array will be 1 - 1 + 1 - 2 - 3 = -4.
    

**Example 2:**
    
    
    **Input:** nums = [1,-10,9,1], limit = 100, goal = 0
    **Output:** 1
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= limit <= 10^6`
  * `-limit <= nums[i] <= limit`
  * `-10^9 <= goal <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1785_MinimumElementsToAddToFormAGivenSum_test.py`](../../../../../../test/python/arrays/lc_1785_minimum_elements_to_add_to_form_a_given_sum/Solution1785_MinimumElementsToAddToFormAGivenSum_test.py)

### 🐍 Python 1: One liner code with easy explanation 💡📄😌 — [`Solution1785_MinimumElementsToAddToFormAGivenSum.py`](./Solution1785_MinimumElementsToAddToFormAGivenSum.py)

#### 📝 Explanation

**Intuition**

We are given a goal and curent nums. We want the sum of nums to be equal to goal after adding 'x' elements to it.

Say diff = currentSum - goal

Now we need to add 'x' elements to nums to account for the diff.

In order to minimize the number of elements, we should maximize each of the element's value. So assuming each element is equal to limit,

we have x * limit = diff
x = diff / limit

To account for cases like, diff = 5 and limit = 3,
x = 5 / 3 = 1.67,
we need to add 2 and 3 to get 5,
Note that we need to ceil the value of x in these cases.

**Approach**

Calculate the difference requried to make sum equal to goal.
diff = abs(sum - goal)
We abs it as we are interested in the amount and not it's sign.

Then x = ceil(diff / limit)
x is our answer.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-elements-to-add-to-form-a-given-sum/solutions/6730656/)_

```python
class Solution1785_MinimumElementsToAddToFormAGivenSum:
    def minElements(self, nums: List[int], limit: int, goal: int) -> int:
        return math.ceil(abs(sum(nums) - goal) / limit)
```

[← Back to Dynamic Programming](../../README.md)

# 🧩 #2289 — Steps to Make Array Non-decreasing (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. In one step, **remove** all elements `nums[i]` where `nums[i - 1] > nums[i]` for all `0 < i < nums.length`.

Return _the number of steps performed until_`nums` _becomes a**non-decreasing** array_.

**Example 1:**
    
    
    **Input:** nums = [5,3,4,4,7,3,6,11,8,5,11]
    **Output:** 3
    **Explanation:** The following are the steps performed:
    - Step 1: [5,**_3_** ,4,4,7,_**3**_ ,6,11,_**8**_ ,_**5**_ ,11] becomes [5,4,4,7,6,11,11]
    - Step 2: [5,_**4**_ ,4,7,_**6**_ ,11,11] becomes [5,4,7,11,11]
    - Step 3: [5,_**4**_ ,7,11,11] becomes [5,7,11,11]
    [5,7,11,11] is a non-decreasing array. Therefore, we return 3.
    

**Example 2:**
    
    
    **Input:** nums = [4,5,7,7,13]
    **Output:** 0
    **Explanation:** nums is already a non-decreasing array. Therefore, we return 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2289_StepsToMakeArrayNonDecreasing_test.py`](../../../../../../test/python/dp/lc_2289_steps_to_make_array_non_decreasing/Solution2289_StepsToMakeArrayNonDecreasing_test.py)

### 🐍 Python 1: Easy to follow Solution!!! — [`Solution2289_StepsToMakeArrayNonDecreasing.py`](./Solution2289_StepsToMakeArrayNonDecreasing.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This problem is about counting how many steps it takes for each element to be "eaten" by a larger element to its left. When an element is smaller than the one immediately before it, it gets removed in one step. But if there are intermediate elements between them, those intermediate elements must be removed first, so the total steps equals the maximum steps among all those intermediate elements plus one. A stack-based DP approach naturally captures this.
**Approach**

<!-- Describe your approach to solving the problem. -->
* Use a stack st to maintain indices of elements that haven't been eaten yet (decreasing order).

* Use dp[i] to store how many steps element i takes to be removed.

* For each element nums[i]:

    * Pop elements from the stack while nums[stack.top()] <= nums[i] (they get eaten by nums[i]).

    * Track the maximum dp value among popped elements.

    * If the stack is not empty after popping, nums[i] will be eaten eventually, so dp[i] = steps + 1.

    * If the stack is empty, nums[i] is never eaten, so dp[i] = 0.

* Push i onto the stack.

* Return max(dp) as the total steps needed.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
* O(n) - because each element is pushed and popped at most once from the stack.
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
* O(n) - because we use a dp array of size n and a stack that can hold up to n indices.

_Explanation source: [original post](https://leetcode.com/problems/steps-to-make-array-non-decreasing/solutions/8351687/)_

```python
class Solution2289_StepsToMakeArrayNonDecreasing:
    def totalSteps(self, nums: List[int]) -> int:
        n = len(nums)
        dp = [0]*n
        st = []
        for i in range(n):
            steps = 0
            while st and nums[st[-1]] <= nums[i]:
                steps = max(steps, dp[st.pop()])
            if st:
                dp[i] = steps + 1
            else:
                dp[i] = 0
            st.append(i)
        return max(dp)
```

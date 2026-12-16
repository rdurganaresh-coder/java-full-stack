[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2059 — Minimum Operations to Convert Number (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` containing **distinct** numbers, an integer `start`, and an integer `goal`. There is an integer `x` that is initially set to `start`, and you want to perform operations on `x` such that it is converted to `goal`. You can perform the following operation repeatedly on the number `x`:

If `0 <= x <= 1000`, then for any index `i` in the array (`0 <= i < nums.length`), you can set `x` to any of the following:

  * `x + nums[i]`
  * `x - nums[i]`
  * `x ^ nums[i]` (bitwise-XOR)



Note that you can use each `nums[i]` any number of times in any order. Operations that set `x` to be out of the range `0 <= x <= 1000` are valid, but no more operations can be done afterward.

Return _the**minimum** number of operations needed to convert _`x = start` _into_`goal` _, and_`-1` _if it is not possible_.

**Example 1:**
    
    
    **Input:** nums = [2,4,12], start = 2, goal = 12
    **Output:** 2
    **Explanation:** We can go from 2 → 14 → 12 with the following 2 operations.
    - 2 + 12 = 14
    - 14 - 2 = 12
    

**Example 2:**
    
    
    **Input:** nums = [3,5,7], start = 0, goal = -4
    **Output:** 2
    **Explanation:** We can go from 0 → 3 → -4 with the following 2 operations. 
    - 0 + 3 = 3
    - 3 - 7 = -4
    Note that the last operation sets x out of the range 0 <= x <= 1000, which is valid.
    

**Example 3:**
    
    
    **Input:** nums = [2,8,16], start = 0, goal = 1
    **Output:** -1
    **Explanation:** There is no way to convert 0 into 1.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `-10^9 <= nums[i], goal <= 10^9`
  * `0 <= start <= 1000`
  * `start != goal`
  * All the integers in `nums` are distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2059_MinimumOperationsToConvertNumber_test.py`](../../../../../../test/python/arrays/lc_2059_minimum_operations_to_convert_number/Solution2059_MinimumOperationsToConvertNumber_test.py)

### 🐍 Python 1: BFS — [`Solution2059_MinimumOperationsToConvertNumber.py`](./Solution2059_MinimumOperationsToConvertNumber.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
Since the problem states that $$0 <= x <= 1000$$, we know that this is a small interval, so we can keep track of the minimum amount of operations to reach each number in that interval, and if the goal is reachable.

The queue and DP array take linear memory, and the while loop is quadratic.
**Complexity**

- Time complexity:$$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-convert-number/solutions/6972104/)_

```python
from collections import deque
class Solution2059_MinimumOperationsToConvertNumber:
    def minimumOperations(self, nums: List[int], start: int, goal: int) -> int:
        n = len(nums)
        max_ = 1001
        DP = [-1] * max_       
        DP[start] = 0


        queue = deque([start])


        while queue:
            u = queue.popleft()

            for num in nums:

                results = [u - num, u + num, u ^ num]

                for result in results:
                    if result == goal:
                        return DP[u] + 1
                    elif 0 <= result < max_ and DP[result] == -1:
                        DP[result] = DP[u] + 1
                        queue.append(result)

        return -1
```

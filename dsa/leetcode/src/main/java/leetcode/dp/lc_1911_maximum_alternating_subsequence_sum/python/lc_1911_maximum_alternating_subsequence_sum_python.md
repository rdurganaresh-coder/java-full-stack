[← Back to Dynamic Programming](../../README.md)

# 🧩 #1911 — Maximum Alternating Subsequence Sum (Python)

## 📖 Problem Statement

The **alternating sum** of a **0-indexed** array is defined as the **sum** of the elements at **even** indices **minus** the **sum** of the elements at **odd** indices.

  * For example, the alternating sum of `[4,2,5,3]` is `(4 + 5) - (2 + 3) = 4`.



Given an array `nums`, return _the**maximum alternating sum** of any subsequence of _`nums` _(after**reindexing** the elements of the subsequence)_.




A **subsequence** of an array is a new array generated from the original array by deleting some elements (possibly none) without changing the remaining elements' relative order. For example, `[2,7,4]` is a subsequence of `[4,_2_ ,3,_7_ ,2,1,_4_]` (the underlined elements), while `[2,4,2]` is not.

**Example 1:**
    
    

    **Input:** nums = [_4_ ,_2_ ,_5_ ,3]

    **Output:** 7

    **Explanation:** It is optimal to choose the subsequence [4,2,5] with alternating sum (4 + 5) - 2 = 7.

    

**Example 2:**
    
    

    **Input:** nums = [5,6,7,_8_]

    **Output:** 8

    **Explanation:** It is optimal to choose the subsequence [8] with alternating sum 8.

    

**Example 3:**
    
    

    **Input:** nums = [_6_ ,2,_1_ ,2,4,_5_]

    **Output:** 10

    **Explanation:** It is optimal to choose the subsequence [6,1,5] with alternating sum (6 + 5) - 1 = 10.

    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1911_MaximumAlternatingSubsequenceSum_test.py`](../../../../../../test/python/dp/lc_1911_maximum_alternating_subsequence_sum/Solution1911_MaximumAlternatingSubsequenceSum_test.py)

### 🐍 Python 1: Python 🔥 || Dynamic Programming 🧠 || Memoization 🚀 || Beginner Friendly ⛳️ — [`Solution1911_MaximumAlternatingSubsequenceSum.py`](./Solution1911_MaximumAlternatingSubsequenceSum.py)

#### 📝 Explanation

**Intuition**

The problem asks us to find the maximum alternating sum of a subsequence. An alternating sum means we add the first element, subtract the second, add the third, and so on. Since we are looking for a **subsequence**, we have two choices for every number we encounter: **skip it** or **take it**. The value of the number (whether it's positive or negative) depends on our current "state"—specifically, whether we are on an even index (add) or an odd index (subtract) in our constructed subsequence.

**Approach**

1.  **State Definition:** We use a recursive function `solve(idx, flag)` where:
      * `idx`: The current index in the `nums` array we are considering.
      * `flag`: A boolean where `True` means we are looking for a number to **add** (even position), and `False` means we are looking for a number to **subtract** (odd position).
2.  **Recursive Choices:**
      * **Skip:** We move to the next index without changing the `flag`.
      * **Take:** We add or subtract the current value based on the `flag`, then move to the next index and **flip** the `flag`.
3.  **Memoization:** To avoid re-calculating the same `(idx, flag)` combinations, we use a 2D array `memo` initialized with `-1`. This stores the maximum alternating sum possible starting from that state.
4.  **Base Case:** When `idx` reaches the end of the array, we return `0` because there are no more numbers to process.

**Complexity**

  - Time complexity: $$O(n)$$
    *With memoization, each of the $n \times 2$ states is computed only once.*
  - Space complexity: $$O(n)$$
    *We use a 2D memoization table of size $n \times 2$ and the recursion stack depth can go up to $n$.*

_Explanation source: [original post](https://leetcode.com/problems/maximum-alternating-subsequence-sum/solutions/7929652/)_

```python
class Solution1911_MaximumAlternatingSubsequenceSum:
    def maxAlternatingSum(self, nums: List[int]) -> int:
        n = len(nums)
        # memo[idx][flag] stores the max sum from this point forward
        memo = [[-1] * 2 for _ in range(n+1)]

        def solve(idx, nums, flag):
            # Base case: no more elements to process
            if idx >= n:
                return 0

            # If result already calculated, return it
            if memo[idx][flag] != -1:
                return memo[idx][flag]

            # Option 1: Skip the current number
            skip = solve(idx + 1, nums, flag)

            # Option 2: Take the current number
            val = nums[idx]
            if not flag: # If it's an 'odd' position in subsequence, we subtract
                val = -val

            take = val + solve(idx + 1, nums, not flag)

            # Store the best result between skipping and taking
            ans = max(skip, take)
            memo[idx][flag] = ans

            return ans

        # Start at index 0, looking for a number to ADD (True)
        return solve(0, nums, True)
```

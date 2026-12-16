[← Back to Dynamic Programming](../../README.md)

# 🧩 #2902 — Count of Sub-Multisets With Bounded Sum (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of non-negative integers, and two integers `l` and `r`.

Return _the**count of sub-multisets** within_ `nums` _where the sum of elements in each subset falls within the inclusive range of_ `[l, r]`.

Since the answer may be large, return it modulo `10^9 + 7`.

A **sub-multiset** is an **unordered** collection of elements of the array in which a given value `x` can occur `0, 1, ..., occ[x]` times, where `occ[x]` is the number of occurrences of `x` in the array.

**Note** that:

  * Two **sub-multisets** are the same if sorting both sub-multisets results in identical multisets.
  * The sum of an **empty** multiset is `0`.



**Example 1:**
    
    
    **Input:** nums = [1,2,2,3], l = 6, r = 6
    **Output:** 1
    **Explanation:** The only subset of nums that has a sum of 6 is {1, 2, 3}.
    

**Example 2:**
    
    
    **Input:** nums = [2,1,4,2,7], l = 1, r = 5
    **Output:** 7
    **Explanation:** The subsets of nums that have a sum within the range [1, 5] are {1}, {2}, {4}, {2, 2}, {1, 2}, {1, 4}, and {1, 2, 2}.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,1,3,5,2], l = 3, r = 5
    **Output:** 9
    **Explanation:** The subsets of nums that have a sum within the range [3, 5] are {3}, {5}, {1, 2}, {1, 3}, {2, 2}, {2, 3}, {1, 1, 2}, {1, 1, 3}, and {1, 2, 2}.

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `0 <= nums[i] <= 2 * 10^4`
  * Sum of `nums` does not exceed `2 * 10^4`.
  * `0 <= l <= r <= 2 * 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2902_CountOfSubMultisetsWithBoundedSum_test.py`](../../../../../../test/python/dp/lc_2902_count_of_sub_multisets_with_bounded_sum/Solution2902_CountOfSubMultisetsWithBoundedSum_test.py)

### 🐍 Python 1: DP + Sliding window [EXPLAINED] — [`Solution2902_CountOfSubMultisetsWithBoundedSum.py`](./Solution2902_CountOfSubMultisetsWithBoundedSum.py)

#### 📝 Explanation

**Intuition**

We need to count the number of subsets of a given list of integers that can sum to values between l and r. We also have to handle duplicates in the list and perform efficient calculations using DP.

**Approach**

I used DP where I maintain an array (dp) to keep track of the possible sums, and for each unique value in the list, I update possible sums by sliding a window to efficiently calculate how each number contributes to the total subsets that match the sum condition.

**Complexity**

- Time complexity:
O(n * sum), where n is the number of unique elements in the list and sum is the total sum of all numbers. This is because we loop through the list of numbers and for each value, we update possible sums.

- Space complexity:
O(sum), where sum is the total sum of all numbers because the dp array stores sums up to that total. The space is used to store the count of all subset sums up to sum.

_Explanation source: [original post](https://leetcode.com/problems/count-of-sub-multisets-with-bounded-sum/solutions/6286154/)_

```python
class Solution2902_CountOfSubMultisetsWithBoundedSum:
    def countSubMultisets(self, nums, l, r):
        M = 1_000_000_007
        ma = max(nums)  # maximum element
        total_sum = sum(nums)
        nums.append(0)  # clever handle case of nums having no 0

        # Create the count array
        cnt = [0] * (ma + 1)
        for v in nums:
            cnt[v] += 1

        # Sort and remove duplicates
        nums = sorted(set(nums))

        # Initialize the dp array
        dp = [0] * (total_sum + 1)
        dp[0] = cnt[0]

        for v in nums:
            for j in range(v):  # every modulo j
                cur = 0  # sum of all the appropriate DP values for the window
                p = total_sum - j  # points to left index of sliding window when the window is shifted
                while p >= 0 and (total_sum - j - p) // v <= cnt[v]:
                    cur = (cur + dp[p]) % M
                    p -= v
                for k in range(total_sum - j, -1, -v):
                    cur = (cur - dp[k] + M) % M  # take away, because dp[k] means we didn't use any occurrence of the number
                    dp[k] = (dp[k] + cur) % M
                    if p >= 0:
                        # Include the next DP in the sliding window
                        cur = (cur + dp[p]) % M
                        p -= v

        ans = 0
        for i in range(l, min(r, total_sum) + 1):
            ans = (ans + dp[i]) % M

        return ans
```

[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2815 — Max Pair Sum in an Array (Python)

## 📖 Problem Statement

You are given an integer array `nums`. You have to find the **maximum** sum of a pair of numbers from `nums` such that the **largest digit** in both numbers is equal.

For example, 2373 is made up of three distinct digits: 2, 3, and 7, where 7 is the largest among them.

Return the **maximum** sum or -1 if no such pair exists.

**Example 1:**

**Input:** nums = [112,131,411]

**Output:** -1

**Explanation:**

Each numbers largest digit in order is [2,3,4].

**Example 2:**

**Input:** nums = [2536,1613,3366,162]

**Output:** 5902

**Explanation:**

All the numbers have 6 as their largest digit, so the answer is 2536 + 3366 = 5902.

**Example 3:**

**Input:** nums = [51,71,17,24,42]

**Output:** 88

**Explanation:**

Each number's largest digit in order is [5,7,7,4,4].

So we have only two possible pairs, 71 + 17 = 88 and 24 + 42 = 66.

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2815_MaxPairSumInAnArray_test.py`](../../../../../../test/python/arrays/lc_2815_max_pair_sum_in_an_array/Solution2815_MaxPairSumInAnArray_test.py)

### 🐍 Python 1: Buckets by Largest Digit | C++ Java Python JS — [`Solution2815_MaxPairSumInAnArray.py`](./Solution2815_MaxPairSumInAnArray.py)

#### 📝 Explanation

**Intuition**

**Only numbers with the same largest digit can pair, so split them into ten groups by that digit.** Inside one group every pair is allowed, and the best pair is simply its two largest numbers.

**Approach**

`x` holds ten buckets, one per digit. For each `nums[i]`, the loop peels digits with `b % 10` and `b /= 10`, keeps the largest in `a`, and pushes the number into `x[a]`.

Then each bucket with `m > 1` numbers is sorted, and its top two, `x[i][m-1] + x[i][m-2]`, update `ans`. `ans` starts at `-1`, which is exactly the answer when no bucket has two numbers.

For `nums = [51,71,17,24,42]` the largest digits are `5, 7, 7, 4, 4`. Bucket 4 gives `42 + 24 = 66`, bucket 7 gives `71 + 17 = 88`, and bucket 5 has one number, so the answer is **88**.

*Why is the best pair always the top two of one bucket?* A valid pair lives in a single bucket, and inside it swapping either number for a larger one never lowers the sum.

*Is sorting needed?* No. Keeping the two largest per bucket would make it $O(n)$, but with at most 100 numbers the sort costs nothing noticeable.

**Complexity**

- Time complexity: $O(n \log n)$ -- at most 5 digit steps per number, then the bucket sorts
- Space complexity: $O(n)$ -- the buckets hold every number once

_Explanation source: [original post](https://leetcode.com/problems/max-pair-sum-in-an-array/solutions/8599599/)_

```python
class Solution2815_MaxPairSumInAnArray:
    def maxSum(self, nums: List[int]) -> int:
        x = [[] for _ in range(10)]
        n = len(nums)
        for i in range(n):
            a, b = 0, nums[i]
            while b != 0:
                a = max(a, b % 10)
                b //= 10
            x[a].append(nums[i])
        ans = -1
        for i in range(10):
            m = len(x[i])
            if m > 1:
                x[i].sort()
                ans = max(ans, x[i][m - 1] + x[i][m - 2])
        return ans
```

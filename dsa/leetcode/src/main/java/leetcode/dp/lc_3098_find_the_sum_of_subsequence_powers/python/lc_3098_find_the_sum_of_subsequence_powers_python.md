[← Back to Dynamic Programming](../../README.md)

# 🧩 #3098 — Find the Sum of Subsequence Powers (Python)

## 📖 Problem Statement

You are given an integer array `nums` of length `n`, and a **positive** integer `k`.

The **power** of a subsequence is defined as the **minimum** absolute difference between **any** two elements in the subsequence.

Return _the**sum** of **powers** of **all** subsequences of _`nums` _which have length_ **_equal to_** `k`.

Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [1,2,3,4], k = 3

**Output:** 4

**Explanation:**

There are 4 subsequences in `nums` which have length 3: `[1,2,3]`, `[1,3,4]`, `[1,2,4]`, and `[2,3,4]`. The sum of powers is `|2 - 3| + |3 - 4| + |2 - 1| + |3 - 4| = 4`.

**Example 2:**

**Input:** nums = [2,2], k = 2

**Output:** 0

**Explanation:**

The only subsequence in `nums` which has length 2 is `[2,2]`. The sum of powers is `|2 - 2| = 0`.

**Example 3:**

**Input:** nums = [4,3,-1], k = 2

**Output:** 10

**Explanation:**

There are 3 subsequences in `nums` which have length 2: `[4,3]`, `[4,-1]`, and `[3,-1]`. The sum of powers is `|4 - 3| + |4 - (-1)| + |3 - (-1)| = 10`.

**Constraints:**

  * `2 <= n == nums.length <= 50`
  * `-10^8 <= nums[i] <= 10^8 `
  * `2 <= k <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3098_FindTheSumOfSubsequencePowers_Approach1_test.py`](../../../../../../test/python/dp/lc_3098_find_the_sum_of_subsequence_powers/Solution3098_FindTheSumOfSubsequencePowers_Approach1_test.py) · [`Solution3098_FindTheSumOfSubsequencePowers_Approach2_test.py`](../../../../../../test/python/dp/lc_3098_find_the_sum_of_subsequence_powers/Solution3098_FindTheSumOfSubsequencePowers_Approach2_test.py)

### 🐍 Python 1: [Python3] Sort and DP, easy to understand — [`Solution3098_FindTheSumOfSubsequencePowers_Approach1.py`](./Solution3098_FindTheSumOfSubsequencePowers_Approach1.py)

#### 📝 Explanation

**Approach**

To do the DP, We have to track:
- `min_diff`, which means the min abs diff so far
- `last_choose`, which means the number we choose last time.

We will go through all indexes. For each index, we have to check if we met the end case first
- If `left_k==0` which means we complete the creation of the subarray, so return the `min_diff` as the power of this subarray

- If `left_k!=0` but `index==len(nums)`, which means we are at the end of the `nums` and haven’t completed the subarray creation, return `0`

Now, we will have two branches:

`choose`: means we will choose the current index as an element of the subarray

`not_choose`: means we won’t choose the current index as an element of the subarray

- When doing choose, we have to update the `min_diff=min(min_diff, abs(last_choose-nums[idx])` and the new `last_choose=nums[idx]`.

    How can we make sure that we get a right `min_diff` of this index? That's why we have to sort the input `nums` at the beginning.
    Also remember minus `left_k` by `1`.

- When doing `not_choose`, we just pass the same `min_diff` and `last_choose`

Then return `choose+not_choose`

We will start with the base case

- `idx=0`

- `min_diff=inf`

- `last_choose=inf`

- `left_k=k`

_Explanation source: [original post](https://leetcode.com/problems/find-the-sum-of-subsequence-powers/solutions/4947573/)_

```python
class Solution3098_FindTheSumOfSubsequencePowers_Approach1:
    def sumOfPowers(self, nums: List[int], k: int) -> int:
        MOD = 10 ** 9 + 7
        nums.sort()
        ans = 0
        @cache
        def dp(idx, min_diff, last_choose, left_k):
            if left_k == 0:
                if min_diff != inf:
                    return min_diff
                else:
                    return 0
            if idx == len(nums):
                return 0
            choose = dp(idx+1, min(min_diff, abs(last_choose-nums[idx])), nums[idx], left_k-1)
            not_choose = dp(idx+1, min_diff, last_choose, left_k)
            return (choose + not_choose) % MOD
        return dp(0, inf, inf, k)
```

### 🐍 Python 2: Bottom-up DP — [`Solution3098_FindTheSumOfSubsequencePowers_Approach2.py`](./Solution3098_FindTheSumOfSubsequencePowers_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity:
Maybe $$O(K(N-K)^3 + N \log N)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
Maybe $$O(N^2)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-sum-of-subsequence-powers/solutions/7326779/)_

```python
class Solution3098_FindTheSumOfSubsequencePowers_Approach2:
    def sumOfPowers(self, nums: List[int], k: int) -> int:
        nums.sort()
        prevDP = [{ float('inf') : 1 } for _ in range(len(nums))]
        for c in range(2, k+1): # base case is subset size 1 above
            dp = [defaultdict(int) for _ in range(len(nums))]
            for i in range(c-1, len(nums) - (k-c)): # valid c'th values in subset
                for j in range(c-2, i): # valid (c-1)th values in subset
                    for mindiff, count in prevDP[j].items():
                        diff = min(mindiff, nums[i]-nums[j])
                        dp[i][diff] += count
                        dp[i][diff] %= (1e9 + 7)
            prevDP = dp
        return int(sum([(k*v)%(1e9+7) for d in prevDP for k,v in d.items()]) %(1e9+7))
```

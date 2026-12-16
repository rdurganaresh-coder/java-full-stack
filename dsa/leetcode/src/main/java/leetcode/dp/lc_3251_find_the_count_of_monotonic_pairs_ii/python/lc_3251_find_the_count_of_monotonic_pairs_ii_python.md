[← Back to Dynamic Programming](../../README.md)

# 🧩 #3251 — Find the Count of Monotonic Pairs II (Python)

## 📖 Problem Statement

You are given an array of **positive** integers `nums` of length `n`.

We call a pair of **non-negative** integer arrays `(arr1, arr2)` **monotonic** if:

  * The lengths of both arrays are `n`.
  * `arr1` is monotonically **non-decreasing** , in other words, `arr1[0] <= arr1[1] <= ... <= arr1[n - 1]`.
  * `arr2` is monotonically **non-increasing** , in other words, `arr2[0] >= arr2[1] >= ... >= arr2[n - 1]`.
  * `arr1[i] + arr2[i] == nums[i]` for all `0 <= i <= n - 1`.



Return the count of **monotonic** pairs.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [2,3,2]

**Output:** 4

**Explanation:**

The good pairs are:

  1. `([0, 1, 1], [2, 2, 1])`
  2. `([0, 1, 2], [2, 2, 0])`
  3. `([0, 2, 2], [2, 1, 0])`
  4. `([1, 2, 2], [1, 1, 0])`



**Example 2:**

**Input:** nums = [5,5,5,5]

**Output:** 126

**Constraints:**

  * `1 <= n == nums.length <= 2000`
  * `1 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3251_FindTheCountOfMonotonicPairsIi_test.py`](../../../../../../test/python/dp/lc_3251_find_the_count_of_monotonic_pairs_ii/Solution3251_FindTheCountOfMonotonicPairsIi_test.py)

### 🐍 Python 1: 100% Beats | (C, C++, Python, Java, JS, Go, Swift, PHP) | Easy Sorting — [`Solution3251_FindTheCountOfMonotonicPairsIi.py`](./Solution3251_FindTheCountOfMonotonicPairsIi.py)

#### 📝 Explanation

**Intuition**

We want to count the number of monotonic pairs `(arr1, arr2)` of length `n` where:
- `arr1` is non-decreasing: `arr1[i - 1] <= arr1[i]`
- `arr2` is non-increasing: `arr2[i - 1] >= arr2[i]`
- `arr1[i] + arr2[i] == nums[i]` for every index `i`

Since `arr2[i] = nums[i] - arr1[i]`, choosing `arr1[i] = s` uniquely determines `arr2[i] = nums[i] - s`. Rewriting the second condition in terms of `arr1`:
$$\text{nums}[i - 1] - \text{arr1}[i - 1] \ge \text{nums}[i] - \text{arr1}[i] \implies \text{arr1}[i - 1] \le \text{arr1}[i] - (\text{nums}[i] - \text{nums}[i - 1])$$

Combining this with `arr1[i - 1] <= arr1[i]`, any valid previous value $p = \text{arr1}[i - 1]$ must satisfy:
$$0 \le p \le s - \max(0, \text{nums}[i] - \text{nums}[i - 1])$$

**Approach**

1. **State Definition:** Let `dp[s]` represent the number of valid monotonic prefixes ending at the current index with `arr1[i] = s` (where $0 \le s \le \text{nums}[i]$).
2. **Base Case:** At index `0`, `dp[s] = 1` for all $0 \le s \le \text{nums}[0]$.
3. **Prefix Sum Optimization:**
   - For each index `i` from `1` to `n - 1`, compute the prefix sum array `pref` of `dp` modulo $10^9 + 7$, where $\text{pref}[x] = \sum_{p=0}^{x} \text{dp}[p]$.
   - Let $\text{diff} = \max(0, \text{nums}[i] - \text{nums}[i - 1])$.
   - For each $s$ from `diff` to `nums[i]`, the transition sums all valid previous states $0 \le p \le s - \text{diff}$ in $O(1)$ time:
     $$\text{next\_dp}[s] = \text{pref}[s - \text{diff}]$$
4. **Final Answer:** Sum `dp[s]` for all $0 \le s \le \text{nums}[n - 1]$ modulo $10^9 + 7$.

**Complexity**

- **Time complexity:** $$O(n \cdot M)$$ where $n = \text{nums.length}$ and $M = \max(\text{nums}[i]) \le 1000$.
- **Space complexity:** $$O(M)$$ — uses 1D arrays of size $1001$ regardless of $n$.

_Explanation source: [original post](https://leetcode.com/problems/find-the-count-of-monotonic-pairs-ii/solutions/8617868/)_

```python
class Solution3251_FindTheCountOfMonotonicPairsIi(object):
    def countOfPairs(self, nums):
        MOD = 1000000007
        n = len(nums)
        dp = [0] * 1001
        for s in range(nums[0] + 1):
            dp[s] = 1

        for i in range(1, n):
            pref = [0] * 1001
            pref[0] = dp[0]
            for s in range(1, 1001):
                pref[s] = (pref[s - 1] + dp[s]) % MOD

            next_dp = [0] * 1001
            diff = max(0, nums[i] - nums[i - 1])
            for s in range(diff, nums[i] + 1):
                next_dp[s] = pref[s - diff]
            dp = next_dp

        return sum(dp[:nums[-1] + 1]) % MOD
```

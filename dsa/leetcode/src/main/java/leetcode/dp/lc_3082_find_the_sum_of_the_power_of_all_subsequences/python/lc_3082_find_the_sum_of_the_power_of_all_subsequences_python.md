[← Back to Dynamic Programming](../../README.md)

# 🧩 #3082 — Find the Sum of the Power of All Subsequences (Python)

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and a **positive** integer `k`.

The **power** of an array of integers is defined as the number of subsequences with their sum **equal** to `k`.

Return _the**sum** of **power** of all subsequences of_ `nums` _._

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [1,2,3], k = 3 

**Output:** 6 

**Explanation:**

There are `5` subsequences of nums with non-zero power:

  * The subsequence `[_**1**_ ,_**2**_ ,_**3**_]` has `2` subsequences with `sum == 3`: `[1,2,_3_]` and `[_1_ ,_2_ ,3]`.
  * The subsequence `[_**1**_ ,2,_**3**_]` has `1` subsequence with `sum == 3`: `[1,2,_3_]`.
  * The subsequence `[1,_**2**_ ,_**3**_]` has `1` subsequence with `sum == 3`: `[1,2,_3_]`.
  * The subsequence `[_**1**_ ,_**2**_ ,3]` has `1` subsequence with `sum == 3`: `[_1_ ,_2_ ,3]`.
  * The subsequence `[1,2,_**3**_]` has `1` subsequence with `sum == 3`: `[1,2,_3_]`.



Hence the answer is `2 + 1 + 1 + 1 + 1 = 6`.

**Example 2:**

**Input:** nums = [2,3,3], k = 5 

**Output:** 4 

**Explanation:**

There are `3` subsequences of nums with non-zero power:

  * The subsequence `[_**2**_ ,_**3**_ ,_**3**_]` has 2 subsequences with `sum == 5`: `[_2_ ,3,_3_]` and `[_2_ ,_3_ ,3]`.
  * The subsequence `[_**2**_ ,3,_**3**_]` has 1 subsequence with `sum == 5`: `[_2_ ,3,_3_]`.
  * The subsequence `[_**2**_ ,_**3**_ ,3]` has 1 subsequence with `sum == 5`: `[_2_ ,_3_ ,3]`.



Hence the answer is `2 + 1 + 1 = 4`.

**Example 3:**

**Input:** nums = [1,2,3], k = 7 

**Output:** 0 

**Explanation:** There exists no subsequence with sum `7`. Hence all subsequences of nums have `power = 0`.

**Constraints:**

  * `1 <= n <= 100`
  * `1 <= nums[i] <= 10^4`
  * `1 <= k <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach1_test.py`](../../../../../../test/python/dp/lc_3082_find_the_sum_of_the_power_of_all_subsequences/Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach1_test.py) · [`Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach2_test.py`](../../../../../../test/python/dp/lc_3082_find_the_sum_of_the_power_of_all_subsequences/Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach2_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach1.py`](./Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach1.py)

```python
class Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach1:
    def sumOfPower(self, nums: list[int], k: int) -> int:
        n = len(nums)
        dp = [[0] * (n + 1) for _ in range(k + 1)]
        dp[0][0] = 1
        for v in nums:
            for s in range(k, v - 1, -1):
                for l in range(n, 0, -1):
                    dp[s][l] = (dp[s][l] + dp[s - v][l - 1]) % (10**9 + 7)
        pow2 = [1] * (n + 1)
        for i in range(1, n + 1):
            pow2[i] = (pow2[i - 1] * 2) % (10**9 + 7)
        ans = 0
        for l in range(1, n + 1):
            ans = (ans + dp[k][l] * pow2[n - l]) % (10**9 + 7)
        return ans
```

### 🐍 Python 2: Counting Subsets with Target Sum Using Recursive Memoization — [`Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach2.py`](./Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach2.py)

#### 📝 Explanation

**Intuition**

We want to count how many subsets of `nums` have a sum exactly equal to `k`. A direct subset-sum DP would typically count each subset once. However, this solution uses a sharper insight: the moment the running sum reaches `k`, any remaining elements can be chosen arbitrarily (included or excluded) without affecting the sum—because we stop accumulating further sum. That means each successful path contributes \(2^{\text{remaining elements}}\) completions. This turns the problem into exploring partial subsets until the sum hits `k`, then multiplying by the number of ways to finish the subset freely.

---

**Approach**

**State definition and meaning**

- **State:** `solve(i, lastSum, cnt)`
  - **i:** current index in `nums` we are deciding on (pick/skip).
  - **lastSum:** current accumulated sum of picked elements so far.
  - **cnt:** number of elements picked so far.
- **Goal:** return the number of valid subsets from index `i` onward that eventually reach sum `k`, counting all completions once `lastSum == k`.

**Base cases**

- **Reached target sum:**
  - If `lastSum == k`, we stop adding more elements to the sum. The remaining `n - cnt` elements can be chosen freely (each can be included or excluded), contributing \(2^{n - cnt}\) subsets.
  - This is computed as `pow(2, n - cnt)` (with modulo).
- **Out of bounds or overshoot:**
  - If `i >= n` (no elements left) or `lastSum > k` (cannot reduce sum), return `0`—no valid subset from here.

**Transitions**

- **Pick current element:**
  - Move to `i+1`, add `nums[i]` to `lastSum`, increment `cnt`.
  - `pick = solve(i+1, lastSum + nums[i], cnt+1)`
- **Skip current element:**
  - Move to `i+1` without changing `lastSum` or `cnt`.
  - `skip = solve(i+1, lastSum, cnt)`
- **Combine:**
  - `return (pick + skip) % mod`

**Memoization**

- **Why needed:** Without caching, the recursion explores an exponential number of paths.
- **How used:** `@lru_cache(None)` caches results for each `(i, lastSum, cnt)` triple, ensuring each state is computed once.
- **Effect:** Reduces time to polynomial in `n` and `k` (assuming non-negative numbers and monotone sum growth).

**Correctness sketch**

- **Induction on i:**
  - Base cases handle terminal conditions correctly: reaching `k` yields all completions; overshooting or exhausting elements yields zero.
  - For step `i`, the total valid subsets are exactly those formed by either picking or skipping `nums[i]`.
- **No double counting:**
  - Each unique subset corresponds to a unique path of decisions (pick/skip) through indices.
  - Once `lastSum == k`, we count all completions exactly once via \(2^{n - cnt}\).
- **Monotonicity assumption:**
  - The `lastSum > k` pruning is correct when all `nums[i] ≥ 0`. If negatives exist, this pruning would be invalid—this solution assumes non-negative inputs.

---

**Complexity**

- **Time complexity:**
  - States are bounded by indices `i ∈ [0, n]` and sums `lastSum ∈ [0, k]`.
  - `cnt` ranges from `0` to `n`, but it’s functionally tied to `i` (since `cnt ≤ i`). With memoization, the dominant dimension is `(i, lastSum)`.
  - Effective states ≈ \(O(n \cdot k)\). Each state does O(1) work.
  - **Time:** \(O(n \cdot k)\).

- **Space complexity:**
  - Memoization table stores up to \(O(n \cdot k)\) entries.
  - Recursion depth is at most `n`.
  - **Space:** \(O(n \cdot k)\).

---

**Deep dive details**

**Why \(2^{n - cnt}\) at `lastSum == k`?**

- **Label:** Remaining choices
- Once the sum hits `k`, any further picks or skips do not change the fact that the subset already meets the target. Each of the remaining `n - cnt` elements has two independent choices—include or exclude—yielding \(2^{n - cnt}\) distinct subsets that all satisfy the condition.

**Modulo handling**

- **Label:** Mod safety
- The result can be large; we use `mod = 10^9 + 7`.
- The final combination `(pick + skip) % mod` ensures values stay within bounds.
- For the power term, use `pow(2, n - cnt, mod)` to compute efficiently under modulo.

**Edge cases**

- **Label:** Empty or trivial inputs
  - If `k == 0`, the empty subset already satisfies the sum at the start. This code reaches `lastSum == k` only after some recursion; to handle `k == 0` cleanly, you could add a pre-check or allow the recursion to count all completions from the start (which would be \(2^n\)).
- **Label:** Negative numbers
  - If `nums` contains negatives, the `lastSum > k` pruning is unsafe—sum could decrease later. This solution assumes non-negative `nums`.
- **Label:** Large k
  - If `k` is larger than the sum of all elements, the function returns `0` naturally.

**Potential optimizations**

- **Label:** Dimensionality reduction
  - `cnt` is only used to compute `n - cnt`. You can replace `cnt` with `n - i` (remaining elements) to reduce the state space to `(i, lastSum)` and compute \(2^{n - i}\) when `lastSum == k`.
- **Label:** Iterative DP alternative
  - A classic DP counts subsets with sum `s` using a 1D array:
    - `dp[0] = 1`
    - For each `x` in `nums`, update `dp[s] += dp[s - x]` for `s` from `k` down to `x`.
    - If you need the “free completion” effect, you’d incorporate the same insight by stopping accumulation once `s == k` and multiplying by \(2^{\text{remaining}}\), which is more natural in the recursive formulation.

**Dry run example**

- **Label:** Example**:** `nums = [1, 2, 3], k = 3`
  - Start: `solve(0, 0, 0)`
  - Pick 1 → `solve(1, 1, 1)`
    - Pick 2 → `solve(2, 3, 2)` → `lastSum == k` → remaining `n - cnt = 1` → contributes \(2^1 = 2\)
    - Skip 2 → `solve(2, 1, 1)`
      - Pick 3 → `solve(3, 4, 2)` → overshoot → `0`
      - Skip 3 → `solve(3, 1, 1)` → end → `0`
    - Total from `solve(1, 1, 1)` = `2`
  - Skip 1 → `solve(1, 0, 0)`
    - Pick 2 → `solve(2, 2, 1)`
      - Pick 3 → `solve(3, 5, 2)` → overshoot → `0`
      - Skip 3 → `solve(3, 2, 1)` → end → `0`
    - Skip 2 → `solve(2, 0, 0)`
      - Pick 3 → `solve(3, 3, 1)` → `lastSum == k` → remaining `n - cnt = 2` → contributes \(2^2 = 4\)
      - Skip 3 → `solve(3, 0, 0)` → end → `0`
    - Total from `solve(1, 0, 0)` = `4`
  - Final total = `2 + 4 = 6` (all subsets that reach sum 3, each counted with free completions).

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-sum-of-the-power-of-all-subsequences/solutions/7496649/)_

```python
class Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach2:
    def sumOfPower(self, nums: List[int], k: int) -> int:
        n = len(nums)
        mod = 10**9 + 7

        @lru_cache(None)
        def solve(i, lastSum, cnt):
            if lastSum == k:
                # Remaining elements can be freely chosen
                return pow(2, n - cnt, mod)
            if i >= n or lastSum > k:
                return 0
            pick = solve(i + 1, lastSum + nums[i], cnt + 1)
            skip = solve(i + 1, lastSum, cnt)
            return (pick + skip) % mod

        return solve(0, 0, 0)
```

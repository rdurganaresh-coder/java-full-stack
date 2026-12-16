[← Back to Dynamic Programming](../../README.md)

# 🧩 #3336 — Find the Number of Subsequences With Equal GCD (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

Your task is to find the number of pairs of **non-empty** subsequences `(seq1, seq2)` of `nums` that satisfy the following conditions:

  * The subsequences `seq1` and `seq2` are **disjoint** , meaning **no index** of `nums` is common between them.
  * The GCD of the elements of `seq1` is equal to the GCD of the elements of `seq2`.



Return the total number of such pairs.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [1,2,3,4]

**Output:** 10

**Explanation:**

The subsequence pairs which have the GCD of their elements equal to 1 are:

  * `([**_1_** , 2, 3, 4], [1, **_2_** , **_3_** , 4])`
  * `([**_1_** , 2, 3, 4], [1, **_2_** , **_3_** , **_4_**])`
  * `([**_1_** , 2, 3, 4], [1, 2, **_3_** , **_4_**])`
  * `([**_1_** , **_2_** , 3, 4], [1, 2, **_3_** , **_4_**])`
  * `([**_1_** , 2, 3, **_4_**], [1, **_2_** , **_3_** , 4])`
  * `([1, **_2_** , **_3_** , 4], [**_1_** , 2, 3, 4])`
  * `([1, **_2_** , **_3_** , 4], [**_1_** , 2, 3, **_4_**])`
  * `([1, **_2_** , **_3_** , **_4_**], [**_1_** , 2, 3, 4])`
  * `([1, 2, **_3_** , **_4_**], [**_1_** , 2, 3, 4])`
  * `([1, 2, **_3_** , **_4_**], [**_1_** , **_2_** , 3, 4])`



**Example 2:**

**Input:** nums = [10,20,30]

**Output:** 2

**Explanation:**

The subsequence pairs which have the GCD of their elements equal to 10 are:

  * `([**_10_** , 20, 30], [10, **_20_** , **_30_**])`
  * `([10, **_20_** , **_30_**], [**_10_** , 20, 30])`



**Example 3:**

**Input:** nums = [1,1,1,1]

**Output:** 50

**Constraints:**

  * `1 <= nums.length <= 200`
  * `1 <= nums[i] <= 200`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach1_test.py`](../../../../../../test/python/dp/lc_3336_find_the_number_of_subsequences_with_equal_gcd/Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach1_test.py) · [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2_test.py`](../../../../../../test/python/dp/lc_3336_find_the_number_of_subsequences_with_equal_gcd/Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2_test.py) · [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3_test.py`](../../../../../../test/python/dp/lc_3336_find_the_number_of_subsequences_with_equal_gcd/Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach1.py`](./Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach1.py)

```python
class Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach1:
    def subsequencePairCount(self, nums: list[int]) -> int:
        MOD = 1000000007
        m = max(nums)
        dp = [[0] * (m + 1) for _ in range(m + 1)]
        dp[0][0] = 1

        for num in nums:
            ndp = [[0] * (m + 1) for _ in range(m + 1)]

            for j in range(m + 1):
                divisor1 = math.gcd(j, num)
                for k in range(m + 1):
                    val = dp[j][k]
                    if val == 0:
                        continue

                    divisor2 = math.gcd(k, num)
                    ndp[j][k] = (ndp[j][k] + val) % MOD
                    ndp[divisor1][k] = (ndp[divisor1][k] + val) % MOD
                    ndp[j][divisor2] = (ndp[j][divisor2] + val) % MOD

            dp = ndp

        ans = 0
        for j in range(1, m + 1):
            ans = (ans + dp[j][j]) % MOD

        return ans
```

### 🐍 Python 2: recursion + memoization => 3d dp => space optimized | video solution available — [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2.py`](./Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2.py)

#### 📝 Explanation

**Intuition**

steps:
1. for any element we have three options:
- either take it into seq1
- or take it into seq2
- ignore it
2. at any point we do not care about the elements in seq1 and seq2, we only need gcd of seq1 and seq2.
- so our state will be (i,g1,g2) where i is the index, g1 is gcd of seq1 and g2 is gcd of seq2
3. transition
- lets say our current number is x=nums[i]
- ignore current number, so g1 and g2 will ot change (idx+1,g1,g2)
- put in seq1, so we will find the new gcd of seq1 say ng1, then (idx+1, ng1, g2)
- put in seq2, so we find new gcd for seq2 say ng2 and then we call (idx+1,g1, ng2)
4. base case
-  when all elements are processed, then we want g1 == g2 and also we want that the sequence should be non-empty so g1>0 and g2>0
5. so this is the recursion + memoization approach.
6. then we convert this into iterative 3d dp
7. and then in iterative 3d dp we noticed that state i+1 depends on previous layer only
- so no need to store all n+1 layers, so we space optimize the 3d dp solution
- we replace dp[i] with cur and dp[i+1] with next

**Code for recursion + memoization**

**code for iterative 3d dp**

**space optimized code**

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-subsequences-with-equal-gcd/solutions/8395820/)_

```python
class Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2:
    def subsequencePairCount(self, nums: List[int]) -> int:
        MOD = 10 ** 9 + 7
        n = len(nums)

        @lru_cache(None)
        def solve(idx, g1, g2):
            if idx == n:
                return 1 if g1 != 0 and g1 == g2 else 0

            # Ignore current element
            ans = solve(idx + 1, g1, g2)

            # Put in seq1
            ng1 = nums[idx] if g1 == 0 else gcd(g1, nums[idx])
            ans = (ans + solve(idx + 1, ng1, g2)) % MOD

            # Put in seq2
            ng2 = nums[idx] if g2 == 0 else gcd(g2, nums[idx])
            ans = (ans + solve(idx + 1, g1, ng2)) % MOD

            return ans

        return solve(0, 0, 0)
```

### 🐍 Python 3: 1251ms | Beats 27.82% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3.py`](./Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3.py)

#### 📝 Explanation

---

**Approach**

I keep a DP table where:

`dp[g1][g2]` = number of ways after processing some elements such that:

* the first subsequence has GCD `g1`
* the second subsequence has GCD `g2`

Initially, both subsequences are empty.

For every number `x`, I create a new DP table.

For every state `(g1, g2)`, I have three choices.

1. Ignore `x`.
2. Put `x` into the first subsequence.

   * If the first subsequence is empty, its new GCD becomes `x`.
   * Otherwise its new GCD becomes `gcd(g1, x)`.
3. Put `x` into the second subsequence.

   * Same idea as above.

After processing every number, I add all states where:

`g1 > 0` guarantees that both subsequences are non-empty.

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-subsequences-with-equal-gcd/solutions/8395796/)_

```python
class Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3:
    def subsequencePairCount(self, nums: List[int]) -> int:
        from math import gcd

        MOD = 10 ** 9 + 7
        MAX = 200

        dp = [[0] * (MAX + 1) for _ in range(MAX + 1)]
        dp[0][0] = 1

        for x in nums:
            ndp = [[0] * (MAX + 1) for _ in range(MAX + 1)]

            for g1 in range(MAX + 1):
                for g2 in range(MAX + 1):
                    if dp[g1][g2] == 0:
                        continue

                    ways = dp[g1][g2]

                    ndp[g1][g2] = (ndp[g1][g2] + ways) % MOD

                    ng1 = x if g1 == 0 else gcd(g1, x)
                    ndp[ng1][g2] = (ndp[ng1][g2] + ways) % MOD

                    ng2 = x if g2 == 0 else gcd(g2, x)
                    ndp[g1][ng2] = (ndp[g1][ng2] + ways) % MOD

            dp = ndp

        ans = 0

        for g in range(1, MAX + 1):
            ans = (ans + dp[g][g]) % MOD

        return ans
```

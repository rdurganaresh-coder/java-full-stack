[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3574 — Maximize Subarray GCD Score (Python)

## 📖 Problem Statement

You are given an array of positive integers `nums` and an integer `k`.

You may perform at most `k` operations. In each operation, you can choose one element in the array and **double** its value. Each element can be doubled **at most** once.

The **score** of a contiguous **subarray** is defined as the **product** of its length and the _greatest common divisor (GCD)_ of all its elements.

Your task is to return the **maximum** **score** that can be achieved by selecting a contiguous subarray from the modified array.

**Note:**

  * The **greatest common divisor (GCD)** of an array is the largest integer that evenly divides all the array elements.



**Example 1:**

**Input:** nums = [2,4], k = 1

**Output:** 8

**Explanation:**

  * Double `nums[0]` to 4 using one operation. The modified array becomes `[4, 4]`.
  * The GCD of the subarray `[4, 4]` is 4, and the length is 2.
  * Thus, the maximum possible score is `2 × 4 = 8`.



**Example 2:**

**Input:** nums = [3,5,7], k = 2

**Output:** 14

**Explanation:**

  * Double `nums[2]` to 14 using one operation. The modified array becomes `[3, 5, 14]`.
  * The GCD of the subarray `[14]` is 14, and the length is 1.
  * Thus, the maximum possible score is `1 × 14 = 14`.



**Example 3:**

**Input:** nums = [5,5,5], k = 1

**Output:** 15

**Explanation:**

  * The subarray `[5, 5, 5]` has a GCD of 5, and its length is 3.
  * Since doubling any element doesn't improve the score, the maximum score is `3 × 5 = 15`.



**Constraints:**

  * `1 <= n == nums.length <= 1500`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3574_MaximizeSubarrayGcdScore_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3574_maximize_subarray_gcd_score/Solution3574_MaximizeSubarrayGcdScore_Approach1_test.py) · [`Solution3574_MaximizeSubarrayGcdScore_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3574_maximize_subarray_gcd_score/Solution3574_MaximizeSubarrayGcdScore_Approach2_test.py) · [`Solution3574_MaximizeSubarrayGcdScore_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3574_maximize_subarray_gcd_score/Solution3574_MaximizeSubarrayGcdScore_Approach3_test.py)

### 🐍 Python 1: Python3 || Counters ||  — [`Solution3574_MaximizeSubarrayGcdScore_Approach1.py`](./Solution3574_MaximizeSubarrayGcdScore_Approach1.py)

```python
class Solution3574_MaximizeSubarrayGcdScore_Approach1:
    def maxGCDScore(self, nums: List[int], k: int) -> int:

        n, mx = len(nums), max(nums)
        ans = mx + mx
        ctr = Counter()
        ctrs = [Counter()]

        twos = [num & - num for num in nums]
        nums = [num//two for num, two in zip(nums, twos)]
        for two in twos:
            ctr[two]+= 1
            ctrs.append(ctr.copy())

        for i in range(n):
            gcd_ , cnt, leastTwos = nums[i], 0, mx

            for j in range(i, n):
                gcd_ = gcd(gcd_, nums[j])

                c = ctrs[j+1] - ctrs[i]
                leastTwos, cnt = min(c.items(), default = (0,0)) 

                prod, length = gcd_ * leastTwos, (j - i + 1)    
                res = prod * length
                if cnt <= k:
                    res*= 2
                ans = max(ans, res)
                if 2 * prod * (n - i) <= ans:
                    break
        return ans
```

### 🐍 Python 2: [Python] O(N log..) with Ord2 Hunt — [`Solution3574_MaximizeSubarrayGcdScore_Approach2.py`](./Solution3574_MaximizeSubarrayGcdScore_Approach2.py)

#### 📝 Explanation

Abusing notation, let $A[i], E[i]$ be the odd part and 2-exponent of $A[i]$.

Scan $j$ left to right.  We maintain $dp[g, e] = [ia, ib]$, where $g$ is the odd gcd, $e$ is the exponent of 2, $ia$ is the smallest $i$ such that $\gcd(A[ia..j]) = g * 2^e$ without doubling, and $ib$ with doubling at most $K$ times.  These are "suffix-gcd" states.

We can use binary search on `locs` to answer the question: given `i,j,e`, how many times does `E[k] = e` for `k=i..j`?  (The answer in the code is `hi - lo`.)

_Explanation source: [original post](https://leetcode.com/problems/maximize-subarray-gcd-score/solutions/6820972/)_

```python
class Solution3574_MaximizeSubarrayGcdScore_Approach2:
    def maxGCDScore(self, A, K):
        N = len(A)
        E = [0] * N
        for i in range(N):
            while A[i] % 2 == 0:
                A[i] //= 2
                E[i] += 1

        locs = [[] for _ in range(30)]
        for i, e in enumerate(E):
            locs[e].append(i)

        ans = 0
        dp = {}
        for j, y in enumerate(A):
            ndp = defaultdict(lambda: [inf, inf])
            ndp[y, E[j]] = [j, j]

            for (g, e), (ia, ib) in dp.items():
                ng = gcd(g, y)
                ne = min(e, E[j])
                row = locs[ne]
                lo = bisect_left(row, ia)
                hi = bisect_right(row, j)
                if hi - lo <= K:
                    ib2 = ia
                else:
                    ib2 = row[hi - K - 1] + 1

                ndp[ng, ne][0] = min(ndp[ng, ne][0], ia)
                ndp[ng, ne][1] = min(ndp[ng, ne][1], ib2)

            dp = ndp
            for (g, e), (ia, ib) in dp.items():
                la = j - ia + 1
                lb = j - ib + 1
                ans = max(ans, g*la << e, g*lb << (e + 1))

        return ans
```

### 🐍 Python 3: Python Hard — [`Solution3574_MaximizeSubarrayGcdScore_Approach3.py`](./Solution3574_MaximizeSubarrayGcdScore_Approach3.py)

```python
class Solution3574_MaximizeSubarrayGcdScore_Approach3:
    def maxGCDScore(self, nums: List[int], k: int) -> int:
        '''
        double
        even to odd
        or add an extra factor of two

        score: length of subarray * GCD

        we can try all possible subarrays

        the doubling operation basically, we need to keep track of the 
        number of 2 factors for each seperately

        can only use the operation once for number

        so its either the minimum number of two factors, or 
        minimum number of two factors + 1

        10 ** 9 each number, so each number has factors <= 10 ** 5 unless its prime


        '''
        N = len(nums)
        best = 0

        two_factors = []

        for x in nums:
            count = 0
            while x%2==0:
                count += 1
                x = x//2

            two_factors.append(count)

        for i in range(N):
            g = nums[i]

            mn = 10000

            lookup = defaultdict(int)

            for j in range(i, N):
                g = gcd(g, nums[j])

                mn = min(mn, two_factors[j])
                lookup[two_factors[j]]+=1

                extra = 1

                if lookup[mn] <= k:
                    extra *= 2






                best = max(best, g * (j-i+1) * extra)

        return best
```

[← Back to Dynamic Programming](../../README.md)

# 🧩 #1866 — Number of Ways to Rearrange Sticks With K Sticks Visible (Python)

## 📖 Problem Statement

There are `n` uniquely-sized sticks whose lengths are integers from `1` to `n`. You want to arrange the sticks such that **exactly** `k` sticks are **visible** from the left. A stick is **visible** from the left if there are no **longer** sticks to the **left** of it.

  * For example, if the sticks are arranged `[_1_ ,_3_ ,2,_5_ ,4]`, then the sticks with lengths `1`, `3`, and `5` are visible from the left.



Given `n` and `k`, return _the**number** of such arrangements_. Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 3, k = 2
    **Output:** 3
    **Explanation:** [_1_ ,_3_ ,2], [_2_ ,_3_ ,1], and [_2_ ,1,_3_] are the only arrangements such that exactly 2 sticks are visible.
    The visible sticks are underlined.
    

**Example 2:**
    
    
    **Input:** n = 5, k = 5
    **Output:** 1
    **Explanation:** [_1_ ,_2_ ,_3_ ,_4_ ,_5_] is the only arrangement such that all 5 sticks are visible.
    The visible sticks are underlined.
    

**Example 3:**
    
    
    **Input:** n = 20, k = 11
    **Output:** 647427950
    **Explanation:** There are 647427950 (mod 10^9 + 7) ways to rearrange the sticks such that exactly 11 sticks are visible.
    

**Constraints:**

  * `1 <= n <= 1000`
  * `1 <= k <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1_test.py`](../../../../../../test/python/dp/lc_1866_number_of_ways_to_rearrange_sticks_with_k_sticks_visible/Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1_test.py) · [`Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2_test.py`](../../../../../../test/python/dp/lc_1866_number_of_ways_to_rearrange_sticks_with_k_sticks_visible/Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2_test.py) · [`Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach3_test.py`](../../../../../../test/python/dp/lc_1866_number_of_ways_to_rearrange_sticks_with_k_sticks_visible/Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach3_test.py)

### 🐍 Python 1: JUST FOR ED PURPOSE O(N**4) SOLUTION — [`Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1.py`](./Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/solutions/8584323/)_

```python
class Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1:
    def rearrangeSticks(self, n: int, k: int) -> int:
        #arraning n sticks such that only k sticks are visible 
        #ob1
        #visible sticks doesnot mean LIS always 
        #ob2
        #this is also similar to the rank thing 
        #1 0 2 
        #we can only see 2 sticks (ranking must be done)
        #but my question is how will i know for a given arrangement
        #how many sticks i can see
        #to see the stick at index i the height(i)>prefix_max(height(i-1))

        #given n is 1000 
        #let me do a thing try solving in n**3 way again 
        #then reduce it 
        mod=10**9+7
        used=set()
        @cache
        def dp(idx,pref_max,k):
            if k<0:
                return  0 
            if idx==n:
                if k==0:
                    return 1 
                return 0
            ans=0 
            for val in range(1,n+1):
                if val not in used:
                    used.add(val)
                    ans+=dp(idx+1,max(pref_max,val),k-(1 if (val>pref_max) else 0))
                    used.remove(val)
                    ans%=mod
            return ans%mod
        ans=dp(0,0,k)
        dp.cache_clear()
        return ans%mod
```

### 🐍 Python 2: ◈ Python ◈ DP ◈ Counting ◈ Math — [`Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2.py`](./Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2.py)

#### 📝 Explanation

**MATHEMATICAL INTUITION**

The intuition relies on the **Incremental Construction Method**. By considering the placement of the **smallest stick (length 1)**, we reduce the problem size:
- If stick $1$ is at index $1$, it is a peak. We need $k-1$ peaks from the remaining $n-1$ sticks.
- If stick $1$ is at any of the other $n-1$ positions, it is hidden. We still need $k$ peaks from the remaining $n-1$ sticks.

**RECURRENCE FORMULA**

The number of ways $dp(n, k)$ satisfies:
$dp(n, k) = dp(n-1, k-1) + (n-1) \cdot dp(n-1, k)$

**MATHEMATICAL PROOF OF CORRECTNESS**

Let $S_{n,k}$ be the set of permutations of $\{1, \dots, n\}$ with $k$ peaks.
We partition $S_{n,k}$ based on the position of stick $1$:
- **Case 1**: Stick $1$ is at index $1$. Removing it results in a permutation of $n-1$ elements with $k-1$ peaks.
    $|S_{n,k, \text{pos}=1}| = dp(n-1, k-1)$.
- **Case 2**: Stick $1$ is at index $i \in \{2, \dots, n\}$. Removing it results in a permutation of $n-1$ elements with $k$ peaks. Since stick $1$ is the global minimum, it can be inserted into any of the $(n-1)$ slots of an existing $n-1$ permutation without creating a new peak.
    $|S_{n,k, \text{pos}>1}| = (n-1) \cdot dp(n-1, k)$.

By the Sum Rule: $dp(n, k) = dp(n-1, k-1) + (n-1) \cdot dp(n-1, k)$.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/solutions/7596517/)_

```python
from functools import lru_cache
class Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2:
  def rearrangeSticks(self, n: int, k: int) -> int:
    MOD = int(1e9+7)
    def invariant1(N,K=None):
      try:
        assert N>0
        if(K is not None):
          assert N>=K
        return True
      except:
        return False
    @lru_cache(maxsize=None)
    def p(N,K):
      if( not invariant1(N,K)):
        return 0
      if(N==K):
        return 1
      res = p(N-1,K-1) + (N-1) * p(N-1,K)
      return res % MOD
    return p(n,k)
```

### 🐍 Python 3: Python Hard — [`Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach3.py`](./Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach3.py)

```python
class Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach3:
    def rearrangeSticks(self, n: int, k: int) -> int:
        MOD = 10 ** 9 + 7


        @cache
        def calc(n, k):
            if k < 0:
                return 0

            if n == 0:
                if k == 0:
                    return 1
                return 0

            total = calc(n-1, k-1) % MOD
            total += calc(n-1, k) * (n - 1) % MOD
            return total % MOD





        t = calc(n, k)
        calc.cache_clear()
        return t % MOD
```

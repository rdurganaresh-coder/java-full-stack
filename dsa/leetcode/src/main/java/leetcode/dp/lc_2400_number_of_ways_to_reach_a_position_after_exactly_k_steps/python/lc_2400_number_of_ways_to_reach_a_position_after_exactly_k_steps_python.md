[← Back to Dynamic Programming](../../README.md)

# 🧩 #2400 — Number of Ways to Reach a Position After Exactly k Steps (Python)

## 📖 Problem Statement

You are given two **positive** integers `startPos` and `endPos`. Initially, you are standing at position `startPos` on an **infinite** number line. With one step, you can move either one position to the left, or one position to the right.

Given a positive integer `k`, return _the number of**different** ways to reach the position _`endPos` _starting from_`startPos` _, such that you perform**exactly** _`k` _steps_. Since the answer may be very large, return it **modulo** `10^9 + 7`.

Two ways are considered different if the order of the steps made is not exactly the same.

**Note** that the number line includes negative integers.

**Example 1:**
    
    
    **Input:** startPos = 1, endPos = 2, k = 3
    **Output:** 3
    **Explanation:** We can reach position 2 from 1 in exactly 3 steps in three ways:
    - 1 -> 2 -> 3 -> 2.
    - 1 -> 2 -> 1 -> 2.
    - 1 -> 0 -> 1 -> 2.
    It can be proven that no other way is possible, so we return 3.

**Example 2:**
    
    
    **Input:** startPos = 2, endPos = 5, k = 10
    **Output:** 0
    **Explanation:** It is impossible to reach position 5 from position 2 in exactly 10 steps.
    

**Constraints:**

  * `1 <= startPos, endPos, k <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach1_test.py`](../../../../../../test/python/dp/lc_2400_number_of_ways_to_reach_a_position_after_exactly_k_steps/Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach1_test.py) · [`Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach2_test.py`](../../../../../../test/python/dp/lc_2400_number_of_ways_to_reach_a_position_after_exactly_k_steps/Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach2_test.py)

### 🐍 Python 1: Python3 ||  3 lines, combs, w/ explanation  ||  T/S: 90% / 98% — [`Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach1.py`](./Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach1.py)

#### 📝 Explanation

A few points on the problem:
- The *start* and *end* is a  [*red herring*](https://www.merriam-webster.com/dictionary/red%20herring). The solution to the problem depends only on the distance (`dist = endPos-startPos`) and `k`.

- A little thought will convince one that there are no paths possible if `k%2 != dist%2` or if `abs(dist) > k`.

- The problem is equivalent to: *Determine the count of distinct lists of length k with sum = dist and elements 1 and -1, in which the counts of 1s and -1s in each list differ by dist.*

- The count of the lists is equal to the number of ways  the combination
     `comb((k, (dist+k)//2))`. For example, if *dist* = 1 and *k* = 5, the count of 1s is (5+1)//2 = 3, and comb(5,3) = 10. (Note that if dist = -1 in this example, (5-1)//2 = 2, and comb(5,2) = 10)

[https://leetcode.com/problems/number-of-ways-to-reach-a-position-after-exactly-k-steps/submissions/1288292953/](https://leetcode.com/problems/number-of-ways-to-reach-a-position-after-exactly-k-steps/submissions/1288292953/)

I could be wrong, but I think that time complexity is ~*O*(1)~ *O*(*k*) and space complexity is **O*(1)* .

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-reach-a-position-after-exactly-k-steps/solutions/2554923/)_

```python
class Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach1:          
    def numberOfWays(self, startPos: int, endPos: int, k: int) -> int:

        dist = endPos-startPos

        if k%2 != dist%2 or abs(dist) > k: return 0

        return comb(k, (dist+k)//2) %1_000_000_007
```

### 🐍 Python 2: [Python] From DP O(k^2) to math O(k) 0ms - beat 100% — [`Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach2.py`](./Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach2.py)

#### 📝 Explanation

**Intuition**

1. After a brief look, we can find that this problem is a variant(path count) of reachable problem, which is definitely a 2D DP issue.
2. Further thinking a bit, given the move operations are limited, the paths(if exist) to end must share the same number of left operations and corresponding right ones. That make the question a pure combination count issue. Only remain caveat is how to handle that within mod.

**Specification**

Given left and right operation has the same size, we can unify direction and replace the question of `numberOfWays(startPos, endPos, k)` as `numberOfWays(0, diff, k)` where `diff = abs(startPos - endPos)`

**1. Approach - DP**

State function:

- i is step of action, in range(k)
- j stands for reachable places in k step. range can be naively as range(2*k+1) or optimized as range(k)

**Complexity**

- Time complexity: O(k^2)
- Space complexity: O(k^2) -> optimized as O(k)

**Code(Optimized DP, beat 40%)**

**2. Approach - math**

To reach point `diff` with exact k steps, the path must contain `diff` steps to the right, while the rest `k-diff` steps must be equal steps of left and right. For eligible problem, we can assume `d = (k-diff)//2`, then the question become computing `comb(k,d) % MOD`

Caveat is how to compute that with MOD. If not use inersve("division in MOD calculation"), we need ultilize built-in BigInteger to calculate the full combination number and then do the mod. That will still make the time complexity roughly O(d^2), a.k.a. O(k^2), though the built-in optimization makes the constant extremely small.

**Complexity**

- Time complexity: O(d + log(MOD)) = O(d) -> O(k)
- Space complexity: O(1)

**Code(main)**

**Code(inv part)**

There are several ways to calculate the inverse of `v` for `MOD`

**Fermat's Little Theorem**

The theorem gives that, for prime number `p`, we have `v^(p-2) = 1 (mod p)`. Hence:

The `pow` function with MOD is a O(logn) -> O(log(MOD))

**Extended Euclidean algorithm (EXGCD)**

Refer to [exgcd](https://oi-wiki.org/math/number-theory/gcd/#%E6%89%A9%E5%B1%95%E6%AC%A7%E5%87%A0%E9%87%8C%E5%BE%97%E7%AE%97%E6%B3%95):

The `exgcd` function is guaranteed a O(logn) -> O(log(MOD))

**Variant of EXGCD**

Not sure the clear source, but I found a function in [lee's solution](https://leetcode.com/problems/number-of-ways-to-reach-a-position-after-exactly-k-steps/solutions/2527381/javacpython-math-solution-oklogk-by-lee2-5mta). Simplify it with math into the following funcition:

With some math, we can find that this way is variant of `GCD(a,b)`, which instead of swap, keep `MOD` as `a`. For the time complexity, without clear math proof process, I can only see it somewhere in  O(logn) ~ O(n).

**Summary**

For interview, definitely use DP, which can handle other general cases as well. But the exploration of math method and recalling other log(n) algo is useful as well.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-reach-a-position-after-exactly-k-steps/solutions/7632536/)_

```python
MOD = 10**9 + 7
class Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach2:
    def numberOfWays(self, startPos: int, endPos: int, k: int) -> int:
        diff = abs(startPos - endPos)
        if k<diff:
            return 0
        if k==diff:
            return 1

        # i1*2 + diff = k  
        # 2*i2 - diff = k
        n = k+1 
        dp_pre = [0]*n 
        dp_pre[(k-diff)//2] = 1
        for _ in range(k):
            dp = [0]*n
            for i in range(n):
                if i>0:
                    dp[i] = (dp[i] + dp_pre[i-1])%MOD
                if i<n-1:
                    dp[i] = (dp[i] + dp_pre[i+1])%MOD
            dp_pre = dp
        return dp[(k+diff)//2]
```

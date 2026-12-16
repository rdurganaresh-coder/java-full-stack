[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #891 — Sum of Subsequence Widths (Python)

## 📖 Problem Statement

The **width** of a sequence is the difference between the maximum and minimum elements in the sequence.

Given an array of integers `nums`, return _the sum of the**widths** of all the non-empty **subsequences** of _`nums`. Since the answer may be very large, return it **modulo** `10^9 + 7`.

A **subsequence** is a sequence that can be derived from an array by deleting some or no elements without changing the order of the remaining elements. For example, `[3,6,2,7]` is a subsequence of the array `[0,3,1,6,2,2,7]`.

**Example 1:**
    
    
    **Input:** nums = [2,1,3]
    **Output:** 6
    Explanation: The subsequences are [1], [2], [3], [2,1], [2,3], [1,3], [2,1,3].
    The corresponding widths are 0, 0, 0, 1, 1, 2, 2.
    The sum of these widths is 6.
    

**Example 2:**
    
    
    **Input:** nums = [2]
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0891_SumOfSubsequenceWidths_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0891_sum_of_subsequence_widths/Solution0891_SumOfSubsequenceWidths_Approach1_test.py) · [`Solution0891_SumOfSubsequenceWidths_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0891_sum_of_subsequence_widths/Solution0891_SumOfSubsequenceWidths_Approach2_test.py) · [`Solution0891_SumOfSubsequenceWidths_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0891_sum_of_subsequence_widths/Solution0891_SumOfSubsequenceWidths_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0891_SumOfSubsequenceWidths_Approach1.py`](./Solution0891_SumOfSubsequenceWidths_Approach1.py)

```python
class Solution0891_SumOfSubsequenceWidths_Approach1(object):
    def sumSubseqWidths(self, A):
        MOD = 10**9 + 7
        N = len(A)
        A.sort()

        pow2 = [1]
        for i in xrange(1, N):
            pow2.append(pow2[-1] * 2 % MOD)

        ans = 0
        for i, x in enumerate(A):
            ans = (ans + (pow2[i] - pow2[N-1-i]) * x) % MOD
        return ans
```

### 🐍 Python 2: Sum of Subsequence Widths — Combinatorial Contribution & Sorting Optimization. — [`Solution0891_SumOfSubsequenceWidths_Approach2.py`](./Solution0891_SumOfSubsequenceWidths_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/sum-of-subsequence-widths/solutions/7746745/)_

```python
class Solution0891_SumOfSubsequenceWidths_Approach2:
    def sumSubseqWidths(self, nums: List[int], mod = 1_000_000_007) -> int:

        nums.sort()
        n, ans, factor = len(nums), 0, 1

        for i in range(n):

            ans+= (nums[i] - nums[~i]) * factor
            factor*= 2
            factor%= mod

        return ans % mod
```

### 🐍 Python 3: Python Solution through switching order of summations — [`Solution0891_SumOfSubsequenceWidths_Approach3.py`](./Solution0891_SumOfSubsequenceWidths_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are only concern with the min and max values for each subsequence, this suggests we should sort the array first for an easier time.

**Approach**

<!-- Describe your approach to solving the problem. -->
Let the sorted array be $A = [a_1,a_2,...,a_n]$ and consider the differences between adjacent elements $D = [d_1,d_2,...,d_{n-1}]$ such that $d_k = a_{k+1} - a_k$.

The quantity we want to find is:
$$\sum_{j=2}^n \sum_{i=1}^{j-1} (a_j - a_i)2^{j-i-1}$$

Since if we fix any two elements $a_i,a_j$ such that $1 \le i < j \le n$, then there are $2^{j-1-1}$ sequences (due to the $j-i-1$ elements between $a_i$ and $a_j$ exclusive) such that $a_i,a_j$ are the minimum and maximum values of the sequence. Note we do not have to consider when $i = j$ (sequence is length 1), since the width would just be 0.

Realise that:
$$(a_j - a_i) = \sum_{k=i}^{j-1} d_k$$

So:
$$\sum_{j=2}^n \sum_{i=1}^{j-1} (a_j - a_i)2^{j-i-1}$$
$$= \sum_{j=2}^n \sum_{i=1}^{j-1} \sum_{k=i}^{j-1} d_k 2^{j-i-1}$$ (substitution)
$$= \sum_{j=2}^n \sum_{k=1}^{j-1} \sum_{i=1}^{k} d_k 2^{j-i-1}$$ (switching order of summation for $i$ and $k$)
$$= \sum_{j=2}^n \sum_{k=1}^{j-1} d_k 2^{j-1} \sum_{i=1}^{k} d_k 2^{-i}$$
$$= \sum_{j=2}^n \sum_{k=1}^{j-1} d_k 2^{j-1} (1-2^{-k})$$
$$= \sum_{k=1}^{n-1} \sum_{j=k+1}^{n} d_k 2^{j-1} (1-2^{-k})$$ (switching order of summation for $j$ and $k$)
$$= \sum_{k=1}^{n-1} d_k (1-2^{-k}) \sum_{j=k+1}^{n} 2^{j-1}$$
$$= \sum_{k=1}^{n-1} d_k (1-2^{-k}) \sum_{j=0}^{n-k-1} 2^{j+k}$$
$$= \sum_{k=1}^{n-1} d_k (2^k-1) \sum_{j=0}^{n-k-1} 2^{j}$$
$$= \sum_{k=1}^{n-1} d_k (2^k-1) (2^{n-k} - 1)$$
$$= \sum_{k=1}^{n-1} d_k (2^n - 2^k - 2^{n-k} + 1)$$
$$= \sum_{k=1}^{n-1} d_k (2^n + 1) - \sum_{k=1}^{n-1} d_k (2^k + 2^{n-k})$$
$$= (2^n + 1) \sum_{k=1}^{n-1} d_k - \sum_{k=1}^{n-1} d_k (2^k + 2^{n-k})$$
$$= (2^n + 1)(a_n-a_1) - \sum_{k=1}^{n-1} d_k (2^k + 2^{n-k})$$

Suggesting we can do the remaining step in $O(n)$ time once we precompute $2^n$, $2^k-1$, $2^{n-k} - 1$.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n \log n)$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$ (technically)

_Explanation source: [original post](https://leetcode.com/problems/sum-of-subsequence-widths/solutions/7688486/)_

```python
def exp(x, y, mod):
    res = 1
    while y > 0:
        if y % 2 == 1:
            res *= x
            res %= mod
        x *= x
        x %= mod
        y >>= 1
    return res

mod = 10 ** 9 + 7
exps = [1]
for _ in range(100000):
    exps.append(exps[-1] << 1)
    exps[-1] %= mod

class Solution0891_SumOfSubsequenceWidths_Approach3:
    def sumSubseqWidths(self, nums: List[int]) -> int:
        nums.sort()
        n = len(nums)
        diffs = [nums[i + 1] - nums[i] for i in range(n - 1)]

        res = exps[n] + 1
        res *= (nums[-1] - nums[0])
        res %= mod
        for i in range(1, n):
            diffs[i - 1] *= (exps[i] + exps[n - i])
            diffs[i - 1] %= mod
        res -= sum(diffs)
        return res % mod
```

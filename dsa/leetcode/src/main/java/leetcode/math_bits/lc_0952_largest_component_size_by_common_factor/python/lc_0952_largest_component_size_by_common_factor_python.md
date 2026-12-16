[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #952 — Largest Component Size by Common Factor (Python)

## 📖 Problem Statement

You are given an integer array of unique positive integers `nums`. Consider the following graph:

  * There are `nums.length` nodes, labeled `nums[0]` to `nums[nums.length - 1]`,
  * There is an undirected edge between `nums[i]` and `nums[j]` if `nums[i]` and `nums[j]` share a common factor greater than `1`.



Return _the size of the largest connected component in the graph_.

**Example 1:**

![](../java/images/lc_0952_largest_component_size_by_common_factor_img1.png)
    
    
    **Input:** nums = [4,6,15,35]
    **Output:** 4
    

**Example 2:**

![](../java/images/lc_0952_largest_component_size_by_common_factor_img2.png)
    
    
    **Input:** nums = [20,50,9,63]
    **Output:** 2
    

**Example 3:**

![](../java/images/lc_0952_largest_component_size_by_common_factor_img3.png)
    
    
    **Input:** nums = [2,3,6,7,4,12,21,39]
    **Output:** 8
    

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `1 <= nums[i] <= 10^5`
  * All the values of `nums` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0952_LargestComponentSizeByCommonFactor_test.py`](../../../../../../test/python/math_bits/lc_0952_largest_component_size_by_common_factor/Solution0952_LargestComponentSizeByCommonFactor_test.py)

### 🐍 Python 1: Python3 | Sieve (SPF) + DSU | O(V log log V + n log V) | 630ms beats 89% — [`Solution0952_LargestComponentSizeByCommonFactor.py`](./Solution0952_LargestComponentSizeByCommonFactor.py)

#### 📝 Explanation

**Intuition**

Pairwise `gcd` is O(n²) and the edge set itself can be O(n²), so the edges must never be built. If `k` numbers share a prime `p`, add a node for `p` and hang all of them on it: a clique becomes a star, same components, `k` edges instead of `C(k,2)`.

**Approach**

- `spf[x]` = smallest prime factor of `x`. It's an ordinary sieve with one twist: only write into a slot that still holds its own value. Every `x` is reached first by its smallest prime factor, so the first write is the right one. With the table built once, factorizing is just `v //= spf[v]` until `v` hits 1 — O(log x) per number instead of O(√x) trial division.
- Union index `i` with node `-p` for every prime `p` the division walk produces. Indices are `>= 0` and prime nodes are `<= -2`, so they never collide. Repeated factors re-union the same pair, which is a no-op.
- Keep `parent` as a dict, not a list — then `if x not in parent: parent[x] = x` inside `find` creates the prime nodes on the fly, no preallocation or offset needed.
- Count roots over `range(n)` only, so the prime nodes never make it into the answer. `nums[i] == 1` factorizes into nothing and stays a component of size 1.

**Complexity**

- Time: `O(V log log V + n log V)`, `V = max(nums)`
- Space: `O(V + n)`

**Variant: key by value, not by index**

Values are unique here, so a value identifies its node just as well as an index does. Every key then becomes a number — positive for input values, negative for primes:

The same graph solves [1998. GCD Sort of an Array](https://leetcode.com/problems/gcd-sort-of-an-array/solutions/8505232/python3-same-graph-as-lc952-spf-sieve-un-t7ok/) — only the last line changes.

_Explanation source: [original post](https://leetcode.com/problems/largest-component-size-by-common-factor/solutions/8505164/)_

```python
class Solution0952_LargestComponentSizeByCommonFactor:
    def largestComponentSize(self, nums: List[int]) -> int:
        n = len(nums)

        M = max(nums) + 1
        spf = list(range(M))
        for i in range(2, isqrt(M) + 1):
            if spf[i] == i:
                for j in range(i * i, M, i):
                    if spf[j] == j:
                        spf[j] = i

        parent = {}

        def find(x):
            if x not in parent:
                parent[x] = x
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        def union(a, b):
            ra, rb = find(a), find(b)
            if ra != rb:
                parent[rb] = ra

        for i, v in enumerate(nums):
            while v > 1:
                union(i, -spf[v])
                v //= spf[v]

        return max(Counter(find(i) for i in range(n)).values())
```

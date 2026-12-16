[← Back to Trees & Tries](../../README.md)

# 🧩 #1409 — Queries on a Permutation With Key (Python)

## 📖 Problem Statement

Given the array `queries` of positive integers between `1` and `m`, you have to process all `queries[i]` (from `i=0` to `i=queries.length-1`) according to the following rules:

  * In the beginning, you have the permutation `P=[1,2,3,...,m]`.
  * For the current `i`, find the position of `queries[i]` in the permutation `P` (**indexing from 0**) and then move this at the beginning of the permutation `P`. Notice that the position of `queries[i]` in `P` is the result for `queries[i]`.



Return an array containing the result for the given `queries`.

**Example 1:**
    
    
    **Input:** queries = [3,1,2,1], m = 5
    **Output:** [2,1,2,1] 
    **Explanation:** The queries are processed as follow: 
    For i=0: queries[i]=3, P=[1,2,3,4,5], position of 3 in P is **2** , then we move 3 to the beginning of P resulting in P=[3,1,2,4,5]. 
    For i=1: queries[i]=1, P=[3,1,2,4,5], position of 1 in P is **1** , then we move 1 to the beginning of P resulting in P=[1,3,2,4,5]. 
    For i=2: queries[i]=2, P=[1,3,2,4,5], position of 2 in P is **2** , then we move 2 to the beginning of P resulting in P=[2,1,3,4,5]. 
    For i=3: queries[i]=1, P=[2,1,3,4,5], position of 1 in P is **1** , then we move 1 to the beginning of P resulting in P=[1,2,3,4,5]. 
    Therefore, the array containing the result is [2,1,2,1].  
    

**Example 2:**
    
    
    **Input:** queries = [4,1,2,2], m = 4
    **Output:** [3,1,2,0]
    

**Example 3:**
    
    
    **Input:** queries = [7,5,5,8,3], m = 8
    **Output:** [6,5,0,7,5]
    

**Constraints:**

  * `1 <= m <= 10^3`
  * `1 <= queries.length <= m`
  * `1 <= queries[i] <= m`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1409_QueriesOnAPermutationWithKey_test.py`](../../../../../../test/python/trees/lc_1409_queries_on_a_permutation_with_key/Solution1409_QueriesOnAPermutationWithKey_test.py)

### 🐍 Python 1: Modified Fenwick Tree — [`Solution1409_QueriesOnAPermutationWithKey.py`](./Solution1409_QueriesOnAPermutationWithKey.py)

#### 📝 Explanation

**Intuition**

**Approach**

I'm improving on Alex's solution by initializing the Fenwick tree in $O(n)$ time instead of $O(n \log n)$ time and by also using less space for the Fenwick tree.

**Complexity**

- Time complexity: $$(O(n \log n))$$
Each query takes $$O(\log n)$$ and there are $n$ queries.

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/queries-on-a-permutation-with-key/solutions/7114797/)_

```python
class Fenwick:
    def __init__(self, m):
        self.arr = [0] * (m * 2 + 1)
        for i in range(m):
            idx = i + 1 + m
            self.arr[idx] += 1
            immediate_parent = idx + (idx & -idx)
            if immediate_parent < len(self.arr):
                self.arr[immediate_parent] += self.arr[idx]

    def add(self, i, a):
        while i < len(self.arr):
            self.arr[i] += a
            i += i & -i

    def sum(self, i):
        total = 0
        while i > 0:
            total += self.arr[i]
            i -= i & -i
        return total

class Solution1409_QueriesOnAPermutationWithKey:
    def processQueries(self, queries: List[int], m: int) -> List[int]:
        vimap = {}
        fenwick = Fenwick(m)
        ans = []
        for i in range(1, m + 1):
            vimap[i] = i + m
        curr = m
        for i, query in enumerate(queries):
            idx = vimap[query]
            ans.append(fenwick.sum(idx) - 1)
            fenwick.add(idx, -1)
            vimap[query] = curr
            fenwick.add(curr, 1)
            curr -= 1
        return ans
```

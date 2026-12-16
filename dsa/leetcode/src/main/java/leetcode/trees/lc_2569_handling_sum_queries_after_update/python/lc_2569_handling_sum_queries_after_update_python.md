[← Back to Trees & Tries](../../README.md)

# 🧩 #2569 — Handling Sum Queries After Update (Python)

## 📖 Problem Statement

You are given two **0-indexed** arrays `nums1` and `nums2` and a 2D array `queries` of queries. There are three types of queries:

  1. For a query of type 1, `queries[i] = [1, l, r]`. Flip the values from `0` to `1` and from `1` to `0` in `nums1` from index `l` to index `r`. Both `l` and `r` are **0-indexed**.
  2. For a query of type 2, `queries[i] = [2, p, 0]`. For every index `0 <= i < n`, set `nums2[i] = nums2[i] + nums1[i] * p`.
  3. For a query of type 3, `queries[i] = [3, 0, 0]`. Find the sum of the elements in `nums2`.



Return _an array containing all the answers to the third type queries._

**Example 1:**
    
    
    **Input:** nums1 = [1,0,1], nums2 = [0,0,0], queries = [[1,1,1],[2,1,0],[3,0,0]]
    **Output:** [3]
    **Explanation:** After the first query nums1 becomes [1,1,1]. After the second query, nums2 becomes [1,1,1], so the answer to the third query is 3. Thus, [3] is returned.
    

**Example 2:**
    
    
    **Input:** nums1 = [1], nums2 = [5], queries = [[2,0,0],[3,0,0]]
    **Output:** [5]
    **Explanation:** After the first query, nums2 remains [5], so the answer to the second query is 5. Thus, [5] is returned.
    

**Constraints:**

  * `1 <= nums1.length,nums2.length <= 10^5`
  * `nums1.length = nums2.length`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length = 3`
  * `0 <= l <= r <= nums1.length - 1`
  * `0 <= p <= 10^6`
  * `0 <= nums1[i] <= 1`
  * `0 <= nums2[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2569_HandlingSumQueriesAfterUpdate_test.py`](../../../../../../test/python/trees/lc_2569_handling_sum_queries_after_update/Solution2569_HandlingSumQueriesAfterUpdate_test.py)

### 🐍 Python 1: Segment Tree - lazy propagation — [`Solution2569_HandlingSumQueriesAfterUpdate.py`](./Solution2569_HandlingSumQueriesAfterUpdate.py)

```python
class Seg:
    def __init__(self, n):
        self.n = n
        self.T = [None]*(4*n)
        self.lazy = [False]*(4*n)

    def build(self, P, node=1, l=0, r=None):
        if r is None: r = self.n - 1

        if l == r:
            self.T[node] = P[r + 1] - P[l]
        else:
            mid = (l + r)//2
            self.T[node] = self.build(P, node*2, l, mid) + self.build(P, node*2+1, mid+1, r)
        return self.T[node]

    def update(self, ql, qr, node=1, l=0, r=None):
        if r is None: r = self.n - 1

        if self.lazy[node]:
            self.push(node, l, r)

        if qr < l or r < ql:
            return self.T[node]

        if ql <= l <= r <= qr:
            self.push(node, l, r)
            return self.T[node]

        mid = (l + r)//2
        self.T[node] = self.update(ql, qr, node*2, l, mid) + self.update(ql, qr, node*2+1, mid+1, r)
        return self.T[node]

    def push(self, node, l, r):
        self.T[node] = r - l + 1 - self.T[node]
        self.lazy[node] = False
        if l != r:
            self.lazy[node*2]   = not self.lazy[node*2]
            self.lazy[node*2+1] = not self.lazy[node*2+1]

    def count(self):
        return self.T[1]

class Solution2569_HandlingSumQueriesAfterUpdate:
    def handleQuery(self, nums1: List[int], nums2: List[int], queries: List[List[int]]) -> List[int]:
        P = list(itertools.accumulate(nums1, initial=0))
        seg = Seg(len(nums1))
        seg.build(P)

        total = sum(nums2)
        res = []
        for q in queries:
            if q[0] == 1:
                _, l, r = q
                seg.update(l, r)
            elif q[0] == 2:
                _, p, __ = q
                total += seg.count()*p
            else:
                res.append(total)
        return res
```

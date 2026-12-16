[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1627 — Graph Connectivity With Threshold (Python)

## 📖 Problem Statement

We have `n` cities labeled from `1` to `n`. Two different cities with labels `x` and `y` are directly connected by a bidirectional road if and only if `x` and `y` share a common divisor **strictly greater** than some `threshold`. More formally, cities with labels `x` and `y` have a road between them if there exists an integer `z` such that all of the following are true:

  * `x % z == 0`,
  * `y % z == 0`, and
  * `z > threshold`.



Given the two integers, `n` and `threshold`, and an array of `queries`, you must determine for each `queries[i] = [a_i, b_i]` if cities `a_i` and `b_i` are connected directly or indirectly. (i.e. there is some path between them).

Return _an array_`answer` _, where_`answer.length == queries.length` _and_`answer[i]`_is_`true` _if for the_`i^th` _query, there is a path between_`a_i` _and_`b_i` _, or_`answer[i]`_is_`false` _if there is no path._

**Example 1:**

![](../java/images/lc_1627_graph_connectivity_with_threshold_img1.jpg)
    
    
    **Input:** n = 6, threshold = 2, queries = [[1,4],[2,5],[3,6]]
    **Output:** [false,false,true]
    **Explanation:** The divisors for each number:
    1:   1
    2:   1, 2
    3:   1, _3_
    4:   1, 2, _4_
    5:   1, _5_
    6:   1, 2, _3_ , _6_
    Using the underlined divisors above the threshold, only cities 3 and 6 share a common divisor, so they are the
    only ones directly connected. The result of each query:
    [1,4]   1 is not connected to 4
    [2,5]   2 is not connected to 5
    [3,6]   3 is connected to 6 through path 3--6
    

**Example 2:**

![](../java/images/lc_1627_graph_connectivity_with_threshold_img2.jpg)
    
    
    **Input:** n = 6, threshold = 0, queries = [[4,5],[3,4],[3,2],[2,6],[1,3]]
    **Output:** [true,true,true,true,true]
    **Explanation:** The divisors for each number are the same as the previous example. However, since the threshold is 0,
    all divisors can be used. Since all numbers share 1 as a divisor, all cities are connected.
    

**Example 3:**

![](../java/images/lc_1627_graph_connectivity_with_threshold_img3.jpg)
    
    
    **Input:** n = 5, threshold = 1, queries = [[4,5],[4,5],[3,2],[2,3],[3,4]]
    **Output:** [false,false,false,false,false]
    **Explanation:** Only cities 2 and 4 share a common divisor 2 which is strictly greater than the threshold 1, so they are the only ones directly connected.
    Please notice that there can be multiple queries for the same pair of nodes [x, y], and that the query [x, y] is equivalent to the query [y, x].
    

**Constraints:**

  * `2 <= n <= 10^4`
  * `0 <= threshold <= n`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `1 <= a_i, b_i <= cities`
  * `a_i != b_i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1627_GraphConnectivityWithThreshold_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1627_graph_connectivity_with_threshold/Solution1627_GraphConnectivityWithThreshold_Approach1_test.py) · [`Solution1627_GraphConnectivityWithThreshold_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1627_graph_connectivity_with_threshold/Solution1627_GraphConnectivityWithThreshold_Approach2_test.py)

### 🐍 Python 1: Union-Find: Graph Connectivity with Divisor Threshold — [`Solution1627_GraphConnectivityWithThreshold_Approach1.py`](./Solution1627_GraphConnectivityWithThreshold_Approach1.py)

```python
class Solution1627_GraphConnectivityWithThreshold_Approach1:
    def areConnected(self, n: int, threshold: int, queries: List[List[int]]) -> List[bool]:
        parent = [i for i in range(n + 1)]
        rank = [1] * (n + 1)

        def find(n):
            res = n
            while res != parent[res]:
                parent[res] = parent[parent[res]]
                res = parent[res]
            return res

        def union(z, m):
            p1, p2 = find(z), find(m)

            if p1 == p2:
                return False

            if rank[p1] > rank[p2]:
                parent[p2] = p1
                rank[p1] += rank[p2]
            else:
                parent[p1] = p2
                rank[p2] += rank[p1]

            return True


        for z in range(threshold + 1, n + 1):
            for m in range(2 * z, n + 1, z):
                union(z, m)

        ans = []
        for x, y in queries:
            ans.append(find(x) == find(y))
        return ans
```

### 🐍 Python 2: Graph Connectivity With Threshold — [`Solution1627_GraphConnectivityWithThreshold_Approach2.py`](./Solution1627_GraphConnectivityWithThreshold_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/graph-connectivity-with-threshold/solutions/8098332/)_

```python
class UnionFind:

    def __init__(self, n: int):
        self.root = list(range(n))
        self.rank = [1 for _ in range(n)]

    def find(self, x: int) -> int:
        if self.root[x] != x: self.root[x] = self.find(self.root[x])
        return self.root[x]

    def union(self, x: int, y: int) -> None:
        rootx, rooty = self.find(x), self.find(y)
        if rootx == rooty: return
        if self.rank[rootx] > self.rank[rooty]: self.root[rooty] = rootx
        elif self.rank[rootx] < self.rank[rooty]: self.root[rootx] = rooty
        else:
            self.root[rooty] = rootx
            self.rank[rootx] += 1

    def is_connected(self, x: int, y: int) -> bool:
        return self.find(x) == self.find(y)


class Solution1627_GraphConnectivityWithThreshold_Approach2:
    def areConnected(self, n: int, threshold: int, queries: List[List[int]]) -> List[bool]:
        uf =  UnionFind(n + 1)
        for z in range(threshold + 1, n + 1):
            for x in range(z + z, n + 1, z): uf.union(z, x)

        return [uf.is_connected(x, y) for x, y in queries]
```

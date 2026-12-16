[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1722 — Minimize Hamming Distance After Swap Operations (Python)

## 📖 Problem Statement

You are given two integer arrays, `source` and `target`, both of length `n`. You are also given an array `allowedSwaps` where each `allowedSwaps[i] = [a_i, b_i]` indicates that you are allowed to swap the elements at index `a_i` and index `b_i` **(0-indexed)** of array `source`. Note that you can swap elements at a specific pair of indices **multiple** times and in **any** order.

The **Hamming distance** of two arrays of the same length, `source` and `target`, is the number of positions where the elements are different. Formally, it is the number of indices `i` for `0 <= i <= n-1` where `source[i] != target[i]` **(0-indexed)**.

Return _the**minimum Hamming distance** of _`source` _and_`target` _after performing**any** amount of swap operations on array _`source` _._

**Example 1:**
    
    
    **Input:** source = [1,2,3,4], target = [2,1,4,5], allowedSwaps = [[0,1],[2,3]]
    **Output:** 1
    **Explanation:** source can be transformed the following way:
    - Swap indices 0 and 1: source = [_2_ ,_1_ ,3,4]
    - Swap indices 2 and 3: source = [2,1,_4_ ,_3_]
    The Hamming distance of source and target is 1 as they differ in 1 position: index 3.
    

**Example 2:**
    
    
    **Input:** source = [1,2,3,4], target = [1,3,2,4], allowedSwaps = []
    **Output:** 2
    **Explanation:** There are no allowed swaps.
    The Hamming distance of source and target is 2 as they differ in 2 positions: index 1 and index 2.
    

**Example 3:**
    
    
    **Input:** source = [5,1,2,4,3], target = [1,5,4,2,3], allowedSwaps = [[0,4],[4,2],[1,3],[1,4]]
    **Output:** 0
    

**Constraints:**

  * `n == source.length == target.length`
  * `1 <= n <= 10^5`
  * `1 <= source[i], target[i] <= 10^5`
  * `0 <= allowedSwaps.length <= 10^5`
  * `allowedSwaps[i].length == 2`
  * `0 <= a_i, b_i <= n - 1`
  * `a_i != b_i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach1_test.py`](../../../../../../test/python/arrays/lc_1722_minimize_hamming_distance_after_swap_operations/Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach1_test.py) · [`Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach2_test.py`](../../../../../../test/python/arrays/lc_1722_minimize_hamming_distance_after_swap_operations/Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach2_test.py) · [`Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach3_test.py`](../../../../../../test/python/arrays/lc_1722_minimize_hamming_distance_after_swap_operations/Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach1.py`](./Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach1.py)

```python
class UnionFind:
    def __init__(self, n):
        self.fa = list(range(n))
        self.rank = [0] * n

    def find(self, x):
        if self.fa[x] != x:
            self.fa[x] = self.find(self.fa[x])
        return self.fa[x]

    def union(self, x, y):
        x = self.find(x)
        y = self.find(y)
        if x == y:
            return
        if self.rank[x] < self.rank[y]:
            x, y = y, x
        self.fa[y] = x
        if self.rank[x] == self.rank[y]:
            self.rank[x] += 1


class Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach1:
    def minimumHammingDistance(
        self,
        source: List[int],
        target: List[int],
        allowedSwaps: List[List[int]],
    ) -> int:
        n = len(source)
        uf = UnionFind(n)
        for a, b in allowedSwaps:
            uf.union(a, b)

        sets = defaultdict(lambda: defaultdict(int))
        for i in range(n):
            f = uf.find(i)
            sets[f][source[i]] += 1

        ans = 0
        for i in range(n):
            f = uf.find(i)
            if sets[f][target[i]] > 0:
                sets[f][target[i]] -= 1
            else:
                ans += 1
        return ans
```

### 🐍 Python 2: solved using DSU | video solution available — [`Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach2.py`](./Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach2.py)

#### 📝 Explanation

**Intuition**

Steps:
1. these swaps are transitive that is if we can swap a and b, b and c then we can swap a and c also
2.so first of all make components of all the elements of allowedswaps array
3. then in these connected components we can swap any element freely
4. group these connected components
5. then process each group
take all the elements from the source array present at the indices of the group and make a frequency map
then take each element from the target array present at these indices
if element present in frequency map and freq>0 => match
else mismatch => hamming

_Explanation source: [original post](https://leetcode.com/problems/minimize-hamming-distance-after-swap-operations/solutions/8020893/)_

```python
class Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach2:
    def minimumHammingDistance(self, source: List[int], target: List[int], allowedSwaps: List[List[int]]) -> int:
        n = len(source)

        parent = list(range(n))
        rank = [0] * n

        def find(x):
            if parent[x] != x:
                parent[x] = find(parent[x])
            return parent[x]

        def unite(a, b):
            pa, pb = find(a), find(b)
            if pa == pb:
                return

            if rank[pa] < rank[pb]:
                pa, pb = pb, pa

            parent[pb] = pa
            if rank[pa] == rank[pb]:
                rank[pa] += 1

        for a, b in allowedSwaps:
            unite(a, b)

        from collections import defaultdict

        groups = defaultdict(list)
        for i in range(n):
            groups[find(i)].append(i)

        ans = 0

        for idxs in groups.values():
            freq = {}

            for i in idxs:
                freq[source[i]] = freq.get(source[i], 0) + 1

            for i in idxs:
                if freq.get(target[i], 0) > 0:
                    freq[target[i]] -= 1
                else:
                    ans += 1

        return ans
```

### 🐍 Python 3: ✅ Five Simple Lines of Code — [`Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach3.py`](./Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach3.py)

#### 📝 Explanation

**Code #1.1 - Solution**

Time complexity: ~$$O(n*log(n))$$. Space complexity: $$O(n)$$.

**Code #1.2 - Union-Find Implementation**

**Code #2**

_Explanation source: [original post](https://leetcode.com/problems/minimize-hamming-distance-after-swap-operations/solutions/8029654/)_

```python
class Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach3:
    def minimumHammingDistance(self, s: List[int], t: List[int], sw: List[List[int]]) -> int:
        uf,zz = UnionFind(),defaultdict(Counter)
        for i,j in sw: uf.union(i,j)

        for i,v in enumerate(s): zz[uf.find(i)][v] += 1
        for i,v in enumerate(t): zz[p:=uf.find(i)][v] -= zz[p][v]>0

        return sum(z.total() for z in zz.values())
```

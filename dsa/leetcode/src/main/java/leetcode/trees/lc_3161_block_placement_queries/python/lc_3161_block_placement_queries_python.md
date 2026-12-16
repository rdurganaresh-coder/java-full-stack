[← Back to Trees & Tries](../../README.md)

# 🧩 #3161 — Block Placement Queries (Python)

## 📖 Problem Statement

There exists an infinite number line, with its origin at 0 and extending towards the **positive** x-axis.

You are given a 2D array `queries`, which contains two types of queries:

  1. For a query of type 1, `queries[i] = [1, x]`. Build an obstacle at distance `x` from the origin. It is guaranteed that there is **no** obstacle at distance `x` when the query is asked.
  2. For a query of type 2, `queries[i] = [2, x, sz]`. Check if it is possible to place a block of size `sz` _anywhere_ in the range `[0, x]` on the line, such that the block **entirely** lies in the range `[0, x]`. A block **cannot** be placed if it intersects with any obstacle, but it may touch it. Note that you do**not** actually place the block. Queries are separate.



Return a boolean array `results`, where `results[i]` is `true` if you can place the block specified in the `i^th` query of type 2, and `false` otherwise.

**Example 1:**

**Input:** queries = [[1,2],[2,3,3],[2,3,1],[2,2,2]]

**Output:** [false,true,true]

**Explanation:**

**![](../java/images/lc_3161_block_placement_queries_img1.png)**

For query 0, place an obstacle at `x = 2`. A block of size at most 2 can be placed before `x = 3`.

**Example 2:**

**Input:** queries = [[1,7],[2,7,6],[1,2],[2,7,5],[2,7,6]]

**Output:** [true,true,false]

**Explanation:**

**![](../java/images/lc_3161_block_placement_queries_img2.png)**

  * Place an obstacle at `x = 7` for query 0. A block of size at most 7 can be placed before `x = 7`.
  * Place an obstacle at `x = 2` for query 2. Now, a block of size at most 5 can be placed before `x = 7`, and a block of size at most 2 before `x = 2`.



**Constraints:**

  * `1 <= queries.length <= 15 * 10^4`
  * `2 <= queries[i].length <= 3`
  * `1 <= queries[i][0] <= 2`
  * `1 <= x, sz <= min(5 * 10^4, 3 * queries.length)`
  * The input is generated such that for queries of type 1, no obstacle exists at distance `x` when the query is asked.
  * The input is generated such that there is at least one query of type 2.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3161_BlockPlacementQueries_Approach1_test.py`](../../../../../../test/python/trees/lc_3161_block_placement_queries/Solution3161_BlockPlacementQueries_Approach1_test.py) · [`Solution3161_BlockPlacementQueries_Approach2_test.py`](../../../../../../test/python/trees/lc_3161_block_placement_queries/Solution3161_BlockPlacementQueries_Approach2_test.py) · [`Solution3161_BlockPlacementQueries_Approach3_test.py`](../../../../../../test/python/trees/lc_3161_block_placement_queries/Solution3161_BlockPlacementQueries_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3161_BlockPlacementQueries_Approach1.py`](./Solution3161_BlockPlacementQueries_Approach1.py)

```python
class Solution3161_BlockPlacementQueries_Approach1:
    def __init__(self):
        self.seg = []
        self.st = SortedList()
        self.mx = 50000

    def update(self, idx: int, val: int, p: int, l: int, r: int) -> None:
        if l == r:
            self.seg[p] = val
            return

        mid = (l + r) >> 1
        if idx <= mid:
            self.update(idx, val, p << 1, l, mid)
        else:
            self.update(idx, val, p << 1 | 1, mid + 1, r)

        self.seg[p] = max(self.seg[p << 1], self.seg[p << 1 | 1])

    def query(self, L: int, R: int, p: int, l: int, r: int) -> int:
        if L <= l and r <= R:
            return self.seg[p]

        mid = (l + r) >> 1
        res = 0
        if L <= mid:
            res = max(res, self.query(L, R, p << 1, l, mid))
        if R > mid:
            res = max(res, self.query(L, R, p << 1 | 1, mid + 1, r))

        return res

    def getResults(self, queries: List[List[int]]) -> List[bool]:
        self.mx = 50000
        self.seg = [0] * (self.mx << 2)
        self.st = SortedList([0, self.mx])
        self.update(self.mx, self.mx, 1, 0, self.mx)
        ans = []

        for q in queries:
            if q[0] == 1:
                x = q[1]
                idx = min(len(self.st) - 1, self.st.bisect_right(x))

                r = self.st[idx]
                l = self.st[idx - 1] if idx > 0 else self.st[0]
                self.update(x, x - l, 1, 0, self.mx)
                self.update(r, r - x, 1, 0, self.mx)
                self.st.add(x)
            else:
                x, sz = q[1], q[2]
                idx = min(len(self.st) - 1, self.st.bisect_right(x))
                pre = self.st[0] if idx == 0 else self.st[idx - 1]

                max_space = max(x - pre, self.query(0, pre, 1, 0, self.mx))
                ans.append(max_space >= sz)

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3161_BlockPlacementQueries_Approach2.py`](./Solution3161_BlockPlacementQueries_Approach2.py)

```python
class Solution3161_BlockPlacementQueries_Approach2:
    def getResults(self, queries: List[List[int]]) -> List[bool]:
        mx = 50000

        st = SortedList([0, mx])
        for q in queries:
            if q[0] == 1:
                st.add(q[1])

        bt = [0] * (mx + 1)

        def update(x: int, v: int) -> None:
            while x < len(bt):
                if v > bt[x]:
                    bt[x] = v
                x += x & -x

        def query(x: int) -> int:
            res = 0
            while x > 0:
                if bt[x] > res:
                    res = bt[x]
                x -= x & -x
            return res

        pre = 0
        for x in st:
            if x == 0:
                continue
            update(x, x - pre)
            pre = x

        ans = []
        for q in reversed(queries):
            if q[0] == 2:
                x, sz = q[1], q[2]
                idx = st.bisect_left(x)
                if idx < len(st) and st[idx] == x:
                    pre_val = x
                else:
                    pre_val = st[idx - 1]
                max_space = query(pre_val)
                max_space = max(max_space, x - pre_val)
                ans.append(max_space >= sz)
            else:
                x = q[1]
                idx = st.bisect_left(x)
                pre_val = st[idx - 1]
                nxt = st[idx + 1]
                update(nxt, nxt - pre_val)
                st.discard(x)

        return ans[::-1]
```

### 🐍 Python 3: Reverse Processing with Segment Tree on Gaps | video solution available — [`Solution3161_BlockPlacementQueries_Approach3.py`](./Solution3161_BlockPlacementQueries_Approach3.py)

#### 📝 Explanation

**Intuition**

steps:
1. for type 2 query [2, x, sz] we need to find a gap of size atleast sz in the range [0,x]
2. and we process the queries in the backward direction because adding an obstacle split the gap between two obstacles which is hard to handle, so when we process in backward direction then instead of adding we remove an obstacle and then we need to merge the gaps which is easier for us
- example: 0----2----7 lets say we remove obstacle 2 then we need to merge gap 2(between 0 and 2) and gap 5 (between 2 and 7)
3. so we use segment tree bcz in type 2 query we need to find gap in range [0,x].
- so in segment tree we store gaps between obstacles and every node store the maximum gap in its range
- and when we query we get the maximum gap in that range
4. Processing a type 2 query = [2, x, sz]:
suppose we have obstacles at {0,2,7}, 0---2----7 so we have
gap[2]=2
gap[7]=5
and let say our query is [2,6,4]
- Find the last obstacle ≤ x
so last obstacle <=6 is 2
- Get the largest complete gap in the segment tree in range [0, prevObstacle]
so largest gap in range [0,2] = 2
- Consider the tail interval
0---2-----7 and we have find the gap in range [0,2] but we have left 2 to 6 which is the tail interval, so tail = 6-2 = 4
best = max(2,4) = 4
- Check feasibility
if best>=sz then true else false
5. processing a type 1 query [1,x],
suppose we have obstacles at {0,2,7} and we have to remove obstacle 2
- processing backwards so it becomes remove obstacle x
- Find neighbors (leftpos and rightpos)
leftpos = 0 and rightpos = 7
- Remove the gap ending at x, gap[x] = 0
gap[2] = 0 in the segment tree
- Create the merged gap
0---2----7, so earlier gap[7] = 5 but after removing 2 gap[7] = 7
gap[rightpos] = rightpos-leftpos
- Remove obstacle from set

_Explanation source: [original post](https://leetcode.com/problems/block-placement-queries/solutions/8301844/)_

```python
class Solution3161_BlockPlacementQueries_Approach3:

    MAXX = 50000

    def __init__(self):
        self.seg = [0] * (4 * (self.MAXX + 1))

    def update(self, node, l, r, idx, val):
        if l == r:
            self.seg[node] = val
            return

        mid = (l + r) // 2

        if idx <= mid:
            self.update(2 * node, l, mid, idx, val)
        else:
            self.update(2 * node + 1, mid + 1, r, idx, val)

        self.seg[node] = max(
            self.seg[2 * node],
            self.seg[2 * node + 1]
        )

    def query(self, node, l, r, ql, qr):
        if ql > r or qr < l:
            return 0

        if ql <= l and r <= qr:
            return self.seg[node]

        mid = (l + r) // 2

        return max(
            self.query(2 * node, l, mid, ql, qr),
            self.query(2 * node + 1, mid + 1, r, ql, qr)
        )

    def getResults(self, queries: List[List[int]]) -> List[bool]:

        obstacles = SortedSet([0])

        # Build final obstacle configuration
        for q in queries:
            if q[0] == 1:
                obstacles.add(q[1])

        pos = list(obstacles)

        # gap[pos[i]] = pos[i] - pos[i-1]
        for i in range(1, len(pos)):
            self.update(1,0,self.MAXX,pos[i],pos[i] - pos[i - 1])

        ans = []

        for i in range(len(queries) - 1, -1, -1):

            if queries[i][0] == 2:

                x = queries[i][1]
                sz = queries[i][2]

                idx = obstacles.bisect_right(x) - 1
                prev_obstacle = obstacles[idx]

                best = self.query(1,0,self.MAXX,0,prev_obstacle)
                best = max(best, x - prev_obstacle)

                ans.append(best >= sz)

            else:

                x = queries[i][1]

                idx = obstacles.index(x)
                left_pos = obstacles[idx - 1]

                # remove gap ending at x
                self.update(1,0,self.MAXX,x,0)

                if idx + 1 < len(obstacles):
                    right_pos = obstacles[idx + 1]
                    # merge gaps
                    self.update(1,0,self.MAXX,right_pos,right_pos - left_pos)

                obstacles.remove(x)

        return ans[::-1]
```

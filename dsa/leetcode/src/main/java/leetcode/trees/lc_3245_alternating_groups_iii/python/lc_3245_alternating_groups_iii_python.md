[← Back to Trees & Tries](../../README.md)

# 🧩 #3245 — Alternating Groups III (Python)

## 📖 Problem Statement

There are some red and blue tiles arranged circularly. You are given an array of integers `colors` and a 2D integers array `queries`.

The color of tile `i` is represented by `colors[i]`:

  * `colors[i] == 0` means that tile `i` is **red**.
  * `colors[i] == 1` means that tile `i` is **blue**.



An **alternating** group is a contiguous subset of tiles in the circle with **alternating** colors (each tile in the group except the first and last one has a different color from its **adjacent** tiles in the group).

You have to process queries of two types:

  * `queries[i] = [1, size_i]`, determine the count of **alternating** groups with size `size_i`.
  * `queries[i] = [2, index_i, color_i]`, change `colors[index_i]` to `color_i`.



Return an array `answer` containing the results of the queries of the first type _in order_.

**Note** that since `colors` represents a **circle** , the **first** and the **last** tiles are considered to be next to each other.

**Example 1:**

**Input:** colors = [0,1,1,0,1], queries = [[2,1,0],[1,4]]

**Output:** [2]

**Explanation:**

**![](../java/images/lc_3245_alternating_groups_iii_img1.png)**

First query:

Change `colors[1]` to 0.

![](../java/images/lc_3245_alternating_groups_iii_img2.png)

Second query:

Count of the alternating groups with size 4:

![](../java/images/lc_3245_alternating_groups_iii_img3.png)![](../java/images/lc_3245_alternating_groups_iii_img4.png)

**Example 2:**

**Input:** colors = [0,0,1,0,1,1], queries = [[1,3],[2,3,0],[1,5]]

**Output:** [2,0]

**Explanation:**

![](../java/images/lc_3245_alternating_groups_iii_img5.png)

First query:

Count of the alternating groups with size 3:

![](../java/images/lc_3245_alternating_groups_iii_img6.png)![](../java/images/lc_3245_alternating_groups_iii_img7.png)

Second query: `colors` will not change.

Third query: There is no alternating group with size 5.

**Constraints:**

  * `4 <= colors.length <= 5 * 10^4`
  * `0 <= colors[i] <= 1`
  * `1 <= queries.length <= 5 * 10^4`
  * `queries[i][0] == 1` or `queries[i][0] == 2`
  * For all `i` that: 
    * `queries[i][0] == 1`: `queries[i].length == 2`, `3 <= queries[i][1] <= colors.length - 1`
    * `queries[i][0] == 2`: `queries[i].length == 3`, `0 <= queries[i][1] <= colors.length - 1`, `0 <= queries[i][2] <= 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3245_AlternatingGroupsIii_test.py`](../../../../../../test/python/trees/lc_3245_alternating_groups_iii/Solution3245_AlternatingGroupsIii_test.py)

### 🐍 Python 1: Implementation Disaster [NO AI] — [`Solution3245_AlternatingGroupsIii.py`](./Solution3245_AlternatingGroupsIii.py)

```python
class Node:
    def __init__(self):
        self.tot = 0
        self.cnt = 0

class Seg:
    def __init__(self, lengthCounts):
        self.lengthCounts = lengthCounts
        self.maxLength = len(lengthCounts) - 1
        self.tree = [None] * (4 * self.maxLength)
        self._build(0, self.maxLength, 1)

    def _build(self, tl, tr, nodeI):
        if tl == tr:
            self.tree[nodeI] = self._makeLeaf(tl, self.lengthCounts[tl])
            return
        tm = (tl + tr) // 2
        self._build(tl, tm, 2 * nodeI)
        self._build(tm + 1, tr, 2 * nodeI + 1)
        self._pull(nodeI)

    def _pull(self, nodeI):
        self.tree[nodeI] = self._agg(self.tree[2 * nodeI], self.tree[2 * nodeI + 1])

    def _agg(self, left, right):
        node = Node()
        node.tot = left.tot + right.tot
        node.cnt = left.cnt + right.cnt
        return node

    def _makeLeaf(self, length, count):
        node = Node()
        node.cnt = count
        node.tot = count * length
        return node

    def pointAdd(self, length, delta):
        self._pointAdd(length, delta, 0, self.maxLength, 1)

    def _pointAdd(self, length, delta, tl, tr, nodeI):
        if tl == tr:
            node = self.tree[nodeI]
            node.cnt += delta
            node.tot += (delta * length)
            return
        tm = (tl + tr) // 2
        if length <= tm:
            self._pointAdd(length, delta, tl, tm, 2 * nodeI)
        else:
            self._pointAdd(length, delta, tm + 1, tr, 2 * nodeI + 1)
        self._pull(nodeI)

    def rangeQuery(self, lengthLow, lengthHigh):
        return self._rangeQuery(lengthLow, lengthHigh, 0, self.maxLength, 1)

    def _rangeQuery(self, lengthLow, lengthHigh, tl, tr, nodeI):
        # fully inside
        if lengthLow <= tl and lengthHigh >= tr:
            return self.tree[nodeI]
        # oob
        if lengthHigh < tl or lengthLow > tr:
            node = Node()
            node.cnt = 0
            node.tot = 0
            return node
        # partial
        tm = (tl + tr) // 2
        left = self._rangeQuery(lengthLow, lengthHigh, tl, tm, 2 * nodeI)
        right = self._rangeQuery(lengthLow, lengthHigh, tm + 1, tr, 2 * nodeI + 1)
        return self._agg(left, right)

class Solution3245_AlternatingGroupsIii:
    def numberOfAlternatingGroups(self, colors: List[int], queries: List[List[int]]) -> List[int]:
        n = len(colors)
        lengths = [0] * (n + 1)
        sl = SortedList() # holds starts of runs
        for i in range(n):
            if colors[(i - 1) % n] == colors[i]:
                sl.add(i)
        for i in range(len(sl)):
            start = sl[i]
            nextStart = sl[(i + 1) % len(sl)]
            length = (nextStart - start - 1) % n + 1
            lengths[length] += 1

        st = Seg(lengths)

        res = []

        for query in queries:
            if len(query) == 2:
                _, size = query
                if not sl:
                    res.append(n)
                    continue
                node = st.rangeQuery(size, n)
                surplus = node.tot - (node.cnt * size)
                answer = node.cnt + surplus
                res.append(answer)

            else:
                _, index, color = query
                if colors[index] == color:
                    continue

                colors[index] = color

                for position in (index, (index + 1) % n):
                    if position not in sl:
                        if not sl:
                            st.pointAdd(n, 1)
                            sl.add(position)
                            continue

                        # find biggest number < position, "start"
                        pos = sl.bisect_right(position)
                        start = sl[pos - 1]
                        nextStart = sl[pos % len(sl)]

                        width = (nextStart - start - 1) % n + 1
                        leftWidth = (position - start - 1) % n + 1
                        rightWidth = width - leftWidth

                        st.pointAdd(width, -1)
                        st.pointAdd(leftWidth, 1)
                        st.pointAdd(rightWidth, 1)

                        sl.add(position)

                    else:
                        sl.remove(position)
                        if not sl:
                            st.pointAdd(n, -1)
                        else:
                            pos = sl.bisect_right(position)
                            start = sl[pos - 1]
                            nextStart = sl[pos % len(sl)]

                            leftWidth = (position - start - 1) % n + 1
                            rightWidth = (nextStart - position - 1) % n + 1

                            st.pointAdd(leftWidth, -1)
                            st.pointAdd(rightWidth, -1)
                            st.pointAdd(leftWidth + rightWidth, 1)

        return res
```

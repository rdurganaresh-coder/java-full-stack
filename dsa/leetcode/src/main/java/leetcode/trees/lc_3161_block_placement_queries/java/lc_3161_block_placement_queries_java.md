<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3161 — Block Placement Queries

### *Trees & Tries · Array, Binary Search, Binary Indexed Tree, Segment Tree, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3161** | 🔴 Hard | Array, Binary Search, Binary Indexed Tree, Segment Tree, Ordered Set | [`Solution3161_BlockPlacementQueries_Approach1.java`](./Solution3161_BlockPlacementQueries_Approach1.java) · [`Solution3161_BlockPlacementQueries_Approach2.java`](./Solution3161_BlockPlacementQueries_Approach2.java) · [`Solution3161_BlockPlacementQueries_Approach3.java`](./Solution3161_BlockPlacementQueries_Approach3.java) | [Open Problem](https://leetcode.com/problems/block-placement-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

**![](./images/lc_3161_block_placement_queries_img1.png)**

For query 0, place an obstacle at `x = 2`. A block of size at most 2 can be placed before `x = 3`.

**Example 2:**

**Input:** queries = [[1,7],[2,7,6],[1,2],[2,7,5],[2,7,6]]

**Output:** [true,true,false]

**Explanation:**

**![](./images/lc_3161_block_placement_queries_img2.png)**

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3161_BlockPlacementQueries_Approach1.java`](./Solution3161_BlockPlacementQueries_Approach1.java)

```java
import java.util.*;

public class Solution3161_BlockPlacementQueries_Approach1 {

    private int[] seg;

    private void update(int idx, int val, int p, int l, int r) {
        if (l == r) {
            seg[p] = val;
            return;
        }
        int mid = (l + r) >> 1;
        if (idx <= mid) {
            update(idx, val, p << 1, l, mid);
        } else {
            update(idx, val, (p << 1) | 1, mid + 1, r);
        }
        seg[p] = Math.max(seg[p << 1], seg[(p << 1) | 1]);
    }

    private int query(int L, int R, int p, int l, int r) {
        if (L <= l && r <= R) {
            return seg[p];
        }
        int mid = (l + r) >> 1;
        int res = 0;
        if (L <= mid) {
            res = Math.max(res, query(L, R, p << 1, l, mid));
        }
        if (R > mid) {
            res = Math.max(res, query(L, R, (p << 1) | 1, mid + 1, r));
        }
        return res;
    }

    public List<Boolean> getResults(int[][] queries) {
        int mx = 50000;
        seg = new int[mx << 2];
        TreeSet<Integer> st = new TreeSet<>();
        st.add(0);
        st.add(mx);
        update(mx, mx, 1, 0, mx);
        List<Boolean> ans = new ArrayList<>();

        for (int[] q : queries) {
            if (q[0] == 1) {
                int x = q[1];
                int r = Optional.ofNullable(st.ceiling(x + 1)).orElse(mx);
                int l = Optional.ofNullable(st.floor(x - 1)).orElse(0);
                update(x, x - l, 1, 0, mx);
                update(r, r - x, 1, 0, mx);
                st.add(x);
            } else {
                int x = q[1];
                int sz = q[2];
                int pre = Optional.ofNullable(st.floor(x)).orElse(0);
                int max_space = query(0, pre, 1, 0, mx);
                max_space = Math.max(max_space, x - pre);
                ans.add(max_space >= sz);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3161_BlockPlacementQueries_Approach2.java`](./Solution3161_BlockPlacementQueries_Approach2.java)

```java
import java.util.*;

public class Solution3161_BlockPlacementQueries_Approach2 {

    private int[] bt;

    private void update(int x, int v) {
        for (; x < bt.length; x += x & -x) {
            bt[x] = Math.max(bt[x], v);
        }
    }

    private int query(int x) {
        int res = 0;
        for (; x > 0; x -= x & -x) {
            res = Math.max(res, bt[x]);
        }
        return res;
    }

    public List<Boolean> getResults(int[][] queries) {
        int mx = 50000;

        TreeSet<Integer> st = new TreeSet<>();
        st.add(0);
        st.add(mx);

        for (int[] q : queries) {
            if (q[0] == 1) {
                st.add(q[1]);
            }
        }

        bt = new int[mx + 1];

        int pre = 0;
        for (int x : st) {
            if (x == 0) continue;
            update(x, x - pre);
            pre = x;
        }

        List<Boolean> ans = new ArrayList<>();
        for (int i = queries.length - 1; i >= 0; i--) {
            int[] q = queries[i];
            if (q[0] == 2) {
                int x = q[1];
                int sz = q[2];
                int preVal = Optional.ofNullable(st.floor(x)).orElse(0);
                int maxSpace = query(preVal);
                maxSpace = Math.max(maxSpace, x - preVal);
                ans.add(maxSpace >= sz);
            } else {
                int x = q[1];
                int preVal = Optional.ofNullable(st.lower(x)).orElse(0);
                int nxt = Optional.ofNullable(st.higher(x)).orElse(mx);
                update(nxt, nxt - preVal);
                st.remove(x);
            }
        }

        Collections.reverse(ans);
        return ans;
    }
}
```

### 💡 Approach 3: Reverse Processing with Segment Tree on Gaps | video solution available — [`Solution3161_BlockPlacementQueries_Approach3.java`](./Solution3161_BlockPlacementQueries_Approach3.java)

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

```java
import java.util.*;

public class Solution3161_BlockPlacementQueries_Approach3 {

    private final int MAXX = 50000;
    private int[] seg;

    private void update(int node, int l, int r, int idx, int val) {
        if (l == r) {
            seg[node] = val;
            return;
        }

        int mid = (l + r) / 2;

        if (idx <= mid)
            update(2 * node, l, mid, idx, val);
        else
            update(2 * node + 1, mid + 1, r, idx, val);

        seg[node] = Math.max(seg[2 * node], seg[2 * node + 1]);
    }

    private int query(int node, int l, int r, int ql, int qr) {
        if (ql > r || qr < l)
            return 0;

        if (ql <= l && r <= qr)
            return seg[node];

        int mid = (l + r) / 2;

        return Math.max(
            query(2 * node, l, mid, ql, qr),
            query(2 * node + 1, mid + 1, r, ql, qr)
        );
    }

    public List<Boolean> getResults(int[][] queries) {

        seg = new int[4 * (MAXX + 1)];

        TreeSet<Integer> obstacles = new TreeSet<>();
        obstacles.add(0);

        for (int[] q : queries) {
            if (q[0] == 1) obstacles.add(q[1]);
        }

        List<Integer> pos = new ArrayList<>(obstacles);

        for (int i = 1; i < pos.size(); i++) {
            update(1,0,MAXX,pos.get(i),pos.get(i) - pos.get(i - 1));
        }

        List<Boolean> ans = new ArrayList<>();

        for (int i = queries.length - 1; i >= 0; i--) {

            if (queries[i][0] == 2) {

                int x = queries[i][1];
                int sz = queries[i][2];

                int prevObstacle = obstacles.floor(x);

                int best = query(1, 0,MAXX,0,prevObstacle);
                best = Math.max(best, x - prevObstacle);

                ans.add(best >= sz);
            }
            else {

                int x = queries[i][1];

                Integer leftPos = obstacles.lower(x);

                update(1,0,MAXX,x,0);

                Integer rightPos = obstacles.higher(x);

                if (rightPos != null) {
                    update(1,0,MAXX,rightPos,rightPos - leftPos);
                }

                obstacles.remove(x);
            }
        }

        Collections.reverse(ans);
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3161_BlockPlacementQueries_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3161_block_placement_queries/java/Solution3161_BlockPlacementQueries_Approach1Test.java)
- [`Solution3161_BlockPlacementQueries_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3161_block_placement_queries/java/Solution3161_BlockPlacementQueries_Approach2Test.java)
- [`Solution3161_BlockPlacementQueries_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3161_block_placement_queries/java/Solution3161_BlockPlacementQueries_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

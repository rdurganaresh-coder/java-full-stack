[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2492 — Minimum Score of a Path Between Two Cities (Python)

## 📖 Problem Statement

You are given a positive integer `n` representing `n` cities numbered from `1` to `n`. You are also given a **2D** array `roads` where `roads[i] = [a_i, b_i, distance_i]` indicates that there is a **bidirectional** road between cities `a_i` and `b_i` with a distance equal to `distance_i`. The cities graph is not necessarily connected.

The **score** of a path between two cities is defined as the **minimum** distance of a road in this path.

Return the **minimum** possible score of a path between cities 1 and `n`.

**Note** :

  * A path is a sequence of roads between two cities.
  * It is allowed for a path to contain the same road **multiple** times, and you can visit cities 1 and `n` multiple times along the path.
  * The test cases are generated such that there is **at least** one path between 1 and `n`.



**Example 1:**

![](../java/images/lc_2492_minimum_score_of_a_path_between_two_cities_img1.png)
    
    
    **Input:** n = 4, roads = [[1,2,9],[2,3,6],[2,4,5],[1,4,7]]
    **Output:** 5
    **Explanation:** The path from city 1 to 4 with the minimum score is: 1 -> 2 -> 4. The score of this path is min(9,5) = 5.
    It can be shown that no other path has less score.
    

**Example 2:**

![](../java/images/lc_2492_minimum_score_of_a_path_between_two_cities_img2.png)
    
    
    **Input:** n = 4, roads = [[1,2,2],[1,3,4],[3,4,7]]
    **Output:** 2
    **Explanation:** The path from city 1 to 4 with the minimum score is: 1 -> 2 -> 1 -> 3 -> 4. The score of this path is min(2,2,4,7) = 2.
    

**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= roads.length <= 10^5`
  * `roads[i].length == 3`
  * `1 <= a_i, b_i <= n`
  * `a_i != b_i`
  * `1 <= distance_i <= 10^4`
  * There are no repeated edges.
  * There is at least one path between `1` and `n`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1_test.py`](../../../../../../test/python/arrays/lc_2492_minimum_score_of_a_path_between_two_cities/Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1_test.py) · [`Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2_test.py`](../../../../../../test/python/arrays/lc_2492_minimum_score_of_a_path_between_two_cities/Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2_test.py) · [`Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach3_test.py`](../../../../../../test/python/arrays/lc_2492_minimum_score_of_a_path_between_two_cities/Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach3_test.py)

### 🐍 Python 1:  Minimum Score of a Path Between Two Cities | Union-Find | Simplified Solution — [`Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1.py`](./Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1.py)

#### 📝 Explanation

**Intuition**

It is allowed for a $path$ to contain the same road multiple times. Thus, the problem degrades to $minimum~edge$ in the $connected~component$.

To determine the connected components, we can use $\textbf{DSU}$ .

---

Essentially, we $merge$ the group that city $x$ belongs to with the group that city $y$ belongs to.

* Thus, both cities become $connected$ and end up in the $same~group$.

<div align=center>

</div>

> Eventually, the cities that belong to the same group will  share the same $root~node$.

---

Since it's guranteed that there's at least a $path$ between city $1$ and $n$:

- We check whether a city is connected to $Group~1$ (the group that city $1$ belongs).

<div align=center>

</div>

Finally, we take the global $minimum~distance$ over all roads whose two cities belong to $Group ~1$.

---

**Time Complexity:** $O((n+m)\times\alpha(n))$
**Space Complexity:** $O(n)$

<div align=center>

</div>

_Explanation source: [original post](https://leetcode.com/problems/minimum-score-of-a-path-between-two-cities/solutions/8374288/)_

```python
class Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1:
    def minScore(self, n: int, roads: list[list[int]]) -> int:
        root = list(range(n + 1))

        def find(i: int) -> int:
            root[i] = find(root[i]) if root[i] != i else i
            return root[i]

        for x, y, _ in roads:
            root[find(x)] = find(y)

        res, g1 = 10001, find(1)
        for x, _, d in roads:
            if find(x) == g1:
                res = min(res, d)

        return res
```

### 🐍 Python 2: Bfs on the connected component | video solution available — [`Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2.py`](./Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2.py)

#### 📝 Explanation

**Intuition**

steps:
1. we can traverse a road multiple times and we can visit a city multiple times. Also there eist one path between city 1 and n that means they will lie in one component.
-

path is 1 -> 2 -> 1 -> 3 -> 4. so the smallest edge on the path is 2
2. so as we can visit any edge multiple times, that means we can include any edge from the component in the path.
3. so the smallest edge of the component will be our answer.
4. how to find the smallest edge and which component to take ??
- so it is given that city 1 and n have a path so they will lie in 1 component. so we take the component in which city 1 lies.
- then we apply bfs from city 1 and traverse all the edges.
- while traversing we will find the minimum edge and that is our answer.

**Complexity**

- Time complexity:
O(V+E)

- Space complexity:
O(V+E)

_Explanation source: [original post](https://leetcode.com/problems/minimum-score-of-a-path-between-two-cities/solutions/8374631/)_

```python
class Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2:
    def minScore(self, n: int, roads: List[List[int]]) -> int:
        adj = [[] for _ in range(n + 1)]

        for u, v, w in roads:
            adj[u].append((v, w))
            adj[v].append((u, w))

        vis = [False] * (n + 1)
        q = deque([1])
        vis[1] = True

        ans = float('inf')

        while q:

            node = q.popleft()

            for nei, wt in adj[node]:

                ans = min(ans, wt)

                if not vis[nei]:
                    vis[nei] = True
                    q.append(nei)

        return ans
```

### 🐍 Python 3: Using BFS + Graph Traversal — [`Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach3.py`](./Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach3.py)

#### 📝 Explanation

We only care about the connected component containing city `1`.

Any path from `1` to `n` must stay inside this component.

So just traverse this component once.

While traversing, keep updating the minimum edge weight seen.

That minimum is the answer.

**Approach**

* Build adjacency list.
* Start BFS from city `1`.
* Visit every reachable city.
* For every edge visited, update the minimum weight.
* Return the minimum value.

_Explanation source: [original post](https://leetcode.com/problems/minimum-score-of-a-path-between-two-cities/solutions/8374629/)_

```python
from collections import deque

class Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach3:
    def minScore(self, n: int, roads: List[List[int]]) -> int:
        g = [[] for _ in range(n + 1)]

        for u, v, w in roads:
            g[u].append((v, w))
            g[v].append((u, w))

        vis = [False] * (n + 1)
        q = deque([1])
        vis[1] = True

        ans = float("inf")

        while q:
            u = q.popleft()

            for v, w in g[u]:
                ans = min(ans, w)

                if not vis[v]:
                    vis[v] = True
                    q.append(v)

        return ans
```

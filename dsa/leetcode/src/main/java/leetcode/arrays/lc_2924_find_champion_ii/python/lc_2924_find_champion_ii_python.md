[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2924 — Find Champion II (Python)

## 📖 Problem Statement

There are `n` teams numbered from `0` to `n - 1` in a tournament; each team is also a node in a **DAG**.

You are given the integer `n` and a **0-indexed** 2D integer array `edges` of length `m` representing the **DAG** , where `edges[i] = [u_i, v_i]` indicates that there is a directed edge from team `u_i` to team `v_i` in the graph.

A directed edge from `a` to `b` in the graph means that team `a` is **stronger** than team `b` and team `b` is **weaker** than team `a`.

Team `a` will be the **champion** of the tournament if there is no team `b` that is **stronger** than team `a`.

Return _the team that will be the**champion** of the tournament if there is a **unique** champion, otherwise, return _`-1` _._

**Notes**

  * A **cycle** is a series of nodes `a_1, a_2, ..., a_n, a_n+1` such that node `a_1` is the same node as node `a_n+1`, the nodes `a_1, a_2, ..., a_n` are distinct, and there is a directed edge from the node `a_i` to node `a_i+1` for every `i` in the range `[1, n]`.
  * A **DAG** is a directed graph that does not have any **cycle**.



**Example 1:**

![](../java/images/lc_2924_find_champion_ii_img1.png)
    
    
    **Input:** n = 3, edges = [[0,1],[1,2]]
    **Output:** 0
    **Explanation:** Team 1 is weaker than team 0. Team 2 is weaker than team 1. So the champion is team 0.
    

**Example 2:**

![](../java/images/lc_2924_find_champion_ii_img2.png)
    
    
    **Input:** n = 4, edges = [[0,2],[1,3],[1,2]]
    **Output:** -1
    **Explanation:** Team 2 is weaker than team 0 and team 1. Team 3 is weaker than team 1. But team 1 and team 0 are not weaker than any other teams. So the answer is -1.
    

**Constraints:**

  * `1 <= n <= 100`
  * `m == edges.length`
  * `0 <= m <= n * (n - 1) / 2`
  * `edges[i].length == 2`
  * `0 <= edge[i][j] <= n - 1`
  * `edges[i][0] != edges[i][1]`
  * The input is generated such that if team `a` is stronger than team `b`, team `b` is not stronger than team `a`.
  * The input is generated such that if team `a` is stronger than team `b` and team `b` is stronger than team `c`, then team `a` is stronger than team `c`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2924_FindChampionIi_test.py`](../../../../../../test/python/arrays/lc_2924_find_champion_ii/Solution2924_FindChampionIi_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2924_FindChampionIi.py`](./Solution2924_FindChampionIi.py)

```python
class Solution2924_FindChampionIi:
    def findChampion(self, n: int, edges: list[list[int]]) -> int:
        # Initialize the indegree array to track the number of incoming edges for each team
        indegree = [0] * n

        # Store the indegree of each team
        for edge in edges:
            indegree[edge[1]] += 1

        champ = -1
        champ_count = 0

        # Iterate through all teams to find those with an indegree of 0
        for i in range(n):
            # If the team can be a champion, store the team number and increment the count
            if indegree[i] == 0:
                champ_count += 1
                champ = i

        # If more than one team can be a champion, return -1, otherwise return the champion team number
        return champ if champ_count == 1 else -1
```

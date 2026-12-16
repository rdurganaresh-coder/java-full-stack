[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2242 — Maximum Score of a Node Sequence (Python)

## 📖 Problem Statement

There is an **undirected** graph with `n` nodes, numbered from `0` to `n - 1`.

You are given a **0-indexed** integer array `scores` of length `n` where `scores[i]` denotes the score of node `i`. You are also given a 2D integer array `edges` where `edges[i] = [a_i, b_i]` denotes that there exists an **undirected** edge connecting nodes `a_i` and `b_i`.

A node sequence is **valid** if it meets the following conditions:

  * There is an edge connecting every pair of **adjacent** nodes in the sequence.
  * No node appears more than once in the sequence.



The score of a node sequence is defined as the **sum** of the scores of the nodes in the sequence.

Return _the**maximum score** of a valid node sequence with a length of _`4` _._ If no such sequence exists, return __`-1`.

**Example 1:**

![](../java/images/lc_2242_maximum_score_of_a_node_sequence_img1.png)
    
    
    **Input:** scores = [5,2,9,8,4], edges = [[0,1],[1,2],[2,3],[0,2],[1,3],[2,4]]
    **Output:** 24
    **Explanation:** The figure above shows the graph and the chosen node sequence [0,1,2,3].
    The score of the node sequence is 5 + 2 + 9 + 8 = 24.
    It can be shown that no other node sequence has a score of more than 24.
    Note that the sequences [3,1,2,0] and [1,0,2,3] are also valid and have a score of 24.
    The sequence [0,3,2,4] is not valid since no edge connects nodes 0 and 3.
    

**Example 2:**

![](../java/images/lc_2242_maximum_score_of_a_node_sequence_img2.png)
    
    
    **Input:** scores = [9,20,6,4,11,12], edges = [[0,3],[5,3],[2,4],[1,3]]
    **Output:** -1
    **Explanation:** The figure above shows the graph.
    There are no valid node sequences of length 4, so we return -1.
    

**Constraints:**

  * `n == scores.length`
  * `4 <= n <= 5 * 10^4`
  * `1 <= scores[i] <= 10^8`
  * `0 <= edges.length <= 5 * 10^4`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i <= n - 1`
  * `a_i != b_i`
  * There are no duplicate edges.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2242_MaximumScoreOfANodeSequence_Approach1_test.py`](../../../../../../test/python/arrays/lc_2242_maximum_score_of_a_node_sequence/Solution2242_MaximumScoreOfANodeSequence_Approach1_test.py) · [`Solution2242_MaximumScoreOfANodeSequence_Approach2_test.py`](../../../../../../test/python/arrays/lc_2242_maximum_score_of_a_node_sequence/Solution2242_MaximumScoreOfANodeSequence_Approach2_test.py)

### 🐍 Python 1: meet in the middle O(V+E) — [`Solution2242_MaximumScoreOfANodeSequence_Approach1.py`](./Solution2242_MaximumScoreOfANodeSequence_Approach1.py)

```python
class Solution2242_MaximumScoreOfANodeSequence_Approach1:
    def maximumScore(self, scores: list[int], edges: list[list[int]]) -> int:
        adj = defaultdict(list) # maps node -> [(w, adjN), ...]
        for a, b in edges:
            adj[a].append((scores[b], b))
            adj[b].append((scores[a], a))
        n = len(scores)
        for node in range(n):
            adj[node].sort(reverse=True)

        res = -inf

        def process(a, b):
            tot = scores[a] + scores[b]

            # pick best A neighbor (that is not B) then best B neighbor that fits
            bestANeighbor = 0
            bestAScore = 0
            bucket = adj[a]
            if bucket[0][1] != b:
                bestANeighbor = bucket[0][1]
                bestAScore = bucket[0][0]
            else:
                bestANeighbor = bucket[1][1]
                bestAScore = bucket[1][0]

            bestBNeighbor = -1
            bestBScore = 0
            bucket = adj[b]
            for w, adjN in bucket:
                if adjN == a or adjN == bestANeighbor:
                    continue
                bestBScore = w
                bestBNeighbor = adjN
                break

            if bestBNeighbor == -1:
                return -inf

            score1 = tot + bestAScore + bestBScore
            return score1



        for a, b in edges:
            if len(adj[a]) < 2 or len(adj[b]) < 2:
                continue
            score = max(process(a, b), process(b, a))
            res = max(res, score)

        return res if res != -inf else -1
```

### 🐍 Python 2: 4-node sequence - Python — [`Solution2242_MaximumScoreOfANodeSequence_Approach2.py`](./Solution2242_MaximumScoreOfANodeSequence_Approach2.py)

```python
class Solution2242_MaximumScoreOfANodeSequence_Approach2:
    def maximumScore(self, scores: List[int], edges: List[List[int]]) -> int:
        graph = defaultdict(list)

        for u, v in edges:
            graph[u].append((scores[v], v))
            graph[v].append((scores[u], u))

        for k in graph:
            graph[k].sort(reverse=True)
            graph[k] = graph[k][:3]

        max_score = -1
        for u, v in edges:
            for su, nu in graph[u]:
                if nu == v:
                    continue
                for sv, nv in graph[v]:
                    if nv == u or nv == nu or nv == v:
                        continue
                    total = su + sv + scores[u] + scores[v]
                    max_score = max(max_score, total)

        return max_score
```

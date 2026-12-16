[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2374 — Node With Highest Edge Score (Python)

## 📖 Problem Statement

You are given a directed graph with `n` nodes labeled from `0` to `n - 1`, where each node has **exactly one** outgoing edge.

The graph is represented by a given **0-indexed** integer array `edges` of length `n`, where `edges[i]` indicates that there is a **directed** edge from node `i` to node `edges[i]`.

The **edge score** of a node `i` is defined as the sum of the **labels** of all the nodes that have an edge pointing to `i`.

Return _the node with the highest**edge score**_. If multiple nodes have the same **edge score** , return the node with the **smallest** index.

**Example 1:**

![](../java/images/lc_2374_node_with_highest_edge_score_img1.png)
    
    
    **Input:** edges = [1,0,0,0,0,7,7,5]
    **Output:** 7
    **Explanation:**
    - The nodes 1, 2, 3 and 4 have an edge pointing to node 0. The edge score of node 0 is 1 + 2 + 3 + 4 = 10.
    - The node 0 has an edge pointing to node 1. The edge score of node 1 is 0.
    - The node 7 has an edge pointing to node 5. The edge score of node 5 is 7.
    - The nodes 5 and 6 have an edge pointing to node 7. The edge score of node 7 is 5 + 6 = 11.
    Node 7 has the highest edge score so return 7.
    

**Example 2:**

![](../java/images/lc_2374_node_with_highest_edge_score_img2.png)
    
    
    **Input:** edges = [2,0,0,2]
    **Output:** 0
    **Explanation:**
    - The nodes 1 and 2 have an edge pointing to node 0. The edge score of node 0 is 1 + 2 = 3.
    - The nodes 0 and 3 have an edge pointing to node 2. The edge score of node 2 is 0 + 3 = 3.
    Nodes 0 and 2 both have an edge score of 3. Since node 0 has a smaller index, we return 0.
    

**Constraints:**

  * `n == edges.length`
  * `2 <= n <= 10^5`
  * `0 <= edges[i] < n`
  * `edges[i] != i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2374_NodeWithHighestEdgeScore_Approach1_test.py`](../../../../../../test/python/arrays/lc_2374_node_with_highest_edge_score/Solution2374_NodeWithHighestEdgeScore_Approach1_test.py) · [`Solution2374_NodeWithHighestEdgeScore_Approach2_test.py`](../../../../../../test/python/arrays/lc_2374_node_with_highest_edge_score/Solution2374_NodeWithHighestEdgeScore_Approach2_test.py) · [`Solution2374_NodeWithHighestEdgeScore_Approach3_test.py`](../../../../../../test/python/arrays/lc_2374_node_with_highest_edge_score/Solution2374_NodeWithHighestEdgeScore_Approach3_test.py)

### 🐍 Python 1: Python Elegant & Short | 4 lines | DefaultDict — [`Solution2374_NodeWithHighestEdgeScore_Approach1.py`](./Solution2374_NodeWithHighestEdgeScore_Approach1.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/node-with-highest-edge-score/solutions/2428622/)_

```python
class Solution2374_NodeWithHighestEdgeScore_Approach1:
    def edgeScore(self, edges: list[int]) -> int:
        score = defaultdict(int)

        for u, v in enumerate(edges):
            score[v] += u

        return max(score, key=lambda x: (score[x], -x))
```

### 🐍 Python 2: Simple Approch with Beats 96.06% — [`Solution2374_NodeWithHighestEdgeScore_Approach2.py`](./Solution2374_NodeWithHighestEdgeScore_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
1. Imagine you are "donating" your index i to the node edges[i] (the node you point to).

1. Each node j collects the sum of all indices i that point to it.
1. At the end, you pick the node j that has the maximum total donated value.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize an array ans of size n with zeros. This will store the edge scores of each node.

2. Loop through each node i from 0 to n-1, and:

3.  Add i to ans[edges[i]].

4.  This is like: "Node i donates its index to the node it points to (edges[i])".

5.  After the loop, ans[j] will hold the edge score of node j.

6.  Find the maximum edge score, and return the index of the first node that has this score.

**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Code WalkThrough**

    class Solution:
        def edgeScore(self, edges: List[int]) -> int:
            ans = [0] * (len(edges))  # Step 1: Edge scores for each node
            for i in range(len(edges)):  # Step 2: Accumulate scores
                ans[edges[i]] += i
            maxi = max(ans)  # Step 3: Find the highest score
            return ans.index(maxi)  # Step 4: Return the first node with max score

_Explanation source: [original post](https://leetcode.com/problems/node-with-highest-edge-score/solutions/7038355/)_

```python
class Solution2374_NodeWithHighestEdgeScore_Approach2:
    def edgeScore(self, edges: List[int]) -> int:
        ans=[0]*(len(edges))
        for i in range(len(edges)):
            ans[edges[i]]+=i
        maxi=max(ans)
        return ans.index(maxi)
```

### 🐍 Python 3: simple solution using hashmap in python — [`Solution2374_NodeWithHighestEdgeScore_Approach3.py`](./Solution2374_NodeWithHighestEdgeScore_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/node-with-highest-edge-score/solutions/7225429/)_

```python
from typing import List
from collections import defaultdict

class Solution2374_NodeWithHighestEdgeScore_Approach3:
    def edgeScore(self, edges: List[int]) -> int:
        hash = defaultdict(int)

        for i, n in enumerate(edges):
            hash[n] += i

        sortedhash = sorted(hash.items(), key=lambda x: (-x[1], x[0]))
        return sortedhash[0][0]
```

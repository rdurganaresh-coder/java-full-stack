[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2359 — Find Closest Node to Given Two Nodes (Python)

## 📖 Problem Statement

You are given a **directed** graph of `n` nodes numbered from `0` to `n - 1`, where each node has **at most one** outgoing edge.

The graph is represented with a given **0-indexed** array `edges` of size `n`, indicating that there is a directed edge from node `i` to node `edges[i]`. If there is no outgoing edge from `i`, then `edges[i] == -1`.

You are also given two integers `node1` and `node2`.

Return _the**index** of the node that can be reached from both _`node1` _and_`node2` _, such that the**maximum** between the distance from _`node1` _to that node, and from_`node2` _to that node is**minimized**_. If there are multiple answers, return the node with the **smallest** index, and if no possible answer exists, return `-1`.

Note that `edges` may contain cycles.

**Example 1:**

![](../java/images/lc_2359_find_closest_node_to_given_two_nodes_img1.png)
    
    
    **Input:** edges = [2,2,3,-1], node1 = 0, node2 = 1
    **Output:** 2
    **Explanation:** The distance from node 0 to node 2 is 1, and the distance from node 1 to node 2 is 1.
    The maximum of those two distances is 1. It can be proven that we cannot get a node with a smaller maximum distance than 1, so we return node 2.
    

**Example 2:**

![](../java/images/lc_2359_find_closest_node_to_given_two_nodes_img2.png)
    
    
    **Input:** edges = [1,2,-1], node1 = 0, node2 = 2
    **Output:** 2
    **Explanation:** The distance from node 0 to node 2 is 2, and the distance from node 2 to itself is 0.
    The maximum of those two distances is 2. It can be proven that we cannot get a node with a smaller maximum distance than 2, so we return node 2.
    

**Constraints:**

  * `n == edges.length`
  * `2 <= n <= 10^5`
  * `-1 <= edges[i] < n`
  * `edges[i] != i`
  * `0 <= node1, node2 < n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach1_test.py`](../../../../../../test/python/arrays/lc_2359_find_closest_node_to_given_two_nodes/Solution2359_FindClosestNodeToGivenTwoNodes_Approach1_test.py) · [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach2_test.py`](../../../../../../test/python/arrays/lc_2359_find_closest_node_to_given_two_nodes/Solution2359_FindClosestNodeToGivenTwoNodes_Approach2_test.py) · [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach3_test.py`](../../../../../../test/python/arrays/lc_2359_find_closest_node_to_given_two_nodes/Solution2359_FindClosestNodeToGivenTwoNodes_Approach3_test.py)

### 🐍 Python 1: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach1.py`](./Solution2359_FindClosestNodeToGivenTwoNodes_Approach1.py)

#### 📝 Explanation

---

---

---

**🧠 Intuition**

Given a **directed graph** where each node has at most one outgoing edge, and two starting nodes (`node1` and `node2`), we are to find a **meeting node** that:

* Is reachable from both `node1` and `node2`.
* Minimizes the **maximum distance** from either starting node.
* If multiple such nodes exist, return the one with the **smallest index**.

---

**🧭 Approach**

1. **Create a distance array** from `node1` using `getDistances()`. This records the distance to all nodes reachable from `node1`.
2. Similarly, **create a distance array** from `node2`.
3. Iterate through all nodes and:

   * Check if the node is reachable from both `node1` and `node2`.
   * Track the node that minimizes the maximum of the two distances.
4. Return the node with the minimum such maximum distance.

**🚀 Key helper**

* `getDistances(List<int> edges, int start)`: Performs a BFS-like traversal by following outgoing edges and calculates distances from the `start` node to all reachable nodes.

---

**⏱️ Complexity**

* **Time Complexity:**

  $$
  O(n)
  $$

  where `n` is the number of nodes. Each node is visited once during the `getDistances` call for both nodes and once in the final loop.

* **Space Complexity:**

  $$
  O(n)
  $$

  to store distance arrays from `node1` and `node2`.

---

**✅ Code**

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/find-closest-node-to-given-two-nodes/solutions/6794722/)_

```python
class Solution2359_FindClosestNodeToGivenTwoNodes_Approach1:
    def closestMeetingNode(self, edges, node1, node2):
        dist1 = self.getDistances(edges, node1)
        dist2 = self.getDistances(edges, node2)

        result = -1
        minDistance = float('inf')

        for i in range(len(edges)):
            if dist1[i] != -1 and dist2[i] != -1:
                maxDist = max(dist1[i], dist2[i])
                if maxDist < minDistance:
                    minDistance = maxDist
                    result = i
        return result

    def getDistances(self, edges, start):
        n = len(edges)
        dist = [-1] * n
        d = 0
        while start != -1 and dist[start] == -1:
            dist[start] = d
            d += 1
            start = edges[start]
        return dist
```

### 🐍 Python 2: BFS  vs DFS|3ms Beats 99% — [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach2.py`](./Solution2359_FindClosestNodeToGivenTwoNodes_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
1st solution is BFS
DFS is the 2nd approach which is very easy.
**Since for each v outdeg(v)<=1, both BFS & DFS are in fact the same.
That's the trick! Iteration without stack and queue.**
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Implement the queue q by using

2. Let `unsigned dist1[N], dist2[N]`
3. define the bfs function as follows

4. In `int closestMeetingNode(vector<int>& edges, int node1, int node2)` let `n=|edges|`
5. fill `dist1, dist` with UINT_MAX by using `memset`
6. Apply bfs `bfs(node1, edges, dist1),
        bfs(node2, edges, dist2)`
7. Proceed a loop & return `index` as follows

8. DFS approach is using the following recursive dfs:

9. Since outdeg(v)<=1 for each v, the DFS can be implemented in an iterative way, i.e. by a for loop which has the elasped time only 3ms. Python code is made in the same way.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(N)$
**Code BFS|C++ 7ms Beats 94.50%**

**DFS|C++ 7ms|2nd DFS 3ms**

**Python code**

_Explanation source: [original post](https://leetcode.com/problems/find-closest-node-to-given-two-nodes/solutions/6794168/)_

```python
class Solution2359_FindClosestNodeToGivenTwoNodes_Approach2:
    def closestMeetingNode(self, edges: List[int], node1: int, node2: int) -> int:
        n=len(edges)
        inf=1<<32
        dist1=[inf]*n
        dist2=[inf]*n
        def dfs(node, dist):
            d, i=0, node
            while i!=-1 and dist[i]==inf:
                dist[i]=d
                d+=1
                i=edges[i]
        dfs(node1, dist1)
        dfs(node2, dist2)
        minD, index=inf, -1
        for i in range(n):
            max12=max(dist1[i], dist2[i])
            if max12<minD: 
                minD=max12
                index=i
        return index
```

### 🐍 Python 3: python 3  ||  11 lines, dfs  ||  T/S:  86% / 95% — [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach3.py`](./Solution2359_FindClosestNodeToGivenTwoNodes_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/find-closest-node-to-given-two-nodes/submissions/1648461783/](https://leetcode.com/problems/find-closest-node-to-given-two-nodes/submissions/1648461783/)

I could be wrong, but I think that time complexity is *O*(*V* + *E*) and space complexity is *O*(*V*), in which *E* ~ the number of edges and *V* ~ the number of nodes.

_Explanation source: [original post](https://leetcode.com/problems/find-closest-node-to-given-two-nodes/solutions/2695169/)_

```python
class Solution2359_FindClosestNodeToGivenTwoNodes_Approach3:
    def closestMeetingNode(self, edges: List[int], n1: int, n2: int) -> int:

        def dfs(node):
            dist, res = 0, [-1]*len(edges)
            while node != -1 and res[node] == -1:
                res[node], node = dist, edges[node]
                dist += 1
            return res


        ans = (inf,-1)
        for i, (d1,d2) in enumerate(zip(dfs(n1),dfs(n2))):
            if d1 == -1 or d2 == -1: continue
            ans = min(ans,(max(d1, d2),i))

        return ans[1]
```

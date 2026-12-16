[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #743 — Network Delay Time (Python)

## 📖 Problem Statement

You are given a network of `n` nodes, labeled from `1` to `n`. You are also given `times`, a list of travel times as directed edges `times[i] = (u_i, v_i, w_i)`, where `u_i` is the source node, `v_i` is the target node, and `w_i` is the time it takes for a signal to travel from source to target.

We will send a signal from a given node `k`. Return _the**minimum** time it takes for all the_ `n` _nodes to receive the signal_. If it is impossible for all the `n` nodes to receive the signal, return `-1`.

**Example 1:**

![](../java/images/lc_0743_network_delay_time_img1.png)
    
    
    **Input:** times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** times = [[1,2,1]], n = 2, k = 1
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** times = [[1,2,1]], n = 2, k = 2
    **Output:** -1
    

**Constraints:**

  * `1 <= k <= n <= 100`
  * `1 <= times.length <= 6000`
  * `times[i].length == 3`
  * `1 <= u_i, v_i <= n`
  * `u_i != v_i`
  * `0 <= w_i <= 100`
  * All the pairs `(u_i, v_i)` are **unique**. (i.e., no multiple edges.)

---

## 🐍 Python Solutions

**Python tests:** [`Solution0743_NetworkDelayTime_Approach1_test.py`](../../../../../../test/python/graphs/lc_0743_network_delay_time/Solution0743_NetworkDelayTime_Approach1_test.py) · [`Solution0743_NetworkDelayTime_Approach2_test.py`](../../../../../../test/python/graphs/lc_0743_network_delay_time/Solution0743_NetworkDelayTime_Approach2_test.py) · [`Solution0743_NetworkDelayTime_Approach3_test.py`](../../../../../../test/python/graphs/lc_0743_network_delay_time/Solution0743_NetworkDelayTime_Approach3_test.py)

### 🐍 Python 1: [Super Easy🔥] | Bellman-Ford Optimization Summary🚀 | Java, C++, Python, JavaScript — [`Solution0743_NetworkDelayTime_Approach1.py`](./Solution0743_NetworkDelayTime_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

The **Bellman-Ford algorithm** is a powerful tool for finding shortest paths from a single source. It is particularly robust because it can handle graphs with negative edge weights (unlike Dijkstra). The core concept is **Relaxation**: by checking all edges  times, we propagate the shortest distance information across the entire network. Think of it like a **water ripples** expanding from the source; each iteration allows the "water" to travel one edge further to reach all possible nodes.

---

**🚀 Approach**

1. **Distance Initialization:** We set up a `dist` array of size . We set the source  to 0 and all other potential destinations to Infinity.
2. **Iterative Relaxation:** We run a loop  times. In each pass, we look at every single edge  in our list.
* If we have already found a path to  (`dist[u] != Infinity`) and adding the weight  gives us a better path to  than what we currently have, we update `dist[v]`.

3. **Maximum Delay Calculation:** After the loops finish, the time it takes for the *last* node to receive the signal is simply the largest value in our `dist` array.
4. **Connectivity Check:** If any node still has a distance of Infinity, it means that node is isolated from the source , so we return -1.

**💻 Dry Run Illustration**

Imagine a simple line: `1 -> 2 (weight 5) -> 3 (weight 10)`.

* **Iteration 1:** We find the path to node 2: `dist[2] = 5`. If we process edge `2->3` after `1->2` in the same pass, `dist[3]` might also update to 15.
* **Iteration 2:** Ensures that even if edges were processed in the "wrong" order in pass 1, the shortest path information reaches node 3.

---

**📈 Complexity**

* **Time complexity:** *`O(N * E)`* — We perform  iterations, and in each iteration, we check all  edges.
* **Space complexity:** *`O(N)`* — We only store a single distance array of size .

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/network-delay-time/solutions/7507039/)_

```python
class Solution0743_NetworkDelayTime_Approach1:
    def networkDelayTime(self, times: List[List[int]], n: int, k: int) -> int:
        dist = [float('inf')] * (n + 1)
        dist[k] = 0

        for _ in range(n - 1):
            for u, v, w in times:
                if dist[u] + w < dist[v]:
                    dist[v] = dist[u] + w

        res = max(dist[1:])
        return res if res < float('inf') else -1
```

### 🐍 Python 2: Clean Dijkstra Solution | C++ | Java | Python — [`Solution0743_NetworkDelayTime_Approach2.py`](./Solution0743_NetworkDelayTime_Approach2.py)

#### 📝 Explanation

**Intuition**

We need the shortest time for a signal to reach every node from the source. Since all edge weights are non-negative, Dijkstra's Algorithm efficiently computes the shortest distance to every node. The answer is the maximum of these distances, as the last node to receive the signal determines the total delay.

**Approach**

- Build an adjacency list from the given edges.
- Apply Dijkstra's Algorithm using a min-heap.
- Compute the shortest distance from the source to every node.
- If any node is unreachable, return `-1`.
- Otherwise, return the maximum distance among all nodes.

**Complexity**

- Time complexity: `O((V + E) log V)`
- Space complexity: `O(V + E)`
**Java**

**Python**

   ______
  /|_||_\`.__
 (   _    _ _\
 =`-(_)--(_)-'

_Explanation source: [original post](https://leetcode.com/problems/network-delay-time/solutions/8330361/)_

```python
import heapq
from typing import List

class Solution0743_NetworkDelayTime_Approach2:
    def networkDelayTime(self, times: List[List[int]], n: int, k: int) -> int:

        adj = [[] for _ in range(n + 1)]

        for u, v, w in times:
            adj[u].append((v, w))

        dist = [float('inf')] * (n + 1)
        dist[k] = 0

        pq = [(0, k)]

        while pq:

            dis, node = heapq.heappop(pq)

            if dis > dist[node]:
                continue

            for adjNode, wt in adj[node]:

                if dis + wt < dist[adjNode]:

                    dist[adjNode] = dis + wt
                    heapq.heappush(pq, (dist[adjNode], adjNode))

        ans = 0

        for i in range(1, n + 1):

            if dist[i] == float('inf'):
                return -1

            ans = max(ans, dist[i])

        return ans
```

### 🐍 Python 3: Dijkstra’s Algorithm || Priority Queue || BFS || Explanation || Complexities — [`Solution0743_NetworkDelayTime_Approach3.py`](./Solution0743_NetworkDelayTime_Approach3.py)

#### 📝 Explanation

**Intuition**

We need to determine the shortest time required for a signal to reach all nodes in a network. This problem is similar to finding the **shortest path** in a weighted graph, where each edge represents the travel time.

The best approach to solve this problem is **Dijkstra’s Algorithm**, which efficiently finds the shortest path from a single source to all other nodes.

---

**Approach**

1. **Graph Representation:**
   - Convert the list of `times` into an **adjacency list**, where each node stores its neighbors and the corresponding travel time.
   - Since node numbers start from `1` to `n`, we use **1-based indexing**.

2. **Dijkstra’s Algorithm with Min-Heap (Priority Queue):**
   - Use a **min-heap (priority queue)** to always process the node with the **smallest known delay** first.
   - Start from node `k`, initializing its delay to `0`.
   - Maintain a `network[]` array to store the **shortest time** to reach each node, initialized to `∞` (a large value).

3. **Process Nodes Efficiently:**
   - Extract the node with the **smallest current delay** from the heap.
   - Update its neighbors if a **shorter** travel time is found.
   - Push the updated node into the heap for further processing.

4. **Find the Maximum Time:**
   - Once all reachable nodes are processed, the **maximum value** in `network[]` gives the total delay time.
   - If any node remains `∞`, return `-1` as it's **not reachable**.

---

**Algorithm Name**

This problem is solved using **Dijkstra’s Algorithm** with a **Min-Heap (Priority Queue)** for efficiency.

---

**Complexity Analysis**

**Time Complexity**

- **Graph Construction:** \(O(E)\), where \(E\) is the number of edges.
- **Dijkstra’s Algorithm:**
  - Each node is processed once: \(O(N)\).
  - Each edge is relaxed once: \(O(E)\).
  - The priority queue operations take \(O(log N)\).
- **Overall Complexity:** O((N + E) log N), where \(N\) is the number of nodes and \(E\) is the number of edges.

**Space Complexity**

- **Adjacency list storage:** \(O(N + E)\).
- **Priority queue storage:** \(O(N)\).
- **Distance array:** \(O(N)\).
- **Overall Complexity:** \(O(N + E)\).

---

**Edge Cases Considered**

✅ **Disconnected Nodes:** If any node is unreachable, return `-1`.
✅ **Single Node Case:** If `n == 1`, return `0`.
✅ **All Nodes Connected:** The algorithm efficiently finds the shortest delay time.
✅ **Multiple Paths:** The algorithm correctly updates nodes only when a shorter path is found.

This ensures the solution is **robust and efficient** for all cases. 🚀

_Explanation source: [original post](https://leetcode.com/problems/network-delay-time/solutions/6355809/)_

```python
class Solution0743_NetworkDelayTime_Approach3:
    def networkDelayTime(self, times: list[list[int]], n: int, k: int) -> int:
        # Create adjacency list representation of the graph
        adj = {i: [] for i in range(1, n + 1)}  # Using 1-based indexing

        for u, v, w in times:
            adj[u].append((v, w))

        # Min-heap (priority queue) to always process the shortest known path first
        pq = [(0, k)]  # (current time, current node)
        network = {i: float('inf') for i in range(1, n + 1)}
        network[k] = 0

        while pq:
            cur_time, cur = heapq.heappop(pq)

            # Explore all adjacent nodes
            for new_cur, weight in adj[cur]:
                new_time = cur_time + weight

                if new_time < network[new_cur]:
                    network[new_cur] = new_time
                    heapq.heappush(pq, (new_time, new_cur))

        # Find the maximum delay time among all reachable nodes
        max_time = max(network.values())
        return max_time if max_time != float('inf') else -1
```

[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #1584 — Min Cost to Connect All Points (Python)

## 📖 Problem Statement

You are given an array `points` representing integer coordinates of some points on a 2D-plane, where `points[i] = [x_i, y_i]`.

The cost of connecting two points `[x_i, y_i]` and `[x_j, y_j]` is the **manhattan distance** between them: `|x_i - x_j| + |y_i - y_j|`, where `|val|` denotes the absolute value of `val`.

Return _the minimum cost to make all points connected._ All points are connected if there is **exactly one** simple path between any two points.

**Example 1:**

![](../java/images/lc_1584_min_cost_to_connect_all_points_img1.png)
    
    
    **Input:** points = [[0,0],[2,2],[3,10],[5,2],[7,0]]
    **Output:** 20
    **Explanation:** 
    ![](../java/images/lc_1584_min_cost_to_connect_all_points_img2.png)
    We can connect the points as shown above to get the minimum cost of 20.
    Notice that there is a unique path between every pair of points.
    

**Example 2:**
    
    
    **Input:** points = [[3,12],[-2,5],[-4,1]]
    **Output:** 18
    

**Constraints:**

  * `1 <= points.length <= 1000`
  * `-10^6 <= x_i, y_i <= 10^6`
  * All pairs `(x_i, y_i)` are distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1584_MinCostToConnectAllPoints_Approach1_test.py`](../../../../../../test/python/graphs/lc_1584_min_cost_to_connect_all_points/Solution1584_MinCostToConnectAllPoints_Approach1_test.py) · [`Solution1584_MinCostToConnectAllPoints_Approach2_test.py`](../../../../../../test/python/graphs/lc_1584_min_cost_to_connect_all_points/Solution1584_MinCostToConnectAllPoints_Approach2_test.py)

### 🐍 Python 1: 【Video】Improved Prim's algorithm solution - Python, JavaScript, Java and C++ — [`Solution1584_MinCostToConnectAllPoints_Approach1.py`](./Solution1584_MinCostToConnectAllPoints_Approach1.py)

#### 📝 Explanation

**Intuition**

The main idea of this algorithm is to find the minimum cost to connect all points in a set using a greedy approach based on Prim's algorithm. It starts by selecting an arbitrary point as the initial vertex and maintains a priority queue to keep track of the minimum-cost edges to connect the vertices. The algorithm iteratively selects the edge with the smallest cost from the priority queue, adds its cost to the total minimum cost, and marks the corresponding vertex as visited. It then updates the minimum distances to the remaining unvisited vertices and adds new edges to the priority queue if they result in smaller distances. This process continues until all vertices are visited. The algorithm efficiently explores and connects vertices while minimizing the total cost of connections.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

**Prim's algorithm:**

Prim's algorithm is an algorithm for solving the optimization problem of finding the minimum spanning tree in a weighted connected graph within graph theory. A minimum spanning tree is a subset of the edges of the graph that forms a tree containing all vertices while minimizing the total weight of those edges.

**Overview of the Algorithm:**

1. Calculate the distances between each pair of points and use Prim's algorithm to form the minimum spanning tree.
2. Start from an initial point, mark it as visited, and select the point with the smallest distance among the unvisited points.
3. Calculate the distances from the selected point to the unvisited points and store them in a cache.
4. Add the minimum cost edge to the priority queue using the distances from the cache.
5. Repeat the above steps until all points are visited, and calculate the minimum cost.

**Specific Steps:**

Initial State:
- `n`: Number of points
- `min_cost`: Minimum cost (initially 0) and return value
- `visited`: A list to indicate if each point is visited (initially all False)
- `pq`: Priority queue (initially `(0, 0)` indicating starting from point 0 with cost 0)
- `cache`: Dictionary for caching distances (initially empty)

**Each Step:**

1. Pop cost and point from `pq` (start from the initial point).
2. If the point is already visited, skip this point.
3. Otherwise, mark this point as visited and add the current cost to the minimum cost.
4. Calculate distances from this point to all unvisited points and store them in the cache. Update the cache if the new distance is smaller.
5. Add the point with the smallest distance among the unvisited points to the priority queue using distances from the cache.
6. Repeat steps 3 to 5 until all points are visited.
7. Return the final minimum cost.

---

**Complexity**

**Time Complexity:**
- The code uses a priority queue (heap) to efficiently select the minimum-cost edge, and it may iterate over all points.
- The main loop runs as long as there are elements in the priority queue, which can have up to `n` elements (in the worst case).
- In each iteration of the main loop, the code performs a constant amount of work for each edge.
- Therefore, the overall time complexity of the code is O(n^2 * log(n)) due to the priority queue operations.

**Space Complexity:**
- `visited` is an array of size `n`, which requires O(n) space.
- `pq` can have up to `n` elements, which also requires O(n) space.
- `cache` is a dictionary that can store up to `n` key-value pairs, which requires O(n) space.
- Overall, the space complexity of the code is O(n).

---

**Bonus**

The above code is an improved version of the Prim's algorithm. A typical Prim's algorithm works as follows:

I believe this code is slower than the above. Because we put all distances into heap regardless of long/short distances, so we execute `while` many times.

**Python**

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/min-cost-to-connect-all-points/solutions/6280134/)_

```python
class Solution1584_MinCostToConnectAllPoints_Approach1:
    def minCostConnectPoints(self, points: List[List[int]]) -> int:
        n = len(points)
        min_cost = 0
        visited = [False] * n
        pq = [(0, 0)]  # (cost, vertex)
        cache = {0: 0}

        while pq:
            cost, u = heapq.heappop(pq)

            if visited[u]:
                continue

            visited[u] = True
            min_cost += cost

            for v in range(n):
                if not visited[v]:
                    dist = abs(points[u][0] - points[v][0]) + abs(points[u][1] - points[v][1])
                    if dist < cache.get(v, float('inf')):
                        cache[v] = dist
                        heapq.heappush(pq, (dist, v))

        return min_cost
```

### 🐍 Python 2: NeetCode Python — [`Solution1584_MinCostToConnectAllPoints_Approach2.py`](./Solution1584_MinCostToConnectAllPoints_Approach2.py)

```python
class Solution1584_MinCostToConnectAllPoints_Approach2:
    def minCostConnectPoints(self, points: List[List[int]]) -> int:
        N = len(points)
        adj = {i: [] for i in range(N)}  # i : list of [cost, node]
        for i in range(N):
            x1, y1 = points[i]
            for j in range(i + 1, N):
                x2, y2 = points[j]
                dist = abs(x1 - x2) + abs(y1 - y2)
                adj[i].append([dist, j])
                adj[j].append([dist, i])

        # Prim's
        res = 0
        visit = set()
        minH = [[0, 0]]  # [cost, point]
        while len(visit) < N:
            cost, i = heapq.heappop(minH)
            if i in visit:
                continue
            res += cost
            visit.add(i)
            for neiCost, nei in adj[i]:
                if nei not in visit:
                    heapq.heappush(minH, [neiCost, nei])
        return res
```

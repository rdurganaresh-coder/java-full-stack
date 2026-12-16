[← Back to Trees & Tries](../../README.md)

# 🧩 #2467 — Most Profitable Path in a Tree (Python)

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from `0` to `n - 1`, rooted at node `0`. You are given a 2D integer array `edges` of length `n - 1` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

At every node `i`, there is a gate. You are also given an array of even integers `amount`, where `amount[i]` represents:

  * the price needed to open the gate at node `i`, if `amount[i]` is negative, or,
  * the cash reward obtained on opening the gate at node `i`, otherwise.



The game goes on as follows:

  * Initially, Alice is at node `0` and Bob is at node `bob`.
  * At every second, Alice and Bob **each** move to an adjacent node. Alice moves towards some **leaf node** , while Bob moves towards node `0`.
  * For **every** node along their path, Alice and Bob either spend money to open the gate at that node, or accept the reward. Note that: 
    * If the gate is **already open** , no price will be required, nor will there be any cash reward.
    * If Alice and Bob reach the node **simultaneously** , they share the price/reward for opening the gate there. In other words, if the price to open the gate is `c`, then both Alice and Bob pay `c / 2` each. Similarly, if the reward at the gate is `c`, both of them receive `c / 2` each.
  * If Alice reaches a leaf node, she stops moving. Similarly, if Bob reaches node `0`, he stops moving. Note that these events are **independent** of each other.



Return _the**maximum** net income Alice can have if she travels towards the optimal leaf node._

**Example 1:**

![](../java/images/lc_2467_most_profitable_path_in_a_tree_img1.png)
    
    
    **Input:** edges = [[0,1],[1,2],[1,3],[3,4]], bob = 3, amount = [-2,4,2,-4,6]
    **Output:** 6
    **Explanation:** 
    The above diagram represents the given tree. The game goes as follows:
    - Alice is initially on node 0, Bob on node 3. They open the gates of their respective nodes.
      Alice's net income is now -2.
    - Both Alice and Bob move to node 1. 
      Since they reach here simultaneously, they open the gate together and share the reward.
      Alice's net income becomes -2 + (4 / 2) = 0.
    - Alice moves on to node 3. Since Bob already opened its gate, Alice's income remains unchanged.
      Bob moves on to node 0, and stops moving.
    - Alice moves on to node 4 and opens the gate there. Her net income becomes 0 + 6 = 6.
    Now, neither Alice nor Bob can make any further moves, and the game ends.
    It is not possible for Alice to get a higher net income.
    

**Example 2:**

![](../java/images/lc_2467_most_profitable_path_in_a_tree_img2.png)
    
    
    **Input:** edges = [[0,1]], bob = 1, amount = [-7280,2350]
    **Output:** -7280
    **Explanation:** 
    Alice follows the path 0->1 whereas Bob follows the path 1->0.
    Thus, Alice opens the gate at node 0 only. Hence, her net income is -7280. 
    

**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * `edges` represents a valid tree.
  * `1 <= bob < n`
  * `amount.length == n`
  * `amount[i]` is an **even** integer in the range `[-10^4, 10^4]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2467_MostProfitablePathInATree_Approach1_test.py`](../../../../../../test/python/trees/lc_2467_most_profitable_path_in_a_tree/Solution2467_MostProfitablePathInATree_Approach1_test.py) · [`Solution2467_MostProfitablePathInATree_Approach2_test.py`](../../../../../../test/python/trees/lc_2467_most_profitable_path_in_a_tree/Solution2467_MostProfitablePathInATree_Approach2_test.py) · [`Solution2467_MostProfitablePathInATree_Approach3_test.py`](../../../../../../test/python/trees/lc_2467_most_profitable_path_in_a_tree/Solution2467_MostProfitablePathInATree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2467_MostProfitablePathInATree_Approach1.py`](./Solution2467_MostProfitablePathInATree_Approach1.py)

```python
class Solution2467_MostProfitablePathInATree_Approach1:
    def mostProfitablePath(self, edges, bob, amount):
        n = len(amount)
        max_income = float("-inf")
        tree = [[] for _ in range(n)]
        bob_path = {}
        visited = [False] * n

        # Form tree with edges
        for edge in edges:
            tree[edge[0]].append(edge[1])
            tree[edge[1]].append(edge[0])

        # Inline DFS to find Bob's path
        def find_bob_path(node, time):
            bob_path[node] = time
            visited[node] = True

            if node == 0:
                return True
            for neighbor in tree[node]:
                if not visited[neighbor]:
                    if find_bob_path(neighbor, time + 1):
                        return True
            bob_path.pop(node, None)
            return False

        # Find the path taken by Bob
        find_bob_path(bob, 0)

        # Breadth-First Search (BFS)
        visited = [False] * n
        queue = deque([(0, 0, 0)])

        while queue:
            node, time, income = queue.popleft()

            # Alice reaches the node first
            if node not in bob_path or time < bob_path[node]:
                income += amount[node]
            elif time == bob_path[node]:  # Alice and Bob arrive together
                income += amount[node] // 2

            # Update max value if current node is a leaf
            if len(tree[node]) == 1 and node != 0:
                max_income = max(max_income, income)

            # Explore adjacent unvisited nodes
            for neighbor in tree[node]:
                if not visited[neighbor]:
                    queue.append((neighbor, time + 1, income))
            visited[node] = True

        return max_income
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2467_MostProfitablePathInATree_Approach2.py`](./Solution2467_MostProfitablePathInATree_Approach2.py)

```python
class Solution2467_MostProfitablePathInATree_Approach2:
    def mostProfitablePath(self, edges, bob, amount):
        n = len(amount)
        tree = [[] for _ in range(n)]
        bob_path = {}
        visited = [False] * n
        max_income = float("-inf")

        # Form tree with edges
        for edge in edges:
            tree[edge[0]].append(edge[1])
            tree[edge[1]].append(edge[0])

        # Depth First Search to find Bob's path
        def find_bob_path(node, time):
            bob_path[node] = time
            visited[node] = True

            if node == 0:
                return True
            for neighbor in tree[node]:
                if not visited[neighbor] and find_bob_path(neighbor, time + 1):
                    return True
            bob_path.pop(node, None)
            return False

        # Find Bob's path
        find_bob_path(bob, 0)

        # Reset visited array for Alice's path
        visited = [False] * n

        # Depth First Search to find Alice's optimal path
        def find_alice_path(node, time, income):
            nonlocal max_income
            visited[node] = True

            # Alice reaches the node first
            if node not in bob_path or time < bob_path[node]:
                income += amount[node]
            elif time == bob_path[node]:  # Alice and Bob arrive together
                income += amount[node] // 2

            # Update max value if current node is a leaf
            if len(tree[node]) == 1 and node != 0:
                max_income = max(max_income, income)
            for neighbor in tree[node]:
                if not visited[neighbor]:
                    find_alice_path(neighbor, time + 1, income)

        # Find Alice's path
        find_alice_path(0, 0, 0)

        return max_income
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2467_MostProfitablePathInATree_Approach3.py`](./Solution2467_MostProfitablePathInATree_Approach3.py)

```python
class Solution2467_MostProfitablePathInATree_Approach3:
    def mostProfitablePath(self, edges, bob, amount):
        n = len(amount)
        tree = [[] for _ in range(n)]
        distance_from_bob = [0] * n

        # Form tree with edges
        for edge in edges:
            tree[edge[0]].append(edge[1])
            tree[edge[1]].append(edge[0])

        # Depth-first search to find paths and compute max income
        def find_paths(node, parent, time):
            max_income = 0
            max_child = float("-inf")

            # Find node distances from Bob
            if node == bob:
                distance_from_bob[node] = 0
            else:
                distance_from_bob[node] = n
            for neighbor in tree[node]:
                if neighbor != parent:
                    max_child = max(
                        max_child, find_paths(neighbor, node, time + 1)
                    )
                    distance_from_bob[node] = min(
                        distance_from_bob[node], distance_from_bob[neighbor] + 1
                    )

            # Alice reaches first
            if distance_from_bob[node] > time:
                max_income += amount[node]

            # Alice and Bob reach at the same time
            elif distance_from_bob[node] == time:
                max_income += amount[node] // 2
            return (
                max_income
                if max_child == float("-inf")
                else max_income + max_child
            )

        return find_paths(0, -1, 0)
```

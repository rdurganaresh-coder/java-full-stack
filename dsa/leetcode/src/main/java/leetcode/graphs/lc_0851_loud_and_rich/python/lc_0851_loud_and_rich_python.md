[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #851 — Loud and Rich (Python)

## 📖 Problem Statement

There is a group of `n` people labeled from `0` to `n - 1` where each person has a different amount of money and a different level of quietness.

You are given an array `richer` where `richer[i] = [a_i, b_i]` indicates that `a_i` has more money than `b_i` and an integer array `quiet` where `quiet[i]` is the quietness of the `i^th` person. All the given data in richer are **logically correct** (i.e., the data will not lead you to a situation where `x` is richer than `y` and `y` is richer than `x` at the same time).

Return _an integer array_`answer` _where_`answer[x] = y` _if_`y` _is the least quiet person (that is, the person_`y` _with the smallest value of_`quiet[y]`_) among all people who definitely have equal to or more money than the person_`x`.

**Example 1:**
    
    
    **Input:** richer = [[1,0],[2,1],[3,1],[3,7],[4,3],[5,3],[6,3]], quiet = [3,2,5,4,6,1,7,0]
    **Output:** [5,5,2,5,4,5,6,7]
    **Explanation:** 
    answer[0] = 5.
    Person 5 has more money than 3, which has more money than 1, which has more money than 0.
    The only person who is quieter (has lower quiet[x]) is person 7, but it is not clear if they have more money than person 0.
    answer[7] = 7.
    Among all people that definitely have equal to or more money than person 7 (which could be persons 3, 4, 5, 6, or 7), the person who is the quietest (has lower quiet[x]) is person 7.
    The other answers can be filled out with similar reasoning.
    

**Example 2:**
    
    
    **Input:** richer = [], quiet = [0]
    **Output:** [0]
    

**Constraints:**

  * `n == quiet.length`
  * `1 <= n <= 500`
  * `0 <= quiet[i] < n`
  * All the values of `quiet` are **unique**.
  * `0 <= richer.length <= n * (n - 1) / 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * All the pairs of `richer` are **unique**.
  * The observations in `richer` are all logically consistent.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0851_LoudAndRich_Approach1_test.py`](../../../../../../test/python/graphs/lc_0851_loud_and_rich/Solution0851_LoudAndRich_Approach1_test.py) · [`Solution0851_LoudAndRich_Approach2_test.py`](../../../../../../test/python/graphs/lc_0851_loud_and_rich/Solution0851_LoudAndRich_Approach2_test.py) · [`Solution0851_LoudAndRich_Approach3_test.py`](../../../../../../test/python/graphs/lc_0851_loud_and_rich/Solution0851_LoudAndRich_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0851_LoudAndRich_Approach1.py`](./Solution0851_LoudAndRich_Approach1.py)

```python
class Solution0851_LoudAndRich_Approach1(object):
    def loudAndRich(self, richer, quiet):
        N = len(quiet)
        graph = [[] for _ in xrange(N)]
        for u, v in richer:
            graph[v].append(u)

        answer = [None] * N
        def dfs(node):
            #Want least quiet person in this subtree
            if answer[node] is None:
                answer[node] = node
                for child in graph[node]:
                    cand = dfs(child)
                    if quiet[cand] < quiet[answer[node]]:
                        answer[node] = cand
            return answer[node]

        return map(dfs, range(N))
```

### 🐍 Python 2: Topological sort || BFS solution || Explanation || Edge cases || Complexities Explained — [`Solution0851_LoudAndRich_Approach2.py`](./Solution0851_LoudAndRich_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem requires determining the quietest person (least quietness value) among all people who are richer than or equal to a given person. This means we need to explore the graph of "richer relationships" and propagate the quietness value to all dependent nodes. A node is "dependent" on another if it is less wealthy.

Since the "richer" relationships form a Directed Acyclic Graph (DAG), we can solve the problem using **Topological Sort**. We process nodes in the order of their in-degree (dependency), ensuring all prerequisite nodes for a person are processed before the person itself.

---

**Approach**

1. **Graph Representation**:
   - Represent the "richer" relationships as a directed graph where:
     - If \(a \rightarrow b\) (i.e., `richer[i] = [a, b]`), person \(a\) is richer than person \(b\).
   - Store this graph as an adjacency list and calculate the **in-degree** for each node.

2. **Initialization**:
   - Start with an `ans` array where `ans[i] = i`, meaning initially, each person is the quietest person for themselves.
   - Use a queue to store nodes with in-degree \(0\), i.e., those with no prerequisites.

3. **Topological Sort and Propagation**:
   - Perform a **Breadth-First Search (BFS)** using Kahn's Algorithm.
   - For each node processed:
     - Check its neighbors in the graph.
     - If the current node's `quiet` value is smaller than the neighbor's quietest value, update the neighbor's answer:

     - Decrement the neighbor's in-degree and add it to the queue if its in-degree becomes 0.

4. **Return the Result**:
   - After processing all nodes, `ans[i]` contains the quietest person reachable (directly or indirectly) from each person \(i\).

---

**How and Why It Works**

1. **Why Topological Sort?**
   - The "richer" relationship graph is a DAG (Directed Acyclic Graph), meaning it has no cycles. Topological sort ensures we process each person only after all their richer prerequisites are processed.

2. **How the Quietness Value Propagates**:
   - For every person \(b\) richer than person \(a\), if \(a\)'s quietness is smaller than the quietest person reachable by \(b\), we update \(b\)'s quietest person to \(a\)'s quietest person.
   - This works because richer relationships are transitive. If \(a \rightarrow b \rightarrow c\), \(c\) is influenced by \(a\)'s quietness.

3. **Why It Handles All Cases?**
   - Since the graph is traversed in topological order, by the time we process a node, all its prerequisites (richer people) have been processed. This ensures we don't miss any transitive dependencies.

---

**Complexity**

- **Time Complexity**:
  - Constructing the graph and calculating in-degrees: \(O(E)\), where \(E\) is the number of relationships in `richer`.
  - BFS traversal and propagation: \(O(V + E)\), where \(V\) is the number of people.
  - Total: \(O(V + E)\).

- **Space Complexity**:
  - Storing the graph as an adjacency list: \(O(E)\).
  - Arrays for `indegree`, `ans`, and the queue: \(O(V)\).
  - Total: \(O(V + E)\).

---

**Edge Cases**

1. **Single Person**:
   - If \(n = 1\) (only one person), there are no richer relationships, and the answer is \([0]\).

2. **No Richer Relationships**:
   - If `richer` is empty, every person is their own quietest person, so the answer is \([0, 1, 2, \dots, n-1]\).

3. **All People Equally Quiet**:
   - If all quietness values are the same, the result is \([0, 1, 2, \dots, n-1]\) because no propagation is necessary.

4. **Chains of Dependency**:
   - For relationships like `richer = [[0, 1], [1, 2], [2, 3]]` and `quiet = [3, 2, 1, 0]`, the quietest person for any node \(x\) will be \(0\), as the dependencies propagate fully.

5. **Disconnected Graph**:
   - If some people have no richer relationships (disconnected nodes), they remain their own quietest person. For example:
     - `richer = [[0, 1]]`, `quiet = [3, 2, 1]`: Node 2 will not be influenced and remains its own quietest person.

_Explanation source: [original post](https://leetcode.com/problems/loud-and-rich/solutions/6223524/)_

```python
class Solution0851_LoudAndRich_Approach2:
    def loudAndRich(self, richer: List[List[int]], quiet: List[int]) -> List[int]:
        n = len(quiet)
        graph = [[] for _ in range(n)]
        indegree = [0] * n
        ans = list(range(n))

        for rich in richer:
            graph[rich[0]].append(rich[1])
            indegree[rich[1]] += 1

        q = deque()
        for i in range(n):
            if indegree[i] == 0:
                q.append(i)

        while q:
            node = q.popleft()

            for neighbor in graph[node]:
                if quiet[ans[node]] < quiet[ans[neighbor]]:
                    ans[neighbor] = ans[node]

                indegree[neighbor] -= 1
                if indegree[neighbor] == 0:
                    q.append(neighbor)

        return ans
```

### 🐍 Python 3: Simple DFS Solution — [`Solution0851_LoudAndRich_Approach3.py`](./Solution0851_LoudAndRich_Approach3.py)

```python
class Solution0851_LoudAndRich_Approach3:
    def loudAndRich(self, richer: List[List[int]], quiet: List[int]) -> List[int]:
        # build the graph
        graph = defaultdict(list)
        # include itself and richer person
        for a,b in richer:
            graph[b].append(a)
        n = len(quiet)
        answer = [-1] * n
        def dfs(i):
            if answer[i] != -1:
                return answer[i]
            # assign with self first
            answer[i] = i

            for nei in graph[i]:
                item = dfs(nei)
                # check neighbor's quietness
                if quiet[item] < quiet[answer[i]]:
                    # index needs to be stored
                    answer[i] = item
            return answer[i]

        # lets process every node
        for i in range(n):
            val = dfs(i)

        return answer
```

[← Back to Binary Search](../../README.md)

# 🧩 #1782 — Count Pairs Of Nodes (Python)

## 📖 Problem Statement

You are given an undirected graph defined by an integer `n`, the number of nodes, and a 2D integer array `edges`, the edges in the graph, where `edges[i] = [u_i, v_i]` indicates that there is an **undirected** edge between `u_i` and `v_i`. You are also given an integer array `queries`.

Let `incident(a, b)` be defined as the **number of edges** that are connected to **either** node `a` or `b`.

The answer to the `j^th` query is the **number of pairs** of nodes `(a, b)` that satisfy **both** of the following conditions:

  * `a < b`
  * `incident(a, b) > queries[j]`



Return _an array_`answers` _such that_`answers.length == queries.length` _and_`answers[j]`_is the answer of the_`j^th` _query_.

Note that there can be **multiple edges** between the same two nodes.

**Example 1:**

![](../java/images/lc_1782_count_pairs_of_nodes_img1.png)
    
    
    **Input:** n = 4, edges = [[1,2],[2,4],[1,3],[2,3],[2,1]], queries = [2,3]
    **Output:** [6,5]
    **Explanation:** The calculations for incident(a, b) are shown in the table above.
    The answers for each of the queries are as follows:
    - answers[0] = 6. All the pairs have an incident(a, b) value greater than 2.
    - answers[1] = 5. All the pairs except (3, 4) have an incident(a, b) value greater than 3.
    

**Example 2:**
    
    
    **Input:** n = 5, edges = [[1,5],[1,5],[3,4],[2,5],[1,3],[5,1],[2,3],[2,5]], queries = [1,2,3,4,5]
    **Output:** [10,10,9,8,6]
    

**Constraints:**

  * `2 <= n <= 2 * 10^4`
  * `1 <= edges.length <= 10^5`
  * `1 <= u_i, v_i <= n`
  * `u_i != v_i`
  * `1 <= queries.length <= 20`
  * `0 <= queries[j] < edges.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1782_CountPairsOfNodes_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1782_count_pairs_of_nodes/Solution1782_CountPairsOfNodes_Approach1_test.py) · [`Solution1782_CountPairsOfNodes_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1782_count_pairs_of_nodes/Solution1782_CountPairsOfNodes_Approach2_test.py)

### 🐍 Python 1: two pointers — [`Solution1782_CountPairsOfNodes_Approach1.py`](./Solution1782_CountPairsOfNodes_Approach1.py)

```python
class Solution1782_CountPairsOfNodes_Approach1:
    def countPairs(self, n: int, edges: List[List[int]], queries: List[int]) -> List[int]:

        between = defaultdict(int)
        for a, b in edges:
            between[min(a, b), max(a, b)] += 1

        adjMap = defaultdict(list)
        for a, b in edges:
            adjMap[a].append(b)
            adjMap[b].append(a)

        uniqEdges = set()
        for a, b in edges:
            uniqEdges.add((min(a, b), max(a, b)))

        adjSizes = []
        for node in range(1, n + 1):
            adjSizes.append(len(adjMap[node]))
        adjSizes.sort()

        def solveQ(q):
            # every pair must have more total edges than q
            total = 0
            r = n - 1
            # we want to fit as much as possible
            for l in range(n):
                # if r shrunk a lot we basically step it back up
                r = max(r, l)
                # shrink while valid, r will then end up at the rightmost invalid one where the sum is too small    
                while (adjSizes[l] + adjSizes[r] > q) and r > l:
                    r -= 1
                gained = n - r - 1
                total += gained

            for a, b in uniqEdges:
                sz = len(adjMap[a]) + len(adjMap[b])
                if sz > q and sz - between[min(a, b), max(a, b)] <= q:
                    total -= 1

            return total

        return [solveQ(q) for q in queries]
```

### 🐍 Python 2: Python3. Using Binary Search.  — [`Solution1782_CountPairsOfNodes_Approach2.py`](./Solution1782_CountPairsOfNodes_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-of-nodes/solutions/7232204/)_

```python
class Solution1782_CountPairsOfNodes_Approach2:
    def countPairs(self, n: int, edges: List[List[int]], queries: List[int]) -> List[int]:

        x = defaultdict(set)
        edge = [0]*n
        edge_pair = defaultdict(int)

        for i,j in edges:
            x[i-1].add(j-1)
            x[j-1].add(i-1)
            edge[i-1]+=1
            edge[j-1]+=1
            edge_pair[i-1,j-1]+=1
            edge_pair[j-1,i-1]+=1

        res = sorted(edge)

        def binse(threshold):
            i = 0
            j = n - 1
            ans = n
            while i<=j:
                mid = (i+j)//2
                if res[mid]>threshold:
                    ans = mid 
                    j = mid-1
                else:
                    i = mid+1

            return n - ans 


        def f(i):

            v.add(i)
            a = binse(query - edge[i])

            if edge[i] > query - edge[i]:
                a-=1

            #print(query, i, a, edge[i])

            for j in x[i]:

                if edge[j] > query - edge[i] and edge[j] - edge_pair[i,j] <= query - edge[i]:
                    a -= 1


                if j not in v:
                    f(j)
            nonlocal ans 
            ans += a


        final_result = []


        for query in queries:
            v = set()
            ans = 0

            for j in range(n):
                if j not in v:
                    f(j)

            final_result.append(ans//2)

        return final_result
```

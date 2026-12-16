[← Back to Trees & Tries](../../README.md)

# 🧩 #1938 — Maximum Genetic Difference Query (Python)

## 📖 Problem Statement

There is a rooted tree consisting of `n` nodes numbered `0` to `n - 1`. Each node's number denotes its **unique genetic value** (i.e. the genetic value of node `x` is `x`). The **genetic difference** between two genetic values is defined as the **bitwise-****XOR** of their values. You are given the integer array `parents`, where `parents[i]` is the parent for node `i`. If node `x` is the **root** of the tree, then `parents[x] == -1`.

You are also given the array `queries` where `queries[i] = [node_i, val_i]`. For each query `i`, find the **maximum genetic difference** between `val_i` and `p_i`, where `p_i` is the genetic value of any node that is on the path between `node_i` and the root (including `node_i` and the root). More formally, you want to maximize `val_i XOR p_i`.

Return _an array_`ans` _where_`ans[i]`_is the answer to the_`i^th` _query_.

**Example 1:**

![](../java/images/lc_1938_maximum_genetic_difference_query_img1.png)
    
    
    **Input:** parents = [-1,0,1,1], queries = [[0,2],[3,2],[2,5]]
    **Output:** [2,3,7]
    **Explanation:** The queries are processed as follows:
    - [0,2]: The node with the maximum genetic difference is 0, with a difference of 2 XOR 0 = 2.
    - [3,2]: The node with the maximum genetic difference is 1, with a difference of 2 XOR 1 = 3.
    - [2,5]: The node with the maximum genetic difference is 2, with a difference of 5 XOR 2 = 7.
    

**Example 2:**

![](../java/images/lc_1938_maximum_genetic_difference_query_img2.png)
    
    
    **Input:** parents = [3,7,-1,2,0,7,0,2], queries = [[4,6],[1,15],[0,5]]
    **Output:** [6,14,7]
    **Explanation:** The queries are processed as follows:
    - [4,6]: The node with the maximum genetic difference is 0, with a difference of 6 XOR 0 = 6.
    - [1,15]: The node with the maximum genetic difference is 1, with a difference of 15 XOR 1 = 14.
    - [0,5]: The node with the maximum genetic difference is 2, with a difference of 5 XOR 2 = 7.
    

**Constraints:**

  * `2 <= parents.length <= 10^5`
  * `0 <= parents[i] <= parents.length - 1` for every node `i` that is **not** the root.
  * `parents[root] == -1`
  * `1 <= queries.length <= 3 * 10^4`
  * `0 <= node_i <= parents.length - 1`
  * `0 <= val_i <= 2 * 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1938_MaximumGeneticDifferenceQuery_Approach1_test.py`](../../../../../../test/python/trees/lc_1938_maximum_genetic_difference_query/Solution1938_MaximumGeneticDifferenceQuery_Approach1_test.py) · [`Solution1938_MaximumGeneticDifferenceQuery_Approach2_test.py`](../../../../../../test/python/trees/lc_1938_maximum_genetic_difference_query/Solution1938_MaximumGeneticDifferenceQuery_Approach2_test.py)

### 🐍 Python 1: Python Hard — [`Solution1938_MaximumGeneticDifferenceQuery_Approach1.py`](./Solution1938_MaximumGeneticDifferenceQuery_Approach1.py)

```python
class BitTrieNode:
    def __init__(self):
        self.count = 0
        self.child = {}

class BitTrie:
    def __init__(self):
        self.root = BitTrieNode()

    def increase(self, number, d):
        cur = self.root 
        for i in range(17, -1, -1):
            bit = (number >> i) & 1

            if bit not in cur.child: 
                cur.child[bit] = BitTrieNode()

            cur = cur.child[bit]
            cur.count += d

    def findMax(self, number):

        cur, ans = self.root, 0
        for i in range(17, -1, -1):

            bit = (number >> i) & 1

            if (1-bit) in cur.child and cur.child[1-bit].count > 0:
                cur = cur.child[1 - bit]
                ans |= (1 << i)

            # elif bit in cur.child and cur.child[bit].count > 0:
            #     cur = cur.child[bit]
            else:
                cur = cur.child[bit]

            # else:
            #     return ans

        return ans

class Solution1938_MaximumGeneticDifferenceQuery_Approach1:
    def maxGeneticDifference(self, parents: List[int], qs: List[List[int]]) -> List[int]:

        lookup = defaultdict(list)

        T = BitTrie()

        start = 0

        queries = defaultdict(list)

        for u, v in enumerate(parents):
            lookup[v].append(u)
            if v == -1:
                start = u

        for index, (node, val) in enumerate(qs):
            queries[node].append((index, val))


        ans = [None] * len(qs)


        def dfs(u):
            T.increase(u, 1)

            for index, val in queries[u]:
                ans[index] = T.findMax(val)

            for v in lookup[u]:
                dfs(v)


            T.increase(u, -1)



        dfs(start)

        return ans
```

### 🐍 Python 2: 1938. Maximum Genetic Difference Query — [`Solution1938_MaximumGeneticDifferenceQuery_Approach2.py`](./Solution1938_MaximumGeneticDifferenceQuery_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-genetic-difference-query/solutions/6289270/)_

```python
class PrefixTree:
    def __init__(self):
        self.children = {}
        self.visit_count = 0

    def modify(self, value, change):
        node = self
        for bit_position in range(17, -1, -1):
            bit = (value >> bit_position) & 1
            if bit not in node.children:
                node.children[bit] = PrefixTree()
            node = node.children[bit]
            node.visit_count += change

    def getOptimalXOR(self, value):
        node, result = self, 0
        for bit_position in range(17, -1, -1):
            bit = (value >> bit_position) & 1
            opposite_bit = 1 - bit
            if opposite_bit in node.children and node.children[opposite_bit].visit_count > 0:
                node = node.children[opposite_bit]
                result |= (1 << bit_position)
            else:
                node = node.children[bit]
        return result


class Solution1938_MaximumGeneticDifferenceQuery_Approach2:
    def maxGeneticDifference(self, parents: List[int], queries: List[List[int]]) -> List[int]:
        num_nodes, num_queries = len(parents), len(queries)
        answers = [-1] * num_queries
        prefix_tree = PrefixTree()
        adjacency_list = [[] for _ in range(num_nodes)]
        query_map = [[] for _ in range(num_nodes)]
        root = -1

        for idx, parent in enumerate(parents):
            if parent == -1:
                root = idx
            else:
                adjacency_list[parent].append(idx)

        for idx, (node, value) in enumerate(queries):
            query_map[node].append((value, idx))

        def depth_first_search(node):
            prefix_tree.modify(node, 1)
            for query_value, query_idx in query_map[node]:
                answers[query_idx] = prefix_tree.getOptimalXOR(query_value)
            for child in adjacency_list[node]:
                depth_first_search(child)
            prefix_tree.modify(node, -1)

        depth_first_search(root)
        return answers
```

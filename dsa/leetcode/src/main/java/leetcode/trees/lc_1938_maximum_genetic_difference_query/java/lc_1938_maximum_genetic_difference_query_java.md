<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1938 — Maximum Genetic Difference Query

### *Trees & Tries · Array, Hash Table, Bit Manipulation, Depth-First Search, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1938** | 🔴 Hard | Array, Hash Table, Bit Manipulation, Depth-First Search, Trie | [`Solution1938_MaximumGeneticDifferenceQuery_Approach1.java`](./Solution1938_MaximumGeneticDifferenceQuery_Approach1.java) · [`Solution1938_MaximumGeneticDifferenceQuery_Approach2.java`](./Solution1938_MaximumGeneticDifferenceQuery_Approach2.java) · [`Solution1938_MaximumGeneticDifferenceQuery_Approach3.java`](./Solution1938_MaximumGeneticDifferenceQuery_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-genetic-difference-query/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a rooted tree consisting of `n` nodes numbered `0` to `n - 1`. Each node's number denotes its **unique genetic value** (i.e. the genetic value of node `x` is `x`). The **genetic difference** between two genetic values is defined as the **bitwise-****XOR** of their values. You are given the integer array `parents`, where `parents[i]` is the parent for node `i`. If node `x` is the **root** of the tree, then `parents[x] == -1`.

You are also given the array `queries` where `queries[i] = [node_i, val_i]`. For each query `i`, find the **maximum genetic difference** between `val_i` and `p_i`, where `p_i` is the genetic value of any node that is on the path between `node_i` and the root (including `node_i` and the root). More formally, you want to maximize `val_i XOR p_i`.

Return _an array_`ans` _where_`ans[i]`_is the answer to the_`i^th` _query_.

**Example 1:**

![](./images/lc_1938_maximum_genetic_difference_query_img1.png)
    
    
    **Input:** parents = [-1,0,1,1], queries = [[0,2],[3,2],[2,5]]
    **Output:** [2,3,7]
    **Explanation:** The queries are processed as follows:
    - [0,2]: The node with the maximum genetic difference is 0, with a difference of 2 XOR 0 = 2.
    - [3,2]: The node with the maximum genetic difference is 1, with a difference of 2 XOR 1 = 3.
    - [2,5]: The node with the maximum genetic difference is 2, with a difference of 5 XOR 2 = 7.
    

**Example 2:**

![](./images/lc_1938_maximum_genetic_difference_query_img2.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Easy Java Solution using Trie and DFS — [`Solution1938_MaximumGeneticDifferenceQuery_Approach1.java`](./Solution1938_MaximumGeneticDifferenceQuery_Approach1.java)

#### 📝 Explanation

**Explanation of the Code**

This Java solution solves the problem of finding the maximum XOR genetic difference between nodes in a tree. The implementation uses a **Trie** data structure to efficiently handle bitwise operations. Below is a detailed explanation of the code, its intuition, working, and complexity.

---

**Key Components**

1. **Trie Class:**
   - The `Trie` class represents a binary Trie to store numbers in their binary form.
   - Each node has:
     - `val`: The value stored in the Trie (used for leaf nodes).
     - `child`: An array of size 2, representing the binary tree for `0` and `1`.
     - `ct`: A counter for the number of values passing through the node.

2. **Tree Construction:**
   - The input `parents` array describes the parent-child relationship in a tree, where `parents[i]` is the parent of node `i`. A value of `-1` indicates the root.

3. **Queries:**
   - Each query consists of a node and a value. The goal is to compute the maximum XOR of the value with any ancestor of the node.

---

**Algorithm Intuition**

1. **Trie for Bitwise Operations:**
   - XOR operations can be optimized using a Trie. By storing numbers in binary format, we can traverse the Trie to find the number that maximizes the XOR for a given input.

2. **DFS on the Tree:**
   - Starting from the root, perform a depth-first search (DFS) on the tree.
   - Use the Trie to:
     - Add the current node's value when visiting it.
     - Remove it after processing its subtree (to maintain the current path).

3. **Handling Queries:**
   - While visiting a node, resolve all queries associated with it.
   - For each query, find the number in the Trie that gives the maximum XOR with the query value.

4. **Efficiency:**
   - The Trie structure ensures that inserting, removing, and querying numbers (32-bit integers) are efficient.

---

**Working of Key Methods**

1. **`add(int val)`**
   - Adds a number to the Trie in binary format.
   - Updates the count `ct` for each bit to track how many numbers pass through that node.

2. **`remove(int val)`**
   - Removes a number from the Trie by decrementing the count `ct`.
   - Deletes nodes with `ct = 0` to optimize space.

3. **`getMax(int val)`**
   - Finds the number in the Trie that maximizes the XOR with `val`.
   - Prefers the opposite bit (`invBit`) at each level to maximize XOR.

4. **`dfs(...)`**
   - Performs a DFS on the tree.
   - For each node:
     - Adds its value to the Trie.
     - Resolves queries associated with the node using the Trie.
     - Recursively processes its children.
     - Removes the node's value from the Trie after processing.

5. **`maxGeneticDifference(...)`**
   - Constructs the tree and query maps.
   - Identifies the root and starts the DFS to resolve all queries.

---

**Complexity Analysis**

1. **Time Complexity:**
   - **Trie Operations (Add, Remove, Query):** O(32) = O(1) (since integers have 32 bits).
   - **DFS Traversal:**
     - Each node is visited once → O(n).
     - Queries are processed in constant time per query → O(q).
   - Overall: **O((n + q) * 32) ≈ O(n + q)**.

2. **Space Complexity:**
   - Trie nodes are created dynamically:
     - Worst case: O(n * 32) ≈ O(n).
   - Additional space for the adjacency list and query map → O(n + q).

_Explanation source: [original post](https://leetcode.com/problems/maximum-genetic-difference-query/solutions/6294394/)_

```java
import java.util.*;

public class Solution1938_MaximumGeneticDifferenceQuery_Approach1 {
    class Trie{
        int val;
        Trie[] child;
        int ct;

        public Trie(){
            this.val = -1;
            this.child = new Trie[2];
            this.ct = 0;
        }
    }

    Trie root;

    private void add(int val){
        Trie node = root;

        for(int i = 31;i >= 0;i--){
            int bit = (val >> i) & 1;

            if(node.child[bit] == null){
                node.child[bit] = new Trie();
            }
 
            node = node.child[bit];
            node.ct++;
        }

        node.val = val;
    }

    private void remove(int val){
        Trie node = root;
    
        for(int i = 31; i >= 0; i--){
            int bit = (val >> i) & 1;

            node.child[bit].ct--;

            if(node.child[bit].ct == 0){
                node.child[bit] = null;
                break;
            }
            
            node = node.child[bit];
        }
    }

    private int getMax(int val){
        Trie node = root;

        for(int i = 31;i >= 0;i--){
            int bit = (val >> i) & 1;
            int invBit = (bit == 0) ? 1 : 0;

            if(node.child[invBit] != null){
                node = node.child[invBit];
            }
            else{
                node = node.child[bit];
            }
        }

        return node.val;
    }

    private void dfs(HashMap<Integer, List<int[]>> QueryMap, HashMap<Integer, List<Integer>> adj, int[] ans, int node){
        add(node);

        for(int[] it : QueryMap.getOrDefault(node, new ArrayList<>())){
            ans[it[0]] = it[1] ^ getMax(it[1]);
        }

        for(int it : adj.getOrDefault(node, new ArrayList<>())){
            dfs(QueryMap, adj, ans, it);
        }

        remove(node);
    }

    public int[] maxGeneticDifference(int[] parents, int[][] queries) {
        root = new Trie();

        HashMap<Integer, List<int[]>> QueryMap = new HashMap<>();
        HashMap<Integer, List<Integer>> adj = new HashMap<>();

        for(int i = 0;i < parents.length;i++){
            adj.computeIfAbsent(parents[i], k -> new ArrayList<>()).add(i);
        }

        for(int i = 0;i < queries.length;i++){
            QueryMap.computeIfAbsent(queries[i][0], k-> new ArrayList<>()).add(new int[]{i, queries[i][1]});
        }

        int[] ans = new int[queries.length];

        for(int i = 0;i < parents.length;i++){
            if(parents[i] == -1){
                dfs(QueryMap, adj, ans, i);
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: Bit Trie on Tree Path | Efficient DFS Solution  — [`Solution1938_MaximumGeneticDifferenceQuery_Approach2.java`](./Solution1938_MaximumGeneticDifferenceQuery_Approach2.java)

#### 📝 Explanation

**Intuition**

For each query `[node, val]`, we need the maximum value of `val ^ x` where `x` is any ancestor of `node` (including the node itself).

A brute-force approach would be to collect all ancestors for every query and compute XOR one by one, but that would be too slow.

The key observation is:

- while doing a DFS from the root to a node, the current DFS path contains exactly all ancestors of that node.
- if we maintain these ancestor values in a **bitwise Trie**, we can quickly find the number that gives the maximum XOR with `val`.

So during DFS:
- **insert** the current node value into the Trie,
- answer all queries attached to that node,
- recursively process children,
- **remove** the current node value when backtracking.

This ensures the Trie always contains only the ancestors of the current node.

**Approach**

**1. Build the tree**

The `parent` array represents a rooted tree.

- If `parent[i] == -1`, then `i` is the root.
- Otherwise, `parent[i]` is the parent of node `i`.

So we create an adjacency list `tree` to store children of each node.

**2. Group queries by node**

Each query is of the form `[node, val]`.

Since queries should be answered when we are visiting that node in DFS, we store all queries corresponding to a node in a map:

- key = node
- value = list of `{val, queryIndex}`

This helps us fill the answer array in the original order.

**3. Use a binary Trie for maximum XOR**

Each node value is just its index, and we insert these ancestor indices into a binary Trie.

For each number:
- we process bits from `31` down to `0`
- each Trie node has:
  - `links[0]` and `links[1]`
  - `cnt` = how many numbers currently pass through that node

Why `cnt`?
Because during backtracking in DFS, we remove numbers from the Trie.
So `cnt` tells us whether a branch is still active.

**4. DFS traversal**

At each node:
1. Insert the node value into the Trie.
2. Answer all queries for this node using `getmaxXOR(val)`.
3. DFS into all children.
4. Remove the node value from the Trie before returning.

This guarantees that the Trie always stores exactly the current root-to-node path.

**Complexity**

- Time complexity: `O((n + q) * 32)`

  - Building the tree: `O(n)`
  - Grouping queries: `O(q)`
  - Each insert/remove/query in Trie takes `O(32)`
  - Each node is inserted and removed once, and each query is answered once

  So total complexity is `O(n * 32 + q * 32)`, which simplifies to `O((n + q) * 32)`.

- Space complexity: `O(n * 32 + q)`

  - Tree adjacency list: `O(n)`
  - Query map: `O(q)`
  - Trie in the worst case: `O(n * 32)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-genetic-difference-query/solutions/8381429/)_

```java
import java.util.*;

public class Solution1938_MaximumGeneticDifferenceQuery_Approach2 {
    class Node {
        Node[] links;
        int cnt;

        Node() {
            links = new Node[2];
            cnt = 0;
        }
    }

    class Trie {
        Node root;

        Trie() {
            root = new Node();
        }

        void insert(int num) {
            Node curr = root;
            for (int i = 31; i >= 0; i--) {
                int bit = (num >> i) & 1;
                if (curr.links[bit] == null) curr.links[bit] = new Node();
                curr = curr.links[bit];
                curr.cnt++;
            }
        }

        void remove(int num) {
            Node curr = root;
            for (int i = 31; i >= 0; i--) {
                int bit = (num >> i) & 1;
                curr = curr.links[bit];
                curr.cnt--;
            }
        }

        int getmaxXOR(int val) {
            Node curr = root;
            int ans = 0;

            for (int i = 31; i >= 0; i--) {
                int bit = (val >> i) & 1;

                if (curr.links[1 - bit] != null && curr.links[1 - bit].cnt != 0) {
                    ans |= (1 << i);
                    curr = curr.links[1 - bit];
                } 
                else curr = curr.links[bit];
            }
            return ans;
        }
    }

    public int[] res;
    public HashMap<Integer, List<int[]>> map;
    public List<List<Integer>> tree;
    public Trie t;

    public int[] maxGeneticDifference(int[] parent, int[][] q) {
        tree = new ArrayList<>();
        int n = parent.length;

        for (int i = 0; i < n; i++) tree.add(new ArrayList<>());

        int root = -1;
        for (int i = 0; i < n; i++) {
            if (parent[i] == -1) {
                root = i;
                continue;
            }
            tree.get(parent[i]).add(i);
        }

        map = new HashMap<>();
        for (int i = 0; i < q.length; i++) {
            map.putIfAbsent(q[i][0], new ArrayList<>());
            map.get(q[i][0]).add(new int[]{q[i][1], i});
        }

        t = new Trie();
        res = new int[q.length];

        dfs(root);
        return res;
    }

    public void dfs(int root) {
        t.insert(root);

        if (map.containsKey(root)) {
            List<int[]> rootq = map.get(root);
            for (int[] qs : rootq) {
                int maxxor = t.getmaxXOR(qs[0]);
                res[qs[1]] = maxxor;
            }
        }

        for (int child : tree.get(root)) dfs(child);

        t.remove(root);
    }
}
```

### 💡 Approach 3: Java BitTree Solution — [`Solution1938_MaximumGeneticDifferenceQuery_Approach3.java`](./Solution1938_MaximumGeneticDifferenceQuery_Approach3.java)

```java
import java.util.*;

class BitTrie{
    BitTrie bit[];
    int cnt;
    BitTrie(){
        cnt = 0;
        bit = new BitTrie[2];
    }
    public void addNum(int n){
        BitTrie curr = this;
        for(int i = 30; i >= 0; i--){
            int r = (n&(1<<i)) == 0? 0 : 1;
            if(curr.bit[r] == null)    curr.bit[r] = new BitTrie();
            curr = curr.bit[r];
            curr.cnt++;
        }
    }
    public void removeNum(int n){
        BitTrie curr = this;
        for(int i = 30; i >= 0; i--){
            int r = (n&(1<<i)) == 0? 0 : 1;
            curr = curr.bit[r];
            curr.cnt--;
        }
    }
}
public class Solution1938_MaximumGeneticDifferenceQuery_Approach3 {
    public int[] maxGeneticDifference(int[] parents, int[][] queries) {
        Map<Integer, List<int []>> vals = new HashMap<>();
        for(int i = 0; i < queries.length; i++){
            int q[] = queries[i];
            if(!vals.containsKey(q[0]))  vals.put(q[0], new ArrayList<>());
            vals.get(q[0]).add(new int[]{q[1], i});
        }
        Map<Integer, List<Integer>> graph = new HashMap<>();
        int root = -1;
        for(int i = 0; i < parents.length; i++){
            if(parents[i] == -1)    root = i;
            if(!graph.containsKey(parents[i]))   graph.put(parents[i], new ArrayList<>());
            graph.get(parents[i]).add(i);
        }
        BitTrie bt = new BitTrie();
        int res[] = new int[queries.length];
        dfs(bt, vals, root, graph, res);
        return res;
    }
    private void dfs(BitTrie bt, Map<Integer, List<int []>> vals, int curr, Map<Integer, List<Integer>> graph, int res[]){
        bt.addNum(curr);
        if(vals.containsKey(curr)){
            for(int val[]: vals.get(curr)){
                res[val[1]] = getMaxXor(bt, val[0]);
            }
        }
        if(graph.containsKey(curr)){
            for(int child: graph.get(curr)){
                dfs(bt, vals, child, graph, res);
            }
        }
        bt.removeNum(curr);
    }
    private int getMaxXor(BitTrie bt, int val){
        BitTrie curr = bt;
        int num = 0;
        for(int i = 30; i >= 0; i--){
            int r = 1 - ((val&(1<<i)) == 0 ? 0 : 1);
            if(curr.bit[r] != null && curr.bit[r].cnt > 0){
                curr = curr.bit[r];
                num |= (1<<i);
            }else   curr = curr.bit[1 - r];
        }
        return num;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1938_MaximumGeneticDifferenceQuery_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1938_maximum_genetic_difference_query/java/Solution1938_MaximumGeneticDifferenceQuery_Approach1Test.java)
- [`Solution1938_MaximumGeneticDifferenceQuery_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1938_maximum_genetic_difference_query/java/Solution1938_MaximumGeneticDifferenceQuery_Approach2Test.java)
- [`Solution1938_MaximumGeneticDifferenceQuery_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1938_maximum_genetic_difference_query/java/Solution1938_MaximumGeneticDifferenceQuery_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

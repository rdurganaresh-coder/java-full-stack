<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2973 — Find Number of Coins to Place in Tree Nodes

### *Trees & Tries · Dynamic Programming, Tree, Depth-First Search, Sorting, Heap (Priority Queue), DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2973** | 🔴 Hard | Dynamic Programming, Tree, Depth-First Search, Sorting, Heap (Priority Queue), DP on Trees | [`Solution2973_FindNumberOfCoinsToPlaceInTreeNodes.java`](./Solution2973_FindNumberOfCoinsToPlaceInTreeNodes.java) | [Open Problem](https://leetcode.com/problems/find-number-of-coins-to-place-in-tree-nodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an **undirected** tree with `n` nodes labeled from `0` to `n - 1`, and rooted at node `0`. You are given a 2D integer array `edges` of length `n - 1`, where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

You are also given a **0-indexed** integer array `cost` of length `n`, where `cost[i]` is the **cost** assigned to the `i^th` node.

You need to place some coins on every node of the tree. The number of coins to be placed at node `i` can be calculated as:

  * If size of the subtree of node `i` is less than `3`, place `1` coin.
  * Otherwise, place an amount of coins equal to the **maximum** product of cost values assigned to `3` distinct nodes in the subtree of node `i`. If this product is **negative** , place `0` coins.



Return _an array_`coin` _of size_`n` _such that_`coin[i]`_is the number of coins placed at node_`i` _._

**Example 1:**

![](./images/lc_2973_find_number_of_coins_to_place_in_tree_nodes_img1.png)
    
    
    **Input:** edges = [[0,1],[0,2],[0,3],[0,4],[0,5]], cost = [1,2,3,4,5,6]
    **Output:** [120,1,1,1,1,1]
    **Explanation:** For node 0 place 6 * 5 * 4 = 120 coins. All other nodes are leaves with subtree of size 1, place 1 coin on each of them.
    

**Example 2:**

![](./images/lc_2973_find_number_of_coins_to_place_in_tree_nodes_img2.png)
    
    
    **Input:** edges = [[0,1],[0,2],[1,3],[1,4],[1,5],[2,6],[2,7],[2,8]], cost = [1,4,2,3,5,7,8,-4,2]
    **Output:** [280,140,32,1,1,1,1,1,1]
    **Explanation:** The coins placed on each node are:
    - Place 8 * 7 * 5 = 280 coins on node 0.
    - Place 7 * 5 * 4 = 140 coins on node 1.
    - Place 8 * 2 * 2 = 32 coins on node 2.
    - All other nodes are leaves with subtree of size 1, place 1 coin on each of them.
    

**Example 3:**

![](./images/lc_2973_find_number_of_coins_to_place_in_tree_nodes_img3.png)
    
    
    **Input:** edges = [[0,1],[0,2]], cost = [1,2,-2]
    **Output:** [0,1,1]
    **Explanation:** Node 1 and 2 are leaves with subtree of size 1, place 1 coin on each of them. For node 0 the only possible product of cost is 2 * 1 * -2 = -4. Hence place 0 coins on node 0.
    

**Constraints:**

  * `2 <= n <= 2 * 10^4`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `cost.length == n`
  * `1 <= |cost[i]| <= 10^4`
  * The input is generated such that `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Java dfs Solution — [`Solution2973_FindNumberOfCoinsToPlaceInTreeNodes.java`](./Solution2973_FindNumberOfCoinsToPlaceInTreeNodes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

To calculate coins for current node `curr`, what information do we need?
- Number of nodes in the subtree rooted at `curr`, so that we can decide if we need to place 1 coin or not.
- Something to calculate maximum product of 3 cost values in that subtree.
  - If all costs were positive, then we would have needed maximum 3 values in that, because they will give maximum product.
  - But, here we have negative costs too. Suppose we had subtree costs as `[-100, -50, 1, 30, 5]`, then maximum product would have been $-100\\times -50\\times 30$.
  - So, we need 3 positive maximum, and 2 negative minimum.

**Approach**

All this can be stored in a class `X` as:

Now, apply DFS on the given tree starting from root `0`, going down the tree.
- Recursively call on all the children of current node. Here, we assume that these recursive calls will fill the `coins` array for complete subtree rooted at that child.
- Every child returns their object of class `X`.
- Update the information for current tree using that object.
  - Update number of nodes, by adding the child\'s subtree nodes.
  - Update 3 postive maximum and 2 negative minimum.

To calculate the maximum product, we only need 3 positive maximum and 2 negative minimum. We have two choices for maximum product:
- `posMax[0] * posMax[1] * posMax[2]`
- `negMin[0] * negMin[1] * posMax[0]`

**Complexity**

**Time Complexity: $O(n)$**

**Class X**

- `constructor(s)`: $O(1)$
- `update()`: `posMax` has atmost 3 values and `negMin` has atmost 2 values. Adding two of them will make atmost 6 and 4 values respectively. Sorting them will be $O(6 \\log 6)$ and $O(4 \\log 4)$ respectively. Hence, the function is $O(1)$.
- `product()`: $O(1)$

**Class Solution**

- `fillCoins(root)` visits all $n$ nodes once. In one call, it recursively calls on all child nodes and update information of current node. It has time complexity of $O(V+E)$ in graph terminology. For tree, $V=n$ and $E=n-1$.
- `placedCoins()` makes tree in $O(E)$ time.

**Space Complexity: $O(n)$**

- Tree in adjacency list form takes $O(V+E)$ space.
- DFS recursion stack space is $O(V)$ (for skewed tree).

_Explanation source: [original post](https://leetcode.com/problems/find-number-of-coins-to-place-in-tree-nodes/solutions/4447340/)_

```java
import java.util.*;

public class Solution2973_FindNumberOfCoinsToPlaceInTreeNodes {
    Map<Integer, List<Integer>> adj;
    List<List<Long>[]> dp;

    List<Long> findList(PriorityQueue<Long> pq, List<Long> a, List<Long> b){
        List<Long> ans = new ArrayList<>();

        for(long it : a){
            pq.offer(it);
        }
        for(long it : b){
            pq.offer(it);
        }
        int k = 0;

        while(!pq.isEmpty() && k < 3){
            k++;

            ans.add(pq.poll());
        }

        return ans;
    }

    List<Long>[] merge(List<Long>[] a, List<Long>[] b){
        List<Long>[] res = new List[2];

        res[0] = findList(new PriorityQueue<>(Collections.reverseOrder()), a[0], b[0]);
        res[1] = findList(new PriorityQueue<>(), a[1], b[1]);

        return res;
    }

    private List<Long>[] dfs(int node, int parent, int[] cost){
        List<Long>[] ans = new ArrayList[2];
        ans[0] = new ArrayList<>();
        ans[1] = new ArrayList<>();

        if(cost[node] > 0){
            ans[0].add((long) cost[node]);
        }else{
            ans[1].add((long) cost[node]);
        }

        for(int it : adj.get(node)){
            if(it == parent){
                continue;
            }

            ans = merge(ans, dfs(it, node, cost));
        }

        dp.set(node, ans);

        return ans;
    }

    private long getMaxProd(List<Long> res){
        Collections.sort(res);
        int n = res.size();
        long prod1 = res.get(n - 1) * res.get(n - 2) * res.get(n - 3);
        long prod2 = res.get(0) * res.get(1) * res.get(n - 1);
        return Math.max(prod1, prod2);
    }

    public long[] placedCoins(int[][] edges, int[] cost) {
        int n = cost.length;
        adj = new HashMap<>();
        dp = new ArrayList<>();

        for(int i = 0;i < n;i++){
            dp.add(new ArrayList[2]);
        }

        for(int[] it : edges){
            adj.computeIfAbsent(it[0], k -> new ArrayList<>()).add(it[1]);
            adj.computeIfAbsent(it[1], k -> new ArrayList<>()).add(it[0]);
        }

        dfs(0, -1, cost);

        long[] ans = new long[n];

        for(int i = 0;i < n;i++){
            List<Long> res = new ArrayList<>();

            for(Long it : dp.get(i)[0]){
                res.add(it);
            }
            for(Long it : dp.get(i)[1]){
                res.add(it);
            }

            if(res.size() < 3){
                ans[i] = 1;
            }
            else{
                long prod = getMaxProd(res);
                ans[i] = (prod < 0) ? 0 : prod;
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2973_FindNumberOfCoinsToPlaceInTreeNodesTest.java`](../../../../../../test/java/leetcode/trees/lc_2973_find_number_of_coins_to_place_in_tree_nodes/java/Solution2973_FindNumberOfCoinsToPlaceInTreeNodesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

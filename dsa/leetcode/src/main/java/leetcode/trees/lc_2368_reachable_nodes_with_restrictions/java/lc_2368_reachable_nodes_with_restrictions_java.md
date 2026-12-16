<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2368 — Reachable Nodes With Restrictions

### *Trees & Tries · Array, Hash Table, Tree, Depth-First Search, Breadth-First Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2368** | 🟡 Medium | Array, Hash Table, Tree, Depth-First Search, Breadth-First Search, Union-Find, Graph Theory | [`Solution2368_ReachableNodesWithRestrictions_Approach1.java`](./Solution2368_ReachableNodesWithRestrictions_Approach1.java) · [`Solution2368_ReachableNodesWithRestrictions_Approach2.java`](./Solution2368_ReachableNodesWithRestrictions_Approach2.java) | [Open Problem](https://leetcode.com/problems/reachable-nodes-with-restrictions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from `0` to `n - 1` and `n - 1` edges.

You are given a 2D integer array `edges` of length `n - 1` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree. You are also given an integer array `restricted` which represents **restricted** nodes.

Return _the**maximum** number of nodes you can reach from node _`0` _without visiting a restricted node._

Note that node `0` will **not** be a restricted node.

**Example 1:**

![](./images/lc_2368_reachable_nodes_with_restrictions_img1.png)
    
    
    **Input:** n = 7, edges = [[0,1],[1,2],[3,1],[4,0],[0,5],[5,6]], restricted = [4,5]
    **Output:** 4
    **Explanation:** The diagram above shows the tree.
    We have that [0,1,2,3] are the only nodes that can be reached from node 0 without visiting a restricted node.
    

**Example 2:**

![](./images/lc_2368_reachable_nodes_with_restrictions_img2.png)
    
    
    **Input:** n = 7, edges = [[0,1],[0,2],[0,5],[0,4],[3,2],[6,5]], restricted = [4,2,1]
    **Output:** 3
    **Explanation:** The diagram above shows the tree.
    We have that [0,5,6] are the only nodes that can be reached from node 0 without visiting a restricted node.
    

**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * `edges` represents a valid tree.
  * `1 <= restricted.length < n`
  * `1 <= restricted[i] < n`
  * All the values of `restricted` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy DFS Solution Using HashSet to Handle Restricted Nodes — [`Solution2368_ReachableNodesWithRestrictions_Approach1.java`](./Solution2368_ReachableNodesWithRestrictions_Approach1.java)

#### 📝 Explanation

**Intuition**

The graph is undirected and we start from node 0. Some nodes are restricted, meaning we are not allowed to visit them.
So the idea is to traverse the graph from node 0 and count how many nodes can be reached without entering restricted nodes.

To efficiently check whether a node is restricted, we store all restricted nodes in a HashSet. This allows constant time lookup.

We then perform a Depth First Search (DFS) starting from node 0, visiting neighbors that are:

not visited

not restricted

Each visited node contributes to the final count of reachable nodes.
**Approach**

Build an adjacency list of the graph using a HashMap<Integer, ArrayList<Integer>>.

Store all restricted nodes in a HashSet for fast lookup.

Maintain a visited array to avoid revisiting nodes.

Start DFS from node 0.

For each neighbor:

Skip if already visited.

Skip if it exists in the restricted set.

Mark nodes as visited during DFS.

After DFS completes, count all visited nodes.
**Complexity**

Time complexity

Building adjacency list → O(E)

DFS traversal → O(V + E)

HashSet lookup → O(1)

Overall:O(V+E)

Space complexity

Adjacency list → O(V + E)

Visited array → O(V)

Restricted set → O(R)

Overall:O(V+E)

_Explanation source: [original post](https://leetcode.com/problems/reachable-nodes-with-restrictions/solutions/7645228/)_

```java
import java.util.*;

public class Solution2368_ReachableNodesWithRestrictions_Approach1 {
    public int reachableNodes(int n, int[][] edges, int[] r) {
        HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(i,new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            map.get(edges[i][0]).add(edges[i][1]);
            map.get(edges[i][1]).add(edges[i][0]);
        }
        System.out.println(map);
        boolean vis[]=new boolean[n];
        HashSet<Integer>res=new HashSet<>();
        for(int i=0;i<r.length;i++){
            res.add(r[i]);
        }   
        dfs(0,map,vis,res);
        int cnt=0;
        for(int i=0;i<n;i++){
            if(vis[i]){
                cnt++;
                System.out.println(i);
            }
        }
        return cnt;
    }
    public static void dfs(int src,HashMap<Integer,ArrayList<Integer>> map,boolean vis[],HashSet<Integer>res){
        vis[src]=true;
        for(int nbrs:map.get(src)){
            if(!vis[nbrs]){
                if(!res.contains(nbrs)){
                    dfs(nbrs,map,vis,res);
                }
            }
        }
    }
}
```

### 💡 Approach 2: 🚫🌳 Reachable Nodes in a Tree Using BFS (Avoiding Restricted Nodes) — [`Solution2368_ReachableNodesWithRestrictions_Approach2.java`](./Solution2368_ReachableNodesWithRestrictions_Approach2.java)

#### 📝 Explanation

**Intuition**

Build Graph

Convert edges into an adjacency list so we can easily find neighbors of every node.

Mark Restricted Nodes

Restricted nodes cannot be visited or passed through.

BFS Traversal

Start from node 0.

Use a queue to explore nodes level by level.

Maintain a visited set so we don't revisit nodes.

Traversal Rule

For every neighbor:

Skip if it is restricted

Skip if it is already visited

Otherwise push into queue.

Answer

The number of visited nodes = reachable nodes.

Because the graph is a tree, there are no multiple paths causing complexity issues.

**Approach**

Create adjacency list using HashMap<Integer, ArrayList<Integer>>.

Store restricted nodes in a HashSet for fast lookup.

Use BFS from node 0.

Maintain visited set.

Traverse neighbors and skip restricted nodes.

Count visited nodes.

**Complexity**

- Space complexity:
O(n)

Used for:

adjacency list

visited set

queue

restricted set

- Time complexity:
O(n + edges)

Reason:

Graph building → O(edges)

BFS traversal → O(n)

Since it is a tree:

edges = n - 1

So overall:

O(n)

_Explanation source: [original post](https://leetcode.com/problems/reachable-nodes-with-restrictions/solutions/7645223/)_

```java
import java.util.*;

public class Solution2368_ReachableNodesWithRestrictions_Approach2 {
    public int reachableNodes(int n, int[][] edges, int[] restricted) {
        HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(i,new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int v1=edges[i][0];
            int v2=edges[i][1];
            map.get(v1).add(v2);
            map.get(v2).add(v1);
        }
        
        Queue<Integer> q=new LinkedList<>();
        HashSet<Integer> set=new HashSet<>();
        q.add(0);
        HashSet<Integer> restrictedSet = new HashSet<>();
        for(int x : restricted){
            restrictedSet.add(x);
        }
        
        while(!q.isEmpty()){
            int curr=q.poll();
            if(set.contains(curr) || restrictedSet.contains(curr)){
                continue;
            }
            set.add(curr);
            for(int nbrs:map.get(curr)){
                if(!set.contains(nbrs) ){
                   
                    q.add(nbrs);
                    
                }
            }
            

        }
        return set.size();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2368_ReachableNodesWithRestrictions_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2368_reachable_nodes_with_restrictions/java/Solution2368_ReachableNodesWithRestrictions_Approach1Test.java)
- [`Solution2368_ReachableNodesWithRestrictions_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2368_reachable_nodes_with_restrictions/java/Solution2368_ReachableNodesWithRestrictions_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

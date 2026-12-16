<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2581 — Count Number of Possible Root Nodes

### *Trees & Tries · Array, Hash Table, Dynamic Programming, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2581** | 🔴 Hard | Array, Hash Table, Dynamic Programming, Tree, Depth-First Search | [`Solution2581_CountNumberOfPossibleRootNodes_Approach1.java`](./Solution2581_CountNumberOfPossibleRootNodes_Approach1.java) · [`Solution2581_CountNumberOfPossibleRootNodes_Approach2.java`](./Solution2581_CountNumberOfPossibleRootNodes_Approach2.java) · [`Solution2581_CountNumberOfPossibleRootNodes_Approach3.java`](./Solution2581_CountNumberOfPossibleRootNodes_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-number-of-possible-root-nodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice has an undirected tree with `n` nodes labeled from `0` to `n - 1`. The tree is represented as a 2D integer array `edges` of length `n - 1` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

Alice wants Bob to find the root of the tree. She allows Bob to make several **guesses** about her tree. In one guess, he does the following:

  * Chooses two **distinct** integers `u` and `v` such that there exists an edge `[u, v]` in the tree.
  * He tells Alice that `u` is the **parent** of `v` in the tree.



Bob's guesses are represented by a 2D integer array `guesses` where `guesses[j] = [u_j, v_j]` indicates Bob guessed `u_j` to be the parent of `v_j`.

Alice being lazy, does not reply to each of Bob's guesses, but just says that **at least** `k` of his guesses are `true`.

Given the 2D integer arrays `edges`, `guesses` and the integer `k`, return _the**number of possible nodes** that can be the root of Alice's tree_. If there is no such tree, return `0`.

**Example 1:**

![](./images/lc_2581_count_number_of_possible_root_nodes_img1.png)
    
    
    **Input:** edges = [[0,1],[1,2],[1,3],[4,2]], guesses = [[1,3],[0,1],[1,0],[2,4]], k = 3
    **Output:** 3
    **Explanation:** 
    Root = 0, correct guesses = [1,3], [0,1], [2,4]
    Root = 1, correct guesses = [1,3], [1,0], [2,4]
    Root = 2, correct guesses = [1,3], [1,0], [2,4]
    Root = 3, correct guesses = [1,0], [2,4]
    Root = 4, correct guesses = [1,3], [1,0]
    Considering 0, 1, or 2 as root node leads to 3 correct guesses.
    
    

**Example 2:**

![](./images/lc_2581_count_number_of_possible_root_nodes_img2.png)
    
    
    **Input:** edges = [[0,1],[1,2],[2,3],[3,4]], guesses = [[1,0],[3,4],[2,1],[3,2]], k = 1
    **Output:** 5
    **Explanation:** 
    Root = 0, correct guesses = [3,4]
    Root = 1, correct guesses = [1,0], [3,4]
    Root = 2, correct guesses = [1,0], [2,1], [3,4]
    Root = 3, correct guesses = [1,0], [2,1], [3,2], [3,4]
    Root = 4, correct guesses = [1,0], [2,1], [3,2]
    Considering any node as root will give at least 1 correct guess. 
    
    

**Constraints:**

  * `edges.length == n - 1`
  * `2 <= n <= 10^5`
  * `1 <= guesses.length <= 10^5`
  * `0 <= a_i, b_i, u_j, v_j <= n - 1`
  * `a_i != b_i`
  * `u_j != v_j`
  * `edges` represents a valid tree.
  * `guesses[j]` is an edge of the tree.
  * `guesses` is unique.
  * `0 <= k <= guesses.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Rerooting with DP: bottomUpDFS + topDownDFS — [`Solution2581_CountNumberOfPossibleRootNodes_Approach1.java`](./Solution2581_CountNumberOfPossibleRootNodes_Approach1.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-possible-root-nodes/solutions/8220317/)_

```java
import java.util.*;

public class Solution2581_CountNumberOfPossibleRootNodes_Approach1 {
    public int rootCount(int[][] edges, int[][] guesses, int k) {
        Set<Long> guessSet = encode(guesses);
        List<List<Integer>> graph = buildGraph(edges); // adj list

        int[] result = new int[]{0};
        int rootCount = bottomUpDFS(0, -1, graph, guessSet); // count[root]
        topDownDFS(0, -1, graph, guessSet, rootCount, k, result);
        return result[0];
    }

    private void topDownDFS(
        int curr, int prev,
        List<List<Integer>> graph, Set<Long> guessSet,
        int currCount, int k, int[] result
    ) {
        // update result
        if (currCount >= k) result[0]++;

        for (int nei: graph.get(curr)) {
            if (nei == prev) continue;
            
            long oldEdge = (long)curr * 100001 + nei; // [curr -> child]
            long newEdge = (long)nei * 100001 + curr; // [curr <- child]
            
            int childCount = (
                currCount 
                - (guessSet.contains(oldEdge) ? 1 : 0)
                + (guessSet.contains(newEdge) ? 1 : 0)
            );

            topDownDFS(nei, curr, graph, guessSet, childCount, k, result);
        }
    }

    private int bottomUpDFS(
        int curr, int prev, 
        List<List<Integer>> graph, Set<Long> guessSet
    ) {
        int currCount = 0;

        for (int nei: graph.get(curr)) {
            if (nei == prev) continue;
            int childCount = bottomUpDFS(nei, curr, graph, guessSet);
            long edge = (long)curr * 100001 + nei; // [curr -> child]
            currCount += guessSet.contains(edge) ? 1 : 0;
            currCount += childCount;
        }

        return currCount; // if node is leave, return 0
    }

    private List<List<Integer>> buildGraph(int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < edges.length + 1; i++)
            graph.add(new ArrayList<>());

        for (int[] edge: edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        return graph;
    }

    private Set<Long> encode(int[][] edges) {
        Set<Long> set = new HashSet<>();
        for (int[] edge: edges) {
            set.add((long)edge[0] * 100001 + edge[1]);
        }
        return set;
    }
}
```

### 💡 Approach 2: 2581. Count Number of Possible Root Nodes solution, beats 93% — [`Solution2581_CountNumberOfPossibleRootNodes_Approach2.java`](./Solution2581_CountNumberOfPossibleRootNodes_Approach2.java)

```java
import java.util.*;

public class Solution2581_CountNumberOfPossibleRootNodes_Approach2 {
    public int rootCount(int[][] eg, int[][] gu, int k) {
        int n = eg.length+1;
        List<Integer>[] g = new List[n];
        for(int i = 0; i<n; i++) g[i] = new LinkedList<>();
        for(int[] a: eg){
            g[a[0]].add(a[1]);
            g[a[1]].add(a[0]);
        }
        int all = 0;
        int[] add = new int[n], parent = new int[n];
        dfs1(g, 0, -1, parent);
        for(int[] a: gu) if(parent[a[1]] == a[0]){
            all++;
            add[a[1]]--;
        }else 
        add[a[0]]++;
        dfs2(g, 0, -1, add);
        int ans = 0;
        for(int i: add) if(i + all >= k) ans++;
        return ans;
    }
    private void dfs1(List<Integer>[] g, int s, int p, int[] parent){
        parent[s] = p;
        for(int i: g[s]) if(i != p) dfs1(g, i, s, parent);
    }
    private void dfs2(List<Integer>[] g, int s, int p, int[] add){
        for(int i: g[s]) if(i != p){
            add[i]+=add[s];
            dfs2(g, i, s, add);
        }
    }
}
```

### 💡 Approach 3: Easy Java solution in O(N) using regular DFS — [`Solution2581_CountNumberOfPossibleRootNodes_Approach3.java`](./Solution2581_CountNumberOfPossibleRootNodes_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Observe that it is a graph-based tree question.
The first thought that comes up that this question is a **Reroot tree pattern**.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Use a HashSet for faster lookup of the guesses in the form of encoding(totalNode*parent+child).
- Use a global count[] for storing the total possible outcomes.
- We make 2 DFS calls for solving the question, one for gathering the count of total correct guesses and another for rerooting the roots.

**DFS1**

Make a DFS call to count the total possible guesses with the root as 0, this count helps in making the rerooting easier for computations.

**DFS2**

- If totalCount for the current root is satisfied, then increments count[0]++.
- Make the current count for each node individually.

**Now comes the Rerooting process :**
When we move to the next node and keep the next node as the root, the parent will become child for all the previously traversed nodes but it remains same for the upcoming nodes that are not traversed yet.
- if guesses.contains(node->child) curCount--;
->as we move to next root and the current root becomes child which is against the constraints.
- if guesses.contains(child->node) curCount++;
->now the child becomes root so the child is parent and it satisfies the constraints.
**Complexity**

- Time complexity:
    O(N) for DFS1
    O(N) for DFS2
    -> O(N) + O(N)
    Tc = **O(N)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
    O(n*m) for constructing tree(ignorable)
    O(N) for HashSet
    Sc = **O(N)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-possible-root-nodes/solutions/7626493/)_

```java
import java.util.*;

public class Solution2581_CountNumberOfPossibleRootNodes_Approach3 {
    public int rootCount(int[][] edges, int[][] guesses, int k) {
        int n = 0;
        Map<Integer,List<Integer>> graph = new HashMap<>();
        for(int[] edge : edges){
            int u = edge[0], v = edge[1];
            n = Math.max(n,Math.max(u,v)+1);
            graph.computeIfAbsent(u,key->new ArrayList<>()).add(v);
            graph.computeIfAbsent(v,key->new ArrayList<>()).add(u);
        }
        Set<Integer> guessMap = new HashSet<>();
        for(int[] guess : guesses){
            guessMap.add(n*guess[0]+guess[1]);
        }
        int totalCount = dfs1(graph,guessMap,0,-1,n);
        int[] count = {0};
        dfs2(graph,guessMap,count,k,0,-1,totalCount,n);
        return count[0];
    }
    static int dfs1(Map<Integer,List<Integer>> graph, Set<Integer> guessMap, int node, int par, int n){
        int count = 0;
        for(int child : graph.get(node)){
            if(child==par) continue;
            if(guessMap.contains(node*n+child)){
                count++;
            }
            count += dfs1(graph,guessMap,child,node,n);
        }
        return count;
    }
    static void dfs2(Map<Integer,List<Integer>> graph, Set<Integer> guessMap, int[] count, int k, int node, int par, int totalCount, int n){
        if(totalCount>=k) count[0]++;
        for(int child : graph.get(node)){
            if(child==par) continue;
            int curCount = totalCount;
            if(guessMap.contains(node*n+child)) curCount--;
            if(guessMap.contains(child*n+node)) curCount++;
            dfs2(graph,guessMap,count,k,child,node,curCount,n);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2581_CountNumberOfPossibleRootNodes_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2581_count_number_of_possible_root_nodes/java/Solution2581_CountNumberOfPossibleRootNodes_Approach1Test.java)
- [`Solution2581_CountNumberOfPossibleRootNodes_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2581_count_number_of_possible_root_nodes/java/Solution2581_CountNumberOfPossibleRootNodes_Approach2Test.java)
- [`Solution2581_CountNumberOfPossibleRootNodes_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2581_count_number_of_possible_root_nodes/java/Solution2581_CountNumberOfPossibleRootNodes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

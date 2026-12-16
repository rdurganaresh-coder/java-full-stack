<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1743 — Restore the Array From Adjacent Pairs

### *Arrays, Hashing & Greedy · Array, Hash Table, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1743** | 🟡 Medium | Array, Hash Table, Depth-First Search | [`Solution1743_RestoreTheArrayFromAdjacentPairs_Approach1.java`](./Solution1743_RestoreTheArrayFromAdjacentPairs_Approach1.java) · [`Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2.java`](./Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2.java) · [`Solution1743_RestoreTheArrayFromAdjacentPairs_Approach3.java`](./Solution1743_RestoreTheArrayFromAdjacentPairs_Approach3.java) | [Open Problem](https://leetcode.com/problems/restore-the-array-from-adjacent-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an integer array `nums` that consists of `n` **unique** elements, but you have forgotten it. However, you do remember every pair of adjacent elements in `nums`.

You are given a 2D integer array `adjacentPairs` of size `n - 1` where each `adjacentPairs[i] = [u_i, v_i]` indicates that the elements `u_i` and `v_i` are adjacent in `nums`.

It is guaranteed that every adjacent pair of elements `nums[i]` and `nums[i+1]` will exist in `adjacentPairs`, either as `[nums[i], nums[i+1]]` or `[nums[i+1], nums[i]]`. The pairs can appear **in any order**.

Return _the original array_`nums` _. If there are multiple solutions, return**any of them**_.

**Example 1:**
    
    
    **Input:** adjacentPairs = [[2,1],[3,4],[3,2]]
    **Output:** [1,2,3,4]
    **Explanation:** This array has all its adjacent pairs in adjacentPairs.
    Notice that adjacentPairs[i] may not be in left-to-right order.
    

**Example 2:**
    
    
    **Input:** adjacentPairs = [[4,-2],[1,4],[-3,1]]
    **Output:** [-2,4,1,-3]
    **Explanation:** There can be negative numbers.
    Another solution is [-3,1,4,-2], which would also be accepted.
    

**Example 3:**
    
    
    **Input:** adjacentPairs = [[100000,-100000]]
    **Output:** [100000,-100000]
    

**Constraints:**

  * `nums.length == n`
  * `adjacentPairs.length == n - 1`
  * `adjacentPairs[i].length == 2`
  * `2 <= n <= 10^5`
  * `-10^5 <= nums[i], u_i, v_i <= 10^5`
  * There exists some `nums` that has `adjacentPairs` as its pairs.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1743_RestoreTheArrayFromAdjacentPairs_Approach1.java`](./Solution1743_RestoreTheArrayFromAdjacentPairs_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Intuition :
1. The problem can be modelled as a graph because if one dives deep, it is clear that adjacent pairs can be modelled as edges & the elements of the array can be modelled as nodes of graph. One can even plot the pairs given in input & observe that simple traversal would give the resultant original array. Please see the attached image for more clarity on modelling as graph.

2. Once it is modelled as graph, we simply need to traverse it to get the nodes in order (since nodes are nothing but elements of array.) Here, one can do BFS or DFS traversal and both would give the result since all we need is a mere traversal.
3. One caution is that one has to start traversal from a vertex whose in-degree(number of incoming edges) is 1.This is because though starting from any vertex would traverse the entire graph but the vertices/elements of the array wouldn\'t be in order.

I have provided both BFS & DFS functions & either would work fine.

Modularised the code with help from @BrownPanther007 .

_Explanation source: [original post](https://leetcode.com/problems/restore-the-array-from-adjacent-pairs/solutions/1043371/)_

```java
import java.util.*;

public class Solution1743_RestoreTheArrayFromAdjacentPairs_Approach1 {
    Map<Integer, List<Integer>> graph = new HashMap();
    
    public int[] restoreArray(int[][] adjacentPairs) {
        for (int[] edge : adjacentPairs) {
            int x = edge[0];
            int y = edge[1];
            
            if (!graph.containsKey(x)) {
                graph.put(x, new ArrayList());
            }
            
            if (!graph.containsKey(y)) {
                graph.put(y, new ArrayList());
            }
            
            graph.get(x).add(y);
            graph.get(y).add(x);
        }
        
        int root = 0;
        for (int num : graph.keySet()) {
            if (graph.get(num).size() == 1) {
                root = num;
                break;
            }
        }
        
        int[] ans = new int[graph.size()];
        dfs(root, Integer.MAX_VALUE, ans, 0);
        return ans;
    }
    
    private void dfs(int node, int prev, int[] ans, int i) {
        ans[i] = node;
        for (int neighbor : graph.get(node)) {
            if (neighbor != prev) {
                dfs(neighbor, node, ans, i + 1);
            }
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2.java`](./Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2.java)

```java
import java.util.*;

public class Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2 {
    public int[] restoreArray(int[][] adjacentPairs) {
        Map<Integer, List<Integer>> graph = new HashMap();
        
        for (int[] edge : adjacentPairs) {
            int x = edge[0];
            int y = edge[1];
            
            if (!graph.containsKey(x)) {
                graph.put(x, new ArrayList());
            }
            
            if (!graph.containsKey(y)) {
                graph.put(y, new ArrayList());
            }
            
            graph.get(x).add(y);
            graph.get(y).add(x);
        }
        
        int root = 0;
        for (int num : graph.keySet()) {
            if (graph.get(num).size() == 1) {
                root = num;
                break;
            }
        }
        
        int curr = root;
        int[] ans = new int[graph.size()];
        ans[0] = root;
        int i = 1;
        int prev = Integer.MAX_VALUE;
        
        while (i < graph.size()) {
            for (int neighbor : graph.get(curr)) {
                if (neighbor != prev) {
                    ans[i] = neighbor;
                    i++;
                    prev = curr;
                    curr = neighbor;
                    break;
                }
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1743_RestoreTheArrayFromAdjacentPairs_Approach3.java`](./Solution1743_RestoreTheArrayFromAdjacentPairs_Approach3.java)

```java
import java.util.*;

public class Solution1743_RestoreTheArrayFromAdjacentPairs_Approach3 {
    public static int[] restoreArray(int[][] adjacentPairs) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for(int[] p: adjacentPairs){
            int a = p[0], b = p[1];
            g.computeIfAbsent(a,val -> new ArrayList<>()).add(b);
            g.computeIfAbsent(b,val -> new ArrayList<>()).add(a);
        }
        int source = 0;
        for(int node: g.keySet()){
            if(g.get(node).size() == 1){
                source = node;
                break;
            }
        }
        int[] res = new int[adjacentPairs.length+1];
        Set<Integer> visited = new HashSet<>();
        dfs(g, source, res, visited, 0);
        return res;
    }
    private static void dfs(Map<Integer, List<Integer>> g, int node, int[] res, Set<Integer> visited, int i){
        res[i++] = node;
        visited.add(node);
        
        for(int ne: g.get(node)){
            if(!visited.contains(ne))
                dfs(g, ne, res, visited, i);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1743_RestoreTheArrayFromAdjacentPairs_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1743_restore_the_array_from_adjacent_pairs/java/Solution1743_RestoreTheArrayFromAdjacentPairs_Approach1Test.java)
- [`Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1743_restore_the_array_from_adjacent_pairs/java/Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2Test.java)
- [`Solution1743_RestoreTheArrayFromAdjacentPairs_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1743_restore_the_array_from_adjacent_pairs/java/Solution1743_RestoreTheArrayFromAdjacentPairs_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

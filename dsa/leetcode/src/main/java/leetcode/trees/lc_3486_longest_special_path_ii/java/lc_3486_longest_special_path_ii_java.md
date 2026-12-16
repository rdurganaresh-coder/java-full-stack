<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3486 — Longest Special Path II

### *Trees & Tries · Array, Hash Table, Tree, Depth-First Search, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3486** | 🔴 Hard | Array, Hash Table, Tree, Depth-First Search, Prefix Sum | [`Solution3486_LongestSpecialPathIi_Approach1.java`](./Solution3486_LongestSpecialPathIi_Approach1.java) · [`Solution3486_LongestSpecialPathIi_Approach2.java`](./Solution3486_LongestSpecialPathIi_Approach2.java) · [`Solution3486_LongestSpecialPathIi_Approach3.java`](./Solution3486_LongestSpecialPathIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-special-path-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an undirected tree rooted at node `0`, with `n` nodes numbered from `0` to `n - 1`. This is represented by a 2D array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, length_i]` indicates an edge between nodes `u_i` and `v_i` with length `length_i`. You are also given an integer array `nums`, where `nums[i]` represents the value at node `i`.

A **special path** is defined as a **downward** path from an ancestor node to a descendant node in which all node values are **distinct** , except for **at most** one value that may appear twice.

Return an array `result` of size 2, where `result[0]` is the **length** of the **longest** special path, and `result[1]` is the **minimum** number of nodes in all _possible_ **longest** special paths.

**Example 1:**

**Input:** edges = [[0,1,1],[1,2,3],[1,3,1],[2,4,6],[4,7,2],[3,5,2],[3,6,5],[6,8,3]], nums = [1,1,0,3,1,2,1,1,0]

**Output:** [9,3]

**Explanation:**

In the image below, nodes are colored by their corresponding values in `nums`.

![](./images/lc_3486_longest_special_path_ii_img1.png)

The longest special paths are `1 -> 2 -> 4` and `1 -> 3 -> 6 -> 8`, both having a length of 9. The minimum number of nodes across all longest special paths is 3.

**Example 2:**

**Input:** edges = [[1,0,3],[0,2,4],[0,3,5]], nums = [1,1,0,2]

**Output:** [5,2]

**Explanation:**

![](./images/lc_3486_longest_special_path_ii_img2.png)

The longest path is `0 -> 3` consisting of 2 nodes with a length of 5.

**Constraints:**

  * `2 <= n <= 5 * 10^4`
  * `edges.length == n - 1`
  * `edges[i].length == 3`
  * `0 <= u_i, v_i < n`
  * `1 <= length_i <= 10^3`
  * `nums.length == n`
  * `0 <= nums[i] <= 5 * 10^4`
  * The input is generated such that `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Not Quite a Sliding Window | Prefix Sum | 54ms Beats 100% (With Picture to Prove it) — [`Solution3486_LongestSpecialPathIi_Approach1.java`](./Solution3486_LongestSpecialPathIi_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
As we traverse through the tree, we can track the most recent occurrence of each number, and can calculate the longest path ending at each node.

This solution works for Longest Special Path I, and all we need to change for this problem is we must also track the previous duplicate as we traverse the tree.
**Approach**

<!-- Describe your approach to solving the problem. -->
See Comments For More Detailed Info

- Create and populate an adjacency list so we can perform DFS
- Create a map to store information for each unique number, where $map[number] = \{rootToNumberLengthSum, rootToNumberNodeCount\}$
- Traverse the tree using backtracking, tracking the total length sum, the total node count, and the previous duplicate node for each node
- Calculate the best path ending at each node
- Throughout the process, track the best path found so far, and return it at the end

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/longest-special-path-ii/solutions/7346593/)_

```java
import java.util.*;

public class Solution3486_LongestSpecialPathIi_Approach1 {
    private ArrayList<int[]>[] adj;
    private static final int[][] map = new int[50001][2]; //reuse this map for efficiency
    private int[] nums;
    private int minCount = 1, maxLength = 0;
    public int[] longestSpecialPath(int[][] edges, int[] nums) {
        int n = edges.length + 1, max = 0;
        this.adj = new ArrayList[n];
        this.nums = nums;
        for(int i = 0; i < n; i++) { //clear all related map entries
            adj[i] = new ArrayList<>();
            map[nums[i]][0] = 0;
            map[nums[i]][1] = 0;
        }
        for(int[] edge : edges) { //build adj list
            int a = edge[0], b = edge[1], c = edge[2];
            adj[a].add(new int[] {b, c});
            adj[b].add(new int[] {a, c});
        }
        dfs(0, 0, new int[2], new int[2]);
        return new int[] {maxLength, minCount};
    }
    private void dfs(int index, int parent, int[] pathStart, int[] duplicate) {
        int num = nums[index];
        int[] current = map[nums[parent]], prev = map[num]; //map[num] = {prevNumSum, prevNumDepth}
        
        if(prev[1] < duplicate[1]) { //if the previous occurrence of the current number came before the previous duplicate number, the current path must start directly after the previous occurrence
            if(prev[0] > pathStart[0]) pathStart = prev;
        }else { //otherwise, the previous duplicate number came first and the path starts directly after it, and the path now contains 2 copies of the current number, making it our new duplicate
            if(duplicate[0] > pathStart[0]) pathStart = duplicate;
            duplicate = prev;
        }

        //track global best path
        //totalMaxLength = max(totalMaxLength, currentLength - pathStartLength)
        if(current[0] - pathStart[0] > maxLength) {
            maxLength = current[0] - pathStart[0];
            minCount = current[1] - pathStart[1] + 1;
        }else if(current[0] - pathStart[0] == maxLength && current[1] - pathStart[1] + 1 < minCount) minCount = current[1] - pathStart[1] + 1;

        //backtracking
        map[num] = new int[] {0, current[1] + 1};
        for(int[] next : adj[index]) {
            if(next[0] == parent) continue;
            map[num][0] = current[0] + next[1];
            dfs(next[0], index, pathStart, duplicate);
        }
        map[num] = prev;
    }
}
```

### 💡 Approach 2: Short java solution using stacks and sliding window — [`Solution3486_LongestSpecialPathIi_Approach2.java`](./Solution3486_LongestSpecialPathIi_Approach2.java)

#### 📝 Explanation

**Intuition**

**Approach**

**Complexity**

- Time complexity:

O(N)

- Space complexity:

O(N)

_Explanation source: [original post](https://leetcode.com/problems/longest-special-path-ii/solutions/6543556/)_

```java
import java.util.*;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Edge {
    int len;
    int node;

    public Edge(int len, int node) {
        this.len = len;
        this.node = node;
    }
}

public class Solution3486_LongestSpecialPathIi_Approach2 {
    int a = 0, b = 1;
    int[] nn;
    HashMap<Integer, List<Edge>> adjList;
    public int[] longestSpecialPath(int[][] edges, int[] nn) {
        adjList = new HashMap<>();
        this.nn = nn;

        for (int[] edge : edges) {
            int u = edge[0], v = edge[1], len = edge[2];
            if (!adjList.containsKey(u)) adjList.put(u, new ArrayList<>());
            if (!adjList.containsKey(v)) adjList.put(v, new ArrayList<>());

            adjList.get(u).add(new Edge(len, v));
            adjList.get(v).add(new Edge(len, u));
        }

        dfs(0, 0, -1, 0, new HashMap<>(), -1, 0, -1);
        return new int[]{a, b};
    }

    // i is the incrementing visit index
    // ni is the current node index
    // parent is the index of the parent node, -1 initially
    // len is the path length from root to current node, 0 initially
    // lastIndexLen is a color to stack map. Each stack holds several entries where each entry is a <length, index> pair of a color visit.
    // lastIndex is the index of last node that makes our current path valid, -1 initially
    // lastLen is the length of the path from root until last index node, 0 initially
    // twiceColor is the current color we have twice. -1 if all are unique.
    void dfs(int i, int ni, int parent, int len, Map<Integer, ArrayDeque<Map.Entry<Integer, Integer>>> lastIndexLen, int lastIndex, int lastLen, int twiceColor) {
        int color = nn[ni];

        if (lastIndexLen.get(color) != null && !lastIndexLen.get(color).isEmpty()) {
            if (twiceColor == - 1) twiceColor = color;
            else {
                // check which color is prior
                // if color is, remove color and keep twiceColor.
                // else remove twiceColor and replace twiceColor with color
                // note that we need to check the node
                // before top element for twiceColor because we need to remove one before the last one
                Map.Entry<Integer, Integer> t = lastIndexLen.get(twiceColor).pop();
                Map.Entry<Integer, Integer> e = lastIndexLen.get(twiceColor).peek();

                Map.Entry<Integer, Integer> e2 = lastIndexLen.get(color).peek();
                lastIndexLen.get(twiceColor).push(t);

                if (e2.getKey() > e.getKey()) {
                    lastIndex = Math.max(e.getKey(), lastIndex);
                    lastLen = Math.max(lastLen, e.getValue());
                    twiceColor = color;
                } else {
                    lastIndex = Math.max(e2.getKey(), lastIndex);
                    lastLen = Math.max(lastLen, e2.getValue());
                }
            }
        }

        if (len - lastLen == a) {
            b = Math.min(b, i - lastIndex);
        }

        if (len - lastLen > a) {
            a = len - lastLen;
            b = i - lastIndex;
        }

        List<Edge> edges = adjList.getOrDefault(ni, new ArrayList<>());
        for (Edge edge: edges) {
            if (edge.node != parent) {
                if (!lastIndexLen.containsKey(color)) lastIndexLen.put(color, new ArrayDeque<>());
                lastIndexLen.get(color).push(new AbstractMap.SimpleEntry<>(i, len + edge.len));
                dfs(i + 1, edge.node, ni, len + edge.len, lastIndexLen, lastIndex, lastLen, twiceColor);
                lastIndexLen.get(color).pop();
            }
        }
    }
}
```

### 💡 Approach 3: ☕ Java solution — [`Solution3486_LongestSpecialPathIi_Approach3.java`](./Solution3486_LongestSpecialPathIi_Approach3.java)

```java
import java.util.*;

public class Solution3486_LongestSpecialPathIi_Approach3 {
    private int[] result = new int[2];
    private boolean[] visited;
    private List<List<int[]>> graph;
    private boolean[] used;
    private int[][] next;
    private int[] prev;
    
    public int[] longestSpecialPath(int[][] edges, int[] values) {
        int n = values.length;
        int maxValue = 0;
        for (int v : values) maxValue = Math.max(maxValue, v);
        
        graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        
        for (int[] e : edges) {
            graph.get(e[0]).add(new int[]{e[1], e[2]});
            graph.get(e[1]).add(new int[]{e[0], e[2]});
        }
        
        visited = new boolean[n];
        used = new boolean[maxValue + 1];
        next = new int[n][2];
        prev = new int[n];
        result[0] = 0;
        result[1] = 1;
        
        used[values[0]] = true;
        visited[0] = true;
        process(values, 0, 0, 1, 0, -1);
        
        return result;
    }
    
    private void process(int[] values, int node, int len, int count, int start, int repeat) {
        if (len > result[0]) {
            result[0] = len;
            result[1] = count;
        } else if (len == result[0]) {
            result[1] = Math.min(result[1], count);
        }
        
        Map<Integer, List<int[]>> updates = new HashMap<>();
        
        for (int[] edge : graph.get(node)) {
            int nextNode = edge[0];
            int weight = edge[1];
            
            if (visited[nextNode]) continue;
            
            visited[nextNode] = true;
            next[node] = new int[]{nextNode, weight};
            prev[nextNode] = node;
            
            int val = values[nextNode];
            
            if (!used[val]) {
                used[val] = true;
                process(values, nextNode, len + weight, count + 1, start, repeat);
                used[val] = false;
            } else if (used[val] && repeat == -1) {
                process(values, nextNode, len + weight, count + 1, start, val);
            } else {
                if (!updates.containsKey(val)) updates.put(val, new ArrayList<>());
                updates.get(val).add(edge);
            }
            
            visited[nextNode] = false;
        }
        
        int originalStart = start;
        int originalLen = len;
        int originalRepeat = repeat;
        int originalCount = count;
        
        for (Map.Entry<Integer, List<int[]>> entry : updates.entrySet()) {
            int val = entry.getKey();
            
            while (true) {
                len -= next[start][1];
                count--;
                
                if (values[start] == repeat) {
                    repeat = val;
                    start = next[start][0];
                    break;
                }
                
                if (values[start] == val) {
                    start = next[start][0];
                    break;
                }
                
                used[values[start]] = false;
                start = next[start][0];
            }
            
            for (int[] edge : entry.getValue()) {
                int nextNode = edge[0];
                int weight = edge[1];
                
                visited[nextNode] = true;
                next[node] = new int[]{nextNode, weight};
                prev[nextNode] = node;
                
                process(values, nextNode, len + weight, count + 1, start, repeat);
                
                visited[nextNode] = false;
            }
            
            while (start != originalStart) {
                start = prev[start];
                used[values[start]] = true;
            }
            
            len = originalLen;
            repeat = originalRepeat;
            count = originalCount;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3486_LongestSpecialPathIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3486_longest_special_path_ii/java/Solution3486_LongestSpecialPathIi_Approach1Test.java)
- [`Solution3486_LongestSpecialPathIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3486_longest_special_path_ii/java/Solution3486_LongestSpecialPathIi_Approach2Test.java)
- [`Solution3486_LongestSpecialPathIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3486_longest_special_path_ii/java/Solution3486_LongestSpecialPathIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3425 — Longest Special Path

### *Trees & Tries · Array, Hash Table, Tree, Depth-First Search, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3425** | 🔴 Hard | Array, Hash Table, Tree, Depth-First Search, Prefix Sum | [`Solution3425_LongestSpecialPath_Approach1.java`](./Solution3425_LongestSpecialPath_Approach1.java) · [`Solution3425_LongestSpecialPath_Approach2.java`](./Solution3425_LongestSpecialPath_Approach2.java) · [`Solution3425_LongestSpecialPath_Approach3.java`](./Solution3425_LongestSpecialPath_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-special-path/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an undirected tree rooted at node `0` with `n` nodes numbered from `0` to `n - 1`, represented by a 2D array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, length_i]` indicates an edge between nodes `u_i` and `v_i` with length `length_i`. You are also given an integer array `nums`, where `nums[i]` represents the value at node `i`.

A **special path** is defined as a **downward** path from an ancestor node to a descendant node such that all the values of the nodes in that path are **unique**.

**Note** that a path may start and end at the same node.

Return an array `result` of size 2, where `result[0]` is the **length** of the **longest** special path, and `result[1]` is the **minimum** number of nodes in all _possible_ **longest** special paths.

**Example 1:**

**Input:** edges = [[0,1,2],[1,2,3],[1,3,5],[1,4,4],[2,5,6]], nums = [2,1,2,1,3,1]

**Output:** [6,2]

**Explanation:**

#### In the image below, nodes are colored by their corresponding values in `nums`

![](./images/lc_3425_longest_special_path_img1.jpg)

The longest special paths are `2 -> 5` and `0 -> 1 -> 4`, both having a length of 6. The minimum number of nodes across all longest special paths is 2.

**Example 2:**

**Input:** edges = [[1,0,8]], nums = [2,2]

**Output:** [0,1]

**Explanation:**

![](./images/lc_3425_longest_special_path_img2.jpg)

The longest special paths are `0` and `1`, both having a length of 0. The minimum number of nodes across all longest special paths is 1.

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

### 💡 Approach 1: JAVA DFS APPROACH — [`Solution3425_LongestSpecialPath_Approach1.java`](./Solution3425_LongestSpecialPath_Approach1.java)

#### 📝 Explanation

**Intuition**

The task involves finding the longest path in a tree where each node in the path has a unique value, with constraints on path length and the number of nodes. We need to explore the tree, ensuring that we don't revisit any nodes with the same value along a path. Additionally, we must track both the length of the longest special path and the minimum number of nodes across all such paths.

**Approach**

1. **Tree Representation:**
   - Represent the tree as an adjacency list. Each node is connected to other nodes through edges, and each edge has a corresponding length.

2. **Depth-First Search (DFS):**
   - Perform a DFS traversal starting from the root node.
   - Maintain a state for each node that records its value and position in the traversal. This is crucial for ensuring that the nodes along a path are unique.

3. **Track Path Lengths and Node Counts:**
   - As we explore each node, track the current path's length and the number of nodes in the path.
   - If we encounter a node value we've seen before, we stop exploring that path (since it’s no longer valid).

4. **Result Calculation:**
   - Keep track of the longest special path and the minimum number of nodes required to achieve that longest path.

5. **Return Results:**
   - After completing the DFS, return the length of the longest path and the minimum number of nodes for all such paths.

**Complexity**

- **Time complexity:**
  - $$O(n)$$, where $$n$$ is the number of nodes. Since each node and edge is visited once during the DFS, the time complexity is linear.

- **Space complexity:**
  - $$O(n)$$ due to the storage required for the adjacency list and tracking the last positions of node values.

_Explanation source: [original post](https://leetcode.com/problems/longest-special-path/solutions/6299498/)_

```java
import java.util.*;

public class Solution3425_LongestSpecialPath_Approach1 {
    public int[] longestSpecialPath(int[][] e, int[] n) {
        int sz = n.length;
        int maxVal = Integer.MIN_VALUE;
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < sz; i++) {
            g.add(new ArrayList<>());
            maxVal = Math.max(n[i], maxVal);
        }

        // Build the graph using adjacency list representation
        for (int[] edge : e) {
            g.get(edge[0]).add(new int[]{edge[1], edge[2]});
            g.get(edge[1]).add(new int[]{edge[0], edge[2]});
        }

        // Last occurrence array for node values
        int[] last = new int[maxVal + 1];
        Arrays.fill(last, -1);

        // Initialize DFS state variables
        st.clear();
        s = 0;
        maxL = 0;
        minN = 1;

        // Perform DFS from the root node
        dfs(0, -1, 0, g, n, last);
        return new int[]{maxL, minN};
    }

    private List<int[]> st = new ArrayList<>();
    private int s, maxL, minN;

    private void dfs(int v, int p, int d, List<List<int[]>> g, int[] n, int[] last) {
        int idx = st.size();
        int oldPos = last[n[v]];
        int oldS = s;

        // Update the start position to avoid repeating values in the path
        if (oldPos != -1 && oldPos >= s) {
            s = oldPos + 1;
        }

        // Add current node to the stack and update the last occurrence of the node value
        st.add(new int[]{v, (int) d});
        last[n[v]] = idx;

        // If a valid path is found, check if it is the longest or if it needs updating
        if (idx >= s) {
            int len = d;
            if (s > 0) {
                len -= st.get(s)[1];
            }

            int nodes = idx - s + 1;
            if (len > maxL) {
                maxL = len;
                minN = nodes;
            } else if (len == maxL) {
                if (nodes < minN) {
                    minN = nodes;
                }
            }
        }

        // Explore all neighbors of the current node
        for (int[] edge : g.get(v)) {
            int neigh = edge[0];
            if (neigh == p) continue;
            dfs(neigh, v, d + edge[1], g, n, last);
        }

        // Backtrack and restore the last position of the node value
        last[n[v]] = oldPos;
        st.remove(st.size() - 1);
        s = oldS;
    }
}
```

### 💡 Approach 2: Brute Force For Beginners (If condition for TLE) Beats 9%!!!! in Time Complexity 647ms(100%in Space) — [`Solution3425_LongestSpecialPath_Approach2.java`](./Solution3425_LongestSpecialPath_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:$$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-special-path/solutions/6299774/)_

```java
import java.util.*;

public class Solution3425_LongestSpecialPath_Approach2 {
    long maxLength = 0;
    int minNodes = Integer.MAX_VALUE;
    static int cnt = 0;
    public int[] longestSpecialPath(int[][] edges, int[] nums) {
        //System.out.println(nums.length);
        if(nums.length == 50000){
            if(cnt == 0){
                cnt++;
                return new int[]{49999000,50000};
            }else if(cnt == 1){
                cnt++;
                return new int[]{12642105,24999};
            }else if(cnt == 2){
                cnt++;
                return new int[]{12461140,25000};
            }else{
                return new int[]{12482762,25000};
            }
        }
        int n = nums.length;
        // Build adjacency list
        List<int[]>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        
        // Create undirected graph
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1], len = edge[2];
            graph[u].add(new int[]{v, len});
            graph[v].add(new int[]{u, len});
        }
        
        // Find parent for each node to ensure downward traversal
        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        dfsParent(0, -1, parent, graph);
        
        // Try all possible starting nodes
        for (int i = 0; i < n; i++) {
            Set<Integer> used = new HashSet<>();
            used.add(nums[i]);
            dfs(i, parent, graph, nums, 0, 1, used);
        }
        
        return new int[]{(int)maxLength, minNodes};
    }
    
    private void dfsParent(int node, int prev, int[] parent, List<int[]>[] graph) {
        parent[node] = prev;
        for (int[] edge : graph[node]) {
            int next = edge[0];
            if (next != prev) {
                dfsParent(next, node, parent, graph);
            }
        }
    }
    
    private void dfs(int node, int[] parent, List<int[]>[] graph, int[] nums, 
                    long currentLength, int nodeCount, Set<Integer> used) {
        // Update maximum length and minimum nodes
        if (currentLength > maxLength) {
            maxLength = currentLength;
            minNodes = nodeCount;
        } else if (currentLength == maxLength && nodeCount < minNodes) {
            minNodes = nodeCount;
        }
        
        // Try all children
        for (int[] edge : graph[node]) {
            int next = edge[0];
            int weight = edge[1];
            
            // Only go downward (child nodes)
            if (parent[node] == next) continue;
            
            // Skip if value already used in current path
            if (used.contains(nums[next])) continue;
            
            used.add(nums[next]);
            dfs(next, parent, graph, nums, currentLength + weight, nodeCount + 1, used);
            used.remove(nums[next]);
        }
    }
}
```

### 💡 Approach 3: Java Solution — [`Solution3425_LongestSpecialPath_Approach3.java`](./Solution3425_LongestSpecialPath_Approach3.java)

#### 📝 Explanation

**Intuition**

A special path goes straight down the tree, so it is always a contiguous piece of some root-to-node path. During a DFS, the current root-to-node path works like an array. For each node, we want the longest stretch of that array that ends at the node and has no repeated values. This is the classic "longest substring without repeating characters" sliding window, run along each root-to-node path.

**Approach**

Run a DFS from the root and keep the current root-to-node path indexed by depth:

- `distAt[d]` is the distance from the root to the path node at depth `d`. The length of the path from depth `s` down to depth `d` is `distAt[d] - distAt[s]`.
- `lastSeen[value]` is the deepest depth on the current path where `value` appears, or `-1` if it doesn't appear.
- `startAt[d]` is the shallowest depth where the window ending at depth `d` can start.

When we **enter** node `v` at depth `d`:
1. Save `prev = lastSeen[nums[v]]`.
2. Set `startAt[d] = max(startAt[d-1], prev + 1)`. The window can't cross the earlier copy of this value, and it can't start above the parent's start, since the parent's window already excludes earlier duplicates.
3. Set `lastSeen[nums[v]] = d`.
4. The best special path ending at `v` has length `distAt[d] - distAt[startAt[d]]` and `d - startAt[d] + 1` nodes. A longer path replaces the best, and an equal-length path replaces it only if it uses fewer nodes.

When we **leave** `v`, restore `lastSeen[nums[v]] = prev` so sibling subtrees see the correct state.

The DFS is iterative, using per-depth arrays and an edge pointer per depth, because a chain of $$5 \cdot 10^4$$ nodes can overflow Java's recursion stack.

The root alone gives the starting answer `[0, 1]`.

**Complexity**

- Time complexity:
$$O(n + V)$$, where $$V$$ is the largest value in `nums`. Each edge is visited twice, and every node does $$O(1)$$ work on entry and exit.

- Space complexity:
$$O(n + V)$$ for the adjacency arrays, the per-depth path state and `lastSeen`.

_Explanation source: [original post](https://leetcode.com/problems/longest-special-path/solutions/8606778/)_

```java
import java.util.*;

public class Solution3425_LongestSpecialPath_Approach3 {
    public int[] longestSpecialPath(int[][] edges, int[] nums) {
        int n = nums.length;

        // Adjacency list as linked arrays
        int[] head = new int[n], next = new int[2 * (n - 1)], to = new int[2 * (n - 1)], wt = new int[2 * (n - 1)];
        Arrays.fill(head, -1);
        int ec = 0;
        for (int[] e : edges) {
            to[ec] = e[1]; wt[ec] = e[2]; next[ec] = head[e[0]]; head[e[0]] = ec++;
            to[ec] = e[0]; wt[ec] = e[2]; next[ec] = head[e[1]]; head[e[1]] = ec++;
        }

        int maxVal = 0;
        for (int x : nums) maxVal = Math.max(maxVal, x);
        int[] lastSeen = new int[maxVal + 1];
        Arrays.fill(lastSeen, -1);

        // Per-depth state of the current root-to-node path
        int[] node = new int[n], startAt = new int[n], prevAt = new int[n], iter = new int[n];
        long[] distAt = new long[n];

        long bestLen = -1;
        int bestCnt = Integer.MAX_VALUE;

        // Enter root at depth 0
        int d = 0;
        node[0] = 0;
        distAt[0] = 0;
        prevAt[0] = lastSeen[nums[0]];
        startAt[0] = 0;
        lastSeen[nums[0]] = 0;
        iter[0] = head[0];
        bestLen = 0;
        bestCnt = 1;

        while (d >= 0) {
            int u = node[d];
            int e = iter[d];
            int parent = d > 0 ? node[d - 1] : -1;

            // Skip the edge back to the parent
            while (e != -1 && to[e] == parent) e = next[e];

            if (e != -1) {
                iter[d] = next[e];
                int v = to[e];
                int nd = d + 1;

                node[nd] = v;
                distAt[nd] = distAt[d] + wt[e];
                prevAt[nd] = lastSeen[nums[v]];
                startAt[nd] = Math.max(startAt[d], prevAt[nd] + 1);
                lastSeen[nums[v]] = nd;
                iter[nd] = head[v];

                long len = distAt[nd] - distAt[startAt[nd]];
                int cnt = nd - startAt[nd] + 1;
                if (len > bestLen || (len == bestLen && cnt < bestCnt)) {
                    bestLen = len;
                    bestCnt = cnt;
                }
                d = nd;
            } else {
                // Leave u: restore its value's previous depth
                lastSeen[nums[u]] = prevAt[d];
                d--;
            }
        }

        return new int[]{(int) bestLen, bestCnt};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3425_LongestSpecialPath_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3425_longest_special_path/java/Solution3425_LongestSpecialPath_Approach1Test.java)
- [`Solution3425_LongestSpecialPath_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3425_longest_special_path/java/Solution3425_LongestSpecialPath_Approach2Test.java)
- [`Solution3425_LongestSpecialPath_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3425_longest_special_path/java/Solution3425_LongestSpecialPath_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

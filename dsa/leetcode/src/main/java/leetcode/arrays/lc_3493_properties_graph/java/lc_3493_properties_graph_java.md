<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3493 — Properties Graph

### *Arrays, Hashing & Greedy · Array, Hash Table, Depth-First Search, Breadth-First Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3493** | 🟡 Medium | Array, Hash Table, Depth-First Search, Breadth-First Search, Union-Find, Graph Theory | [`Solution3493_PropertiesGraph_Approach1.java`](./Solution3493_PropertiesGraph_Approach1.java) · [`Solution3493_PropertiesGraph_Approach2.java`](./Solution3493_PropertiesGraph_Approach2.java) · [`Solution3493_PropertiesGraph_Approach3.java`](./Solution3493_PropertiesGraph_Approach3.java) | [Open Problem](https://leetcode.com/problems/properties-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `properties` having dimensions `n x m` and an integer `k`.

Define a function `intersect(a, b)` that returns the **number of distinct integers** common to both arrays `a` and `b`.

Construct an **undirected** graph where each index `i` corresponds to `properties[i]`. There is an edge between node `i` and node `j` if and only if `intersect(properties[i], properties[j]) >= k`, where `i` and `j` are in the range `[0, n - 1]` and `i != j`.

Return the number of **connected components** in the resulting graph.

**Example 1:**

**Input:** properties = [[1,2],[1,1],[3,4],[4,5],[5,6],[7,7]], k = 1

**Output:** 3

**Explanation:**

The graph formed has 3 connected components:

![](./images/lc_3493_properties_graph_img1.png)

**Example 2:**

**Input:** properties = [[1,2,3],[2,3,4],[4,3,5]], k = 2

**Output:** 1

**Explanation:**

The graph formed has 1 connected component:

![](./images/lc_3493_properties_graph_img2.png)

**Example 3:**

**Input:** properties = [[1,1],[1,1]], k = 2

**Output:** 2

**Explanation:**

`intersect(properties[0], properties[1]) = 1`, which is less than `k`. This means there is no edge between `properties[0]` and `properties[1]` in the graph.

**Constraints:**

  * `1 <= n == properties.length <= 100`
  * `1 <= m == properties[i].length <= 100`
  * `1 <= properties[i][j] <= 100`
  * `1 <= k <= m`

---

## ☕ Java Solutions

### 💡 Approach 1: [C++ & Java] DSU || Simple and easy to understand solution — [`Solution3493_PropertiesGraph_Approach1.java`](./Solution3493_PropertiesGraph_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- find if the nodes are connected or not. we just need to check each item of each property to be checked in the other item property, if its present or not. To do this further we can create a map of set and push each item to it. the other way around is sort each property and then iteratively match each item form both items property.
- Once we can evaluate connectedness, then simply initialise the total connected count to total items ( assuming all the items are disconnected at the begining). Then keep on reducing the count as we merge two distict group together.

**Approach**

- Insert all item's property to the map of set data structure
- Iterate over all possible combinations of nodes
- check if they are connected or not ( standard DSU - find, add code)
- if connected then, reduce the count if the two nodes are distinct groups before combining to single group.

**Complexity**

- Time complexity: O(n.n.p)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n.p)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Here n is total node count and p is the length of property

_Explanation source: [original post](https://leetcode.com/problems/properties-graph/solutions/6568575/)_

```java
import java.util.*;

public class Solution3493_PropertiesGraph_Approach1 {
    boolean isConnected(Map<Integer, Set<Integer>> map, int k, int i, int j){
        for(Integer t: map.get(i)) k -= (map.get(j).contains(t))?1:0;
        return (k <= 0);
    }
    
    int find(int node, int[] par){ System.out.println(node + " " + par[node]);
        return par[node] = ((par[node] == node)?node: find(par[node], par));
    }
    
    int add(int a, int b, int[] par){
        int pa = find(a, par), pb = find(b, par);
        par[pb] = pa;
        return (pa != pb)?1:0;    // return 1 if bothe are in different group before ese return 0
    }
    
    int numberOfComponents(int[][] p, int k) {
        int count = p.length;
        int[] par = new int[p.length];
        for(int i = 0; i < par.length; ++i) par[i] = i;
        Map<Integer, Set<Integer>> map = new HashMap<>();
        for(int i = 0; i < p.length; ++i){           // create the lookup map 
            for(int j = 0; j < p[i].length; ++j) map.computeIfAbsent(i, key -> new HashSet<>()).add(p[i][j]);
        }
        for(int i = 0; i < p.length; ++i){           
            for(int j = i+1; j < p.length; ++j){System.out.println(i + " " + j);
                if(isConnected(map, k, i, j)) count -= add(i, j, par);  // check connected or not, if connected then add them and if we are merging two disconnected group then reduce the total count by 1
            }
        }
        return count;
    }
}
```

### 💡 Approach 2: ✅ Do as they say ✅ — [`Solution3493_PropertiesGraph_Approach2.java`](./Solution3493_PropertiesGraph_Approach2.java)

#### 📝 Explanation

**Intuition**

To solve this problem, I need to build a graph where nodes are connected based on the number of common elements they share. Then I need to count the connected components in this graph.

**Approach**

1. Build an adjacency list representation of the graph:
   - For each pair of arrays, calculate the number of distinct common elements using a set intersection
   - If the intersection count is at least k, add an edge between the corresponding nodes
2. Count connected components using BFS:
   - Use a boolean array to keep track of visited nodes
   - For each unvisited node, perform BFS and mark all reachable nodes as visited
   - Increment the component count each time BFS is performed

**Complexity**

- Time complexity: O(n² × m), where n is the number of arrays and m is the maximum length of any array. We compare each pair of arrays (O(n²)) and calculating the intersection takes O(m) time.
- Space complexity: O(n² + nm) for the adjacency list (O(n²) in worst case) and set operations (O(nm)).

_Explanation source: [original post](https://leetcode.com/problems/properties-graph/solutions/6569198/)_

```java
import java.util.*;

public class Solution3493_PropertiesGraph_Approach2 {
    public int numberOfComponents(int[][] properties, int k) {
        int n = properties.length;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build the graph
        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                int intersectionCount = intersect(properties[i], properties[j]);
                if(intersectionCount >= k) {
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }

        // Count connected components
        int componentCount = 0;
        boolean[] vis = new boolean[n];
        for(int i = 0; i < n; i++) {
            if(!vis[i]) {
                bfs(i, adj, vis);
                componentCount++;
            }
        }
        return componentCount;
    }

    // BFS to traverse all nodes in a connected component
    public void bfs(int node, List<List<Integer>> adj, boolean[] vis) {
        Queue<Integer> q = new LinkedList<>();
        q.add(node);
        vis[node] = true;

        while(!q.isEmpty()) {
            int curNode = q.remove();
            for(int neighbour : adj.get(curNode)) {
                if(!vis[neighbour]) {
                    q.add(neighbour);
                    vis[neighbour] = true;
                }
            }
        }
    }

    // Count distinct common elements between two arrays
    public int intersect(int[] a, int[] b) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        for(int num : a) set1.add(num);
        for(int num : b) set2.add(num);
        set1.retainAll(set2); 
        return set1.size();
    }
}
```

### 💡 Approach 3: Easy & Detailed Explanation✅ | DSU | Union - Find | C++ | Java | Python | Js  — [`Solution3493_PropertiesGraph_Approach3.java`](./Solution3493_PropertiesGraph_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

The problem requires finding the number of connected components in a graph where each node represents a list of elements.
Two nodes are connected if they share **at least k common elements**.
A **union-find (disjoint set)** data structure is well-suited for this task as it efficiently merges components and finds their representatives.

**🚀 Approach**

1️⃣ **Initialize Union-Find:**
   - Create two arrays:
     - `v1`: Parent array (stores the representative of each node).
     - `v2`: Rank array (used for union by rank).
   - Each node is initially its own parent.

2️⃣ **Build Adjacency Map:**
   - Use a **hash map** (`unordered_map`) for each node to store its elements.
   - Helps in quickly checking common elements between nodes.

3️⃣ **Compare Node Pairs:**
   - Iterate over all node pairs `(i, j)`.
   - Count the **common elements** between them.
   - If the count is **≥ k**, merge the nodes using **union-find**.

4️⃣ **Count Unique Components:**
   - Use a **set** to store unique root representatives.
   - The size of this set is the number of connected components.

**⏳ Complexity**

- **Time Complexity:**
  - Constructing the adjacency map: $$O(n \cdot m)$$ (where `m` is the average list size).
  - Checking common elements: $$O(n^2 \cdot m)$$ in the worst case.
  - Union-Find operations (amortized): $$O(\alpha(n))$$ per operation.
  - Overall, **approximately** $$O(n^2 \cdot m)$$.

- **Space Complexity:**
  - **Adjacency map:** $$O(n \cdot m)$$.
  - **Union-Find arrays:** $$O(n)$$.
  - **Set for unique components:** $$O(n)$$.
  - **Total:** **$$O(n \cdot m)$$**.

**Step-by-Step Explanation**

**Step 1: Initialize Each Node as Its Own Parent**

Initially, each node is its own parent:

| Index (i) | Properties | Parent (v1[i]) | Rank (v2[i]) |
|-----------|------------|----------------|--------------|
| 0         | [1,2]      | 0              | 0            |
| 1         | [2,3]      | 1              | 0            |
| 2         | [4,5]      | 2              | 0            |

**Step 2: Create an Adjacency Map**

Each node stores its properties in a map:

| Index (i) | Properties | Frequency Map  |
|-----------|------------|---------------|
| 0         | [1,2]      | {1:1, 2:1}    |
| 1         | [2,3]      | {2:1, 3:1}    |
| 2         | [4,5]      | {4:1, 5:1}    |

**Step 3: Compare Nodes and Merge**

We check each pair to see if they share at least k = 1 common element.

| Pair (i, j) | Common Elements | Merge?           |
|-------------|----------------|------------------|
| (0,1)       | {2}            | ✅ Yes (Union 0,1) |
| (0,2)       | {}             | ❌ No           |
| (1,2)       | {}             | ❌ No           |

**Step 4: Find Connected Components**

After merging, we check the unique root parents:

| Index (i) | Final Parent (find(i)) |
|-----------|------------------------|
| 0         | 0                      |
| 1         | 0                      |
| 2         | 2                      |

**Unique components are `{0, 2}`, so the final answer is **2**. 🎯**

_Explanation source: [original post](https://leetcode.com/problems/properties-graph/solutions/6568638/)_

```java
import java.util.*;

public class Solution3493_PropertiesGraph_Approach3 {
    // Arrays for storing parent references and rank in union-find
    int[] parent, rank;

    // Function to find the representative (root) of a set using path compression
    private int find(int i) {
        if (parent[i] != i) {  // If i is not its own parent
            parent[i] = find(parent[i]);  // Recursively find the root and apply path compression
        }
        return parent[i];  // Return the root of i
    }

    // Function to unite (merge) two sets using union by rank
    private void unite(int i, int k) {
        int a = find(i);  // Find root of i
        int b = find(k);  // Find root of k

        if (a != b) {  // If they belong to different sets, merge them
            if (rank[a] > rank[b]) {
                parent[b] = a;  // Attach the smaller tree (b) to the larger tree (a)
            } else if (rank[a] < rank[b]) {
                parent[a] = b;  // Attach the smaller tree (a) to the larger tree (b)
            } else {
                parent[b] = a;  // Merge b into a and increase rank of a
                rank[a]++;
            }
        }
    }

    // Function to count the number of connected components
    public int numberOfComponents(List<List<Integer>> p, int k) {
        int n = p.size();  // Number of nodes

        // Initialize union-find structure
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;  // Each node is its own parent initially
        }

        // Create an adjacency map to store element frequency for each node
        List<Map<Integer, Integer>> mp = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            mp.add(new HashMap<>());
            for (int num : p.get(i)) {
                mp.get(i).put(num, mp.get(i).getOrDefault(num, 0) + 1);
            }
        }

        // Compare each pair of nodes to check common elements
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int cmn = 0;  // Count of common elements between node i and node j
                
                // Check for common elements between node i and j
                for (int num : mp.get(i).keySet()) {
                    if (mp.get(j).containsKey(num)) {
                        cmn++;
                    }
                }

                // If the count of common elements is >= k, merge the sets
                if (cmn >= k) {
                    unite(i, j);
                }
            }
        }

        // Count the number of unique connected components
        Set<Integer> st = new HashSet<>();
        for (int i = 0; i < n; i++) {
            st.add(find(i));  // Insert unique root representatives into the set
        }

        return st.size();  // The number of unique roots gives the number of components
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3493_PropertiesGraph_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3493_properties_graph/java/Solution3493_PropertiesGraph_Approach1Test.java)
- [`Solution3493_PropertiesGraph_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3493_properties_graph/java/Solution3493_PropertiesGraph_Approach2Test.java)
- [`Solution3493_PropertiesGraph_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3493_properties_graph/java/Solution3493_PropertiesGraph_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

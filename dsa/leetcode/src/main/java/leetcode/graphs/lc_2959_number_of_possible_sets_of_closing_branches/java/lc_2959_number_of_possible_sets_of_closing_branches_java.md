<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2959 — Number of Possible Sets of Closing Branches

### *Graphs & Shortest Path · Bit Manipulation, Graph Theory, Heap (Priority Queue), Enumeration, Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2959** | 🔴 Hard | Bit Manipulation, Graph Theory, Heap (Priority Queue), Enumeration, Shortest Path | [`Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach1.java`](./Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach1.java) · [`Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach2.java`](./Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach2.java) · [`Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach3.java`](./Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-possible-sets-of-closing-branches/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a company with `n` branches across the country, some of which are connected by roads. Initially, all branches are reachable from each other by traveling some roads.

The company has realized that they are spending an excessive amount of time traveling between their branches. As a result, they have decided to close down some of these branches (**possibly none**). However, they want to ensure that the remaining branches have a distance of at most `maxDistance` from each other.

The **distance** between two branches is the **minimum** total traveled length needed to reach one branch from another.

You are given integers `n`, `maxDistance`, and a **0-indexed** 2D array `roads`, where `roads[i] = [u_i, v_i, w_i]` represents the **undirected** road between branches `u_i` and `v_i` with length `w_i`.

Return _the number of possible sets of closing branches, so that any branch has a distance of at most_`maxDistance` _from any other_.

**Note** that, after closing a branch, the company will no longer have access to any roads connected to it.

**Note** that, multiple roads are allowed.

**Example 1:**

![](./images/lc_2959_number_of_possible_sets_of_closing_branches_img1.png)
    
    
    **Input:** n = 3, maxDistance = 5, roads = [[0,1,2],[1,2,10],[0,2,10]]
    **Output:** 5
    **Explanation:** The possible sets of closing branches are:
    - The set [2], after closing, active branches are [0,1] and they are reachable to each other within distance 2.
    - The set [0,1], after closing, the active branch is [2].
    - The set [1,2], after closing, the active branch is [0].
    - The set [0,2], after closing, the active branch is [1].
    - The set [0,1,2], after closing, there are no active branches.
    It can be proven, that there are only 5 possible sets of closing branches.
    

**Example 2:**

![](./images/lc_2959_number_of_possible_sets_of_closing_branches_img2.png)
    
    
    **Input:** n = 3, maxDistance = 5, roads = [[0,1,20],[0,1,10],[1,2,2],[0,2,2]]
    **Output:** 7
    **Explanation:** The possible sets of closing branches are:
    - The set [], after closing, active branches are [0,1,2] and they are reachable to each other within distance 4.
    - The set [0], after closing, active branches are [1,2] and they are reachable to each other within distance 2.
    - The set [1], after closing, active branches are [0,2] and they are reachable to each other within distance 2.
    - The set [0,1], after closing, the active branch is [2].
    - The set [1,2], after closing, the active branch is [0].
    - The set [0,2], after closing, the active branch is [1].
    - The set [0,1,2], after closing, there are no active branches.
    It can be proven, that there are only 7 possible sets of closing branches.
    

**Example 3:**
    
    
    **Input:** n = 1, maxDistance = 10, roads = []
    **Output:** 2
    **Explanation:** The possible sets of closing branches are:
    - The set [], after closing, the active branch is [0].
    - The set [0], after closing, there are no active branches.
    It can be proven, that there are only 2 possible sets of closing branches.
    

**Constraints:**

  * `1 <= n <= 10`
  * `1 <= maxDistance <= 10^5`
  * `0 <= roads.length <= 1000`
  * `roads[i].length == 3`
  * `0 <= u_i, v_i <= n - 1`
  * `u_i != v_i`
  * `1 <= w_i <= 1000`
  * All branches are reachable from each other by traveling some roads.

---

## ☕ Java Solutions

### 💡 Approach 1: Floyd + DFS O(n^3 * 2^n) with explain. — [`Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach1.java`](./Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
As max n is only 10, we can using brute force to try every combations and for each combation, we use floyd to check if current combation is valid by "deleting" all the "true" nodes in the combation.
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n^3 * 2^n)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n^2) + O(2^n)(recursion memory)

_Explanation source: [original post](https://leetcode.com/problems/number-of-possible-sets-of-closing-branches/solutions/6945031/)_

```java
import java.util.*;

public class Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach1 {
    static int[][] dist = new int[10][10]; // use this to "delete"
    static int[][] temp = new int[10][10]; // store the oringal edges

    static boolean[] seen = new boolean[10]; // used in dfs
    int n, max; // n: number of, max: maxDistance

    public int numberOfSets(int a, int maxDistance, int[][] roads) {
        n = a;
        max = maxDistance;
        if(n == 1)return 2;//there is only two possible for one node.

        // clear the old data as we use static memory in java
        for (int i = 0; i < n; i++) {
            seen[i] = false;
            for (int j = 0; j < n; j++) {
                temp[i][j] = Integer.MAX_VALUE;// set each weight from i to j is inf
            }
            temp[i][i] = 0; // i to itself is 0
        }

        // build the graph
        for (int[] road : roads) {
            int u = road[0], v = road[1], w = road[2];
            // bi-direction
            // min is uesd to avoid same edge with different weight.
            temp[u][v] = Math.min(temp[u][v], w);
            temp[v][u] = Math.min(temp[v][u], w);
        }
        if(n == 2)return temp[0][1] <= maxDistance ? 4 : 3;
        // begin dfs
        return f(0);
    }

    // clear previous dfs' effect 
    void clear(){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dist[i][j] = temp[i][j];
            }
        }
    }

    // dfs
    int f(int start){
        if(start == n)return floyd() ? 1 : 0; // base case
        int ans = f(start+1); // not choose
        seen[start] = true; // choose
        ans += f(start+1); // choose
        seen[start] = false; // backtracking
        return ans;
    }

    boolean floyd(){
        clear();
        for (int k = 0; k < n; k++) {
            if(seen[k])continue;// if k is a "deleting" node
            for (int i = 0; i < n; i++) {
                if(seen[i])continue;//if i is a "deleting" node
                for (int j = 0; j < n; j++) {
                    if(seen[j])continue;//if j is a "deleting" node
                    if(dist[i][k] == Integer.MAX_VALUE || dist[k][j] == Integer.MAX_VALUE)continue;// if no road, continue
                    dist[i][j] = Math.min(dist[i][j], dist[i][k]+dist[k][j]); // update dist between i and j.
                }
            }
        }
        // check if "deleting" all node in this combation.
        for (int i = 0; i < n; i++) {
            if(seen[i])continue; 
            for (int j = 0; j < n; j++) {
                if(seen[j])continue;
                if(dist[i][j] > max)return false;// invalid
            }
        }
        return true; // valid
    }
}
```

### 💡 Approach 2: Java Easy Solution — [`Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach2.java`](./Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

We need to count how many subsets of nodes (cities) form a graph where the shortest distance between any two selected nodes is at most maxDistance.

Since n is relatively small (n ≤ 10), we can generate all possible subsets of nodes using bitmasking. For each subset, we extract the subgraph formed by only those nodes and use Floyd-Warshall to compute shortest paths between every pair.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Bitmasking for Subsets:

- Use a mask from 0 to (1 << n) - 1 to generate all 2^n subsets.

- For each subset, check if it's valid (i.e., all pairwise shortest paths ≤ maxDistance).

2. Filtering Valid Nodes:

- From the current mask, extract which nodes are active (selected).

- Build a mapping from actual node indices to their positions in the reduced graph.

3. Build Distance Matrix:

- For the current subset, initialize a dist[i][j] matrix with INF values.

- Add direct roads (edges) between only the active nodes.

4. Apply Floyd-Warshall:

- Compute all-pairs shortest paths in the current subgraph.

5. Check Max Distance:

- If any pair of active nodes has shortest path distance > maxDistance, reject the subset.

6. Count Valid Subsets:

- If all conditions are satisfied, increment the count.
**Complexity**

- Time complexity:O(2^n * n^3)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n^2)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-possible-sets-of-closing-branches/solutions/6901087/)_

```java
import java.util.*;

public class Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach2 {
    public int numberOfSets(int n, int maxDistance, int[][] roads) {
        int count = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (isValid(mask, n, maxDistance, roads)) {
                count++;
            }
        }
        return count;
    }
    private boolean isValid(int mask, int n, int maxDistance, int[][] roads) {
        List<Integer> active = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) != 0) active.add(i);
        }
        if (active.isEmpty()) return true;
        int size = active.size();
        int[][] dist = new int[size][size];
        for (int i = 0; i < size; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
            dist[i][i] = 0;
        }
        Map<Integer, Integer> nodeToActive = new HashMap<>();
        for (int i = 0; i < size; i++) {
            nodeToActive.put(active.get(i), i);
        }
        for (int[] road : roads) {
            int u = road[0], v = road[1], w = road[2];
            if ((mask & (1 << u)) != 0 && (mask & (1 << v)) != 0) {
                int i = nodeToActive.get(u), j = nodeToActive.get(v);
                if (w < dist[i][j]) {
                    dist[i][j] = w;
                    dist[j][i] = w;
                }
            }
        }
        for (int k = 0; k < size; k++) {
            for (int i = 0; i < size; i++) {
                if (dist[i][k] == Integer.MAX_VALUE) continue;
                for (int j = 0; j < size; j++) {
                    if (dist[k][j] == Integer.MAX_VALUE) continue;
                    if (dist[i][j] > dist[i][k] + dist[k][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (dist[i][j] > maxDistance) {
                    return false;
                }
            }
        }
        return true;
    }
}
```

### 💡 Approach 3: Backtracking for Subsets and Floyd Warshall for Distance — [`Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach3.java`](./Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach3.java)

#### 📝 Explanation

**Intuition**

I don't have a good grasp over Bitwise operations and find it extremely difficult to explain it in an interview. Therefore using simple backtracking for generating subsets.

**Approach**

<!-- Describe your approach to solving the problem. -->
Backtracking for generating subsets and Floyd Warhsall for shortest distance.

_Explanation source: [original post](https://leetcode.com/problems/number-of-possible-sets-of-closing-branches/solutions/6400949/)_

```java
import java.util.*;

public class Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach3 {

     public int numberOfSets(int n, int maxDistance, int[][] roads) {
        int validSubsets = 0;
        List<Set<Integer>> subsets = generateSubsets(n);
        System.out.println(subsets);

        for (Set<Integer> subset: subsets) {
            if (subset.isEmpty()) {
                validSubsets++;
            } else {
                if (isValidSubset(new ArrayList<>(subset), n, maxDistance, roads)) {
                    validSubsets++;
                }
            }
        }

        return validSubsets;
    }

    public List<Set<Integer>> generateSubsets(int n) {
        List<Set<Integer>> subsets = new ArrayList<>();
        generateSubsets(n, new HashSet<>(), subsets, 0);
        return subsets;
    }

    private void generateSubsets(int n, Set<Integer> currentSubset, List<Set<Integer>> result, int index) {
        if (index == n) {
            result.add(new HashSet<>(currentSubset));
            return;
        }

        // exclude the current element and create subsets
        generateSubsets(n, currentSubset, result, index + 1);
        
        // include the current element and create subsets
        currentSubset.add(index);
        generateSubsets(n, currentSubset, result, index + 1);
        currentSubset.remove(index);
    }

    private boolean isValidSubset(List<Integer> subset, int n, int maxDistance, int[][] roads) {
        if (subset.size() <= 1) {
            return true;
        }

        int[][] dist = new int[n][n];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE / 2);
        }
        for (int i = 0; i < n; i++) {
            dist[i][i] = 0;
        }

        for (int[] road : roads) {
            int u = road[0];
            int v = road[1]; 
            int w = road[2];
            if (subset.contains(u) && subset.contains(v)) {
                dist[u][v] = Math.min(dist[u][v], w);
                dist[v][u] = Math.min(dist[v][u], w);
            }
        }

        // Floyd-Warshall algorithm to compute shortest paths
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][j] > dist[i][k] + dist[k][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        for (int i = 0; i < subset.size(); i++) {
            for (int j = i + 1; j < subset.size(); j++) {
                int u = subset.get(i);
                int v = subset.get(j);
                if (dist[u][v] > maxDistance) {
                    return false;
                }
            }
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2959_number_of_possible_sets_of_closing_branches/java/Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach1Test.java)
- [`Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2959_number_of_possible_sets_of_closing_branches/java/Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach2Test.java)
- [`Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_2959_number_of_possible_sets_of_closing_branches/java/Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

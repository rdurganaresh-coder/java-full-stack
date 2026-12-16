<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1579 — Remove Max Number of Edges to Keep Graph Fully Traversable

### *Arrays, Hashing & Greedy · Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1579** | 🔴 Hard | Union-Find, Graph Theory | [`Solution1579_RemoveMaxNumberOfEdgesToKeepGraphFullyTraversable.java`](./Solution1579_RemoveMaxNumberOfEdgesToKeepGraphFullyTraversable.java) | [Open Problem](https://leetcode.com/problems/remove-max-number-of-edges-to-keep-graph-fully-traversable/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob have an undirected graph of `n` nodes and three types of edges:

  * Type 1: Can be traversed by Alice only.
  * Type 2: Can be traversed by Bob only.
  * Type 3: Can be traversed by both Alice and Bob.



Given an array `edges` where `edges[i] = [type_i, u_i, v_i]` represents a bidirectional edge of type `type_i` between nodes `u_i` and `v_i`, find the maximum number of edges you can remove so that after removing the edges, the graph can still be fully traversed by both Alice and Bob. The graph is fully traversed by Alice and Bob if starting from any node, they can reach all other nodes.

Return _the maximum number of edges you can remove, or return_ `-1` _if Alice and Bob cannot fully traverse the graph._

**Example 1:**

**![](./images/lc_1579_remove_max_number_of_edges_to_keep_graph_fully_traversable_img1.png)**
    
    
    **Input:** n = 4, edges = [[3,1,2],[3,2,3],[1,1,3],[1,2,4],[1,1,2],[2,3,4]]
    **Output:** 2
    **Explanation:** If we remove the 2 edges [1,1,2] and [1,1,3]. The graph will still be fully traversable by Alice and Bob. Removing any additional edge will not make it so. So the maximum number of edges we can remove is 2.
    

**Example 2:**

**![](./images/lc_1579_remove_max_number_of_edges_to_keep_graph_fully_traversable_img2.png)**
    
    
    **Input:** n = 4, edges = [[3,1,2],[3,2,3],[1,1,4],[2,1,4]]
    **Output:** 0
    **Explanation:** Notice that removing any edge will not make the graph fully traversable by Alice and Bob.
    

**Example 3:**

**![](./images/lc_1579_remove_max_number_of_edges_to_keep_graph_fully_traversable_img3.png)**
    
    
    **Input:** n = 4, edges = [[3,2,3],[1,1,2],[2,3,4]]
    **Output:** -1
    **Explanation:** In the current graph, Alice cannot reach node 4 from the other nodes. Likewise, Bob cannot reach 1. Therefore it's impossible to make the graph fully traversable.

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= edges.length <= min(10^5, 3 * n * (n - 1) / 2)`
  * `edges[i].length == 3`
  * `1 <= type_i <= 3`
  * `1 <= u_i < v_i <= n`
  * All tuples `(type_i, u_i, v_i)` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1579_RemoveMaxNumberOfEdgesToKeepGraphFullyTraversable.java`](./Solution1579_RemoveMaxNumberOfEdgesToKeepGraphFullyTraversable.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

**The video doesn\'t have the code part today due to some failure. Please watch it from the solution below. Sorry for it.**

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To solve this problem, we need to ensure that both Alice and Bob can traverse the entire graph independently. This can be achieved by ensuring each has a connected graph (spanning tree). Using the Union-Find data structure, we can efficiently manage the connectivity of the graph. The goal is to maximize the number of edges removed while ensuring both Alice and Bob can still traverse all nodes.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Initialize Union-Find Structures**: Create two separate Union-Find structures, one for Alice and one for Bob, to manage their connectivity.
2. **Process Type 3 Edges First**: Type 3 edges are the most valuable because they can be used by both Alice and Bob. We iterate through these edges first and attempt to add them to both Alice\'s and Bob\'s graphs. If the edge successfully connects two previously unconnected components for either Alice or Bob, it is necessary.
3. **Process Type 1 and Type 2 Edges**: After handling type 3 edges, we separately process type 1 edges for Alice and type 2 edges for Bob. These edges are only useful if they connect new components for Alice or Bob, respectively.
4. **Check Full Connectivity**: After processing all edges, we check if both Alice\'s and Bob\'s graphs are fully connected.
5. **Calculate Removable Edges**: The number of removable edges is the total number of edges minus the number of edges required to ensure full connectivity for both Alice and Bob.

**Complexity**

- **Time Complexity**:
  - The Union-Find operations (find and union) are nearly constant time due to path compression and union by rank.
  - Processing all edges involves iterating through them twice, giving a complexity of \\(O(E)\\), where \\(E\\) is the number of edges.
- **Space Complexity**:
  - We use extra space for the Union-Find data structures, each requiring \\(O(N)\\) space for representative and component size arrays, where \\(N\\) is the number of nodes.

**Explanation**

1. **Initialization**:
    - Create two Union-Find instances: one for Alice and one for Bob.
    - Initialize the number of edges required to be included in the graph (`edgesRequired`).

    | Variable        | Description                                         |
    |-----------------|-----------------------------------------------------|
    | `alice`         | Union-Find instance for Alice                       |
    | `bob`           | Union-Find instance for Bob                         |
    | `edgesRequired` | Counter for edges that are required in the graph    |

2. **Processing Type 3 Edges**:
    - First, include all type 3 edges, which can be used by both Alice and Bob.

    | Edge Type | Operation                                                   |
    |-----------|-------------------------------------------------------------|
    | Type 3    | Try to union nodes in both `alice` and `bob` Union-Find     |
    |           | If successful in either, increment `edgesRequired`          |

3. **Processing Type 1 and Type 2 Edges**:
    - Process remaining edges: type 1 (Alice) and type 2 (Bob).

    | Edge Type | Operation                                                   |
    |-----------|-------------------------------------------------------------|
    | Type 1    | Try to union nodes in `alice` Union-Find                    |
    |           | If successful, increment `edgesRequired`                    |
    | Type 2    | Try to union nodes in `bob` Union-Find                      |
    |           | If successful, increment `edgesRequired`                    |

4. **Final Check**:
    - Ensure both Alice and Bob can fully traverse the graph by checking if their respective Union-Find structures are fully connected.

    | Condition                                | Action                          |
    |------------------------------------------|---------------------------------|
    | Both `alice` and `bob` are connected     | Return `len(edges) - edgesRequired` |
    | Either `alice` or `bob` is not connected | Return `-1`                         |

**Example Walkthrough**

**Example Input**:

**Processing Steps**:

1. **Initialize**:
    - `alice` and `bob` Union-Find instances.
    - `edgesRequired = 0`.

2. **Type 3 Edges**:
    - Process `[3,1,2]`:
        - Union nodes 1 and 2 in both `alice` and `bob`.
        - Increment `edgesRequired` to 1.
    - Process `[3,2,3]`:
        - Union nodes 2 and 3 in both `alice` and `bob`.
        - Increment `edgesRequired` to 2.

3. **Type 1 and Type 2 Edges**:
    - Process `[1,1,3]` for `alice`:
        - Union nodes 1 and 3.
        - Increment `edgesRequired` to 3.
    - Process `[1,2,4]` for `alice`:
        - Union nodes 2 and 4.
        - Increment `edgesRequired` to 4.
    - Process `[1,1,2]` for `alice`:
        - Union not needed (already connected), no increment.
    - Process `[2,3,4]` for `bob`:
        - Union nodes 3 and 4.
        - Increment `edgesRequired` to 5.

4. **Final Check**:
    - Both `alice` and `bob` Union-Find structures are fully connected.
    - Total edges: 6, edges required: 5.
    - Edges removed: `6 - 5 = 1`.

**Output**:

_Explanation source: [original post](https://leetcode.com/problems/remove-max-number-of-edges-to-keep-graph-fully-traversable/solutions/5389181/)_

```java
import java.util.*;

public class Solution1579_RemoveMaxNumberOfEdgesToKeepGraphFullyTraversable {
    public int maxNumEdgesToRemove(int n, int[][] edges) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1579_RemoveMaxNumberOfEdgesToKeepGraphFullyTraversableTest.java`](../../../../../../test/java/leetcode/arrays/lc_1579_remove_max_number_of_edges_to_keep_graph_fully_traversable/java/Solution1579_RemoveMaxNumberOfEdgesToKeepGraphFullyTraversableTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

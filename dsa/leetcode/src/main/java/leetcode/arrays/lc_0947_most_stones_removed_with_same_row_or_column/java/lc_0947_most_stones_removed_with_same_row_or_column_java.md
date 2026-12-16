<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #947 — Most Stones Removed with Same Row or Column

### *Arrays, Hashing & Greedy · Hash Table, Depth-First Search, Union-Find, Graph Theory, Bipartite Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#947** | 🟡 Medium | Hash Table, Depth-First Search, Union-Find, Graph Theory, Bipartite Graph | [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1.java`](./Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1.java) · [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2.java`](./Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2.java) · [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach3.java`](./Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach3.java) | [Open Problem](https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

On a 2D plane, we place `n` stones at some integer coordinate points. Each coordinate point may have at most one stone.

A stone can be removed if it shares either **the same row or the same column** as another stone that has not been removed.

Given an array `stones` of length `n` where `stones[i] = [x_i, y_i]` represents the location of the `i^th` stone, return _the largest possible number of stones that can be removed_.

**Example 1:**
    
    
    **Input:** stones = [[0,0],[0,1],[1,0],[1,2],[2,1],[2,2]]
    **Output:** 5
    **Explanation:** One way to remove 5 stones is as follows:
    1. Remove stone [2,2] because it shares the same row as [2,1].
    2. Remove stone [2,1] because it shares the same column as [0,1].
    3. Remove stone [1,2] because it shares the same row as [1,0].
    4. Remove stone [1,0] because it shares the same column as [0,0].
    5. Remove stone [0,1] because it shares the same row as [0,0].
    Stone [0,0] cannot be removed since it does not share a row/column with another stone still on the plane.
    

**Example 2:**
    
    
    **Input:** stones = [[0,0],[0,2],[1,1],[2,0],[2,2]]
    **Output:** 3
    **Explanation:** One way to make 3 moves is as follows:
    1. Remove stone [2,2] because it shares the same row as [2,0].
    2. Remove stone [2,0] because it shares the same column as [0,0].
    3. Remove stone [0,2] because it shares the same row as [0,0].
    Stones [0,0] and [1,1] cannot be removed since they do not share a row/column with another stone still on the plane.
    

**Example 3:**
    
    
    **Input:** stones = [[0,0]]
    **Output:** 0
    **Explanation:** [0,0] is the only stone on the plane, so you cannot remove it.
    

**Constraints:**

  * `1 <= stones.length <= 1000`
  * `0 <= x_i, y_i <= 10^4`
  * No two stones are at the same coordinate point.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1.java`](./Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Imagine as if you are playing a game on a really big chessboard. You have scattered the stones across this board where each is occupying its own square now we can remove a stone if  and only if  there is a other stone in the same row or same column. Our job is to Remove as many stones as we can. At first, this might look very straightforward just keep removing the stones which share rows or columns until you can not any longer But what about the order in which we remove stones, it matters. Make a wrong choice in early stages and there is a chance that we leave stones stranded, unable to be removed.

We are dealing with up to 1000 stones here which are spread across a board that is 10,000 squares on each side. That\'s a lot of possibilities to consider. How do we ensure we\'re making the optimal choices?

I wanted to try all possible removal sequences! I thought, We could start with any stone, if possible we can remove it and after that we can try to remove the rest recursively. By searching all paths, we\'d surely find the solution which is optimal. But With up to 1000 stones the number of removal sequences which are possible is very large. We\'re talking about a factorial growth in possibilities. Even for a modest number of stones this approach would take very long.

Try to visualize the stones and their relationships, lines connecting stones in the same rows and columns, forming a network across the board. This visualization is important tell me does it reminds you of graphs??

What if, instead of thinking about the individual stones, we considered these connections I mean after all the ability to remove a stone depends on its connections to other stones.

With this new perspective I hope you can see that our chessboard has transformed into a graph where Each stone became a node and the shared rows and columns became edges that are connecting these nodes. Now our problem looks a lot like finding connected components in a graph. Think about it in a connected group of stones, we can remove all but one of them. The last one has to stay because it no longer shares a row or column with any other stone all its "friends" have been removed. Instead of focusing on the sequence of removing them, we can instead focus on finding out these connected groups. The maximum number of removable stones would be the total number of stones minus the number of these groups (since we have to leave one stone per group).

With the help of this graph thing, my next thought was to use depth-first search (DFS). We could start at any stone, use DFS to find all connected stones mark them for removal, and repeat until we\'ve covered the entire board. It would correctly identify the connected components and give us the right answer. But think about it how would we efficiently find all stones in the same row or column,
We could maintain lists of stones for each row and column, but that would require a lot of space and time to set up. Or we could scan through all stones for each DFS step, but the thing is that would be slow for a large number of stones.You can use DSU it is better at grouping elements and finding out if two elements belong to the same group. But you might question how could we apply DSU to this problem Well try to shift your perspective once again. Instead of thinking about stones as the primary elements what if we considered rows and columns as the elements to be grouped? Every stone connects a row with a column, by its very position. If we treat rows and columns as the elements in our DSU, then placing a stone is same as performing a union (merging) of a row group with a column group.

With this new approach in mind, try to think how do we represent rows and columns in a way that doesn\'t confuse them I mean We can\'t use the same numbering system for both as that would muddle our groups. Its simple: offset the column values by a large number. By adding 10,001 (just beyond the maximum row value) to each column number, we  create two separate ranges where one is for rows and one is for columns. This will then allow our DSU structure to treat them as distinct elements while still maintaining their relationships.
 Also we needed to keep careful track of the number of unique components. Each new row or column encountered would start as its own component. These components would merge as we process the stones. The final number of components would be improtant in determining how many stones we could remove.

This tracking part solves our problem We start with zero components. and Each time we encounter a new row or column, we increment our count also Each time we merge two components (by placing a stone), we decrement the count. In the end, the count gives us the number of connected components in our graph.

What if all stones are in the same row In this case, we\'d have two components the row and the column and we could remove all but one stone. What if no stones share any rows or columns Then each stone would be its own component, and we couldn\'t remove any. Our DSU approach handles these cases automatically. Whether we have one large group or many small ones, the component count will accurately reflect the situation.

**Mathematical Intuition for the DSU Approach:**

Imagine this problem as a graph here each stone is representsing a node and the two nodes are connected if they are sharing the same row or the same column. Mathematically, you can say that the stone positions is a set $S = \\{(x_1, y_1), (x_2, y_2), \\dots, (x_n, y_n)\\}$.

Think of two functions: $f_r(x, y) = x$ and $f_c(x, y) = y + k$, where $k$ is a large constant (i.e. 10001 in this case). These functions map the 2D coordinates of stones into a 1D space by separating rows and columns. If we apply these to the set $S$, we will get two new sets: $R = \\{f_r(x, y) \\mid (x, y) \\in S\\}$ and $C = \\{f_c(x, y) \\mid (x, y) \\in S\\}$, which represents all unique rows and columns.

The union of these sets $U = R \\cup C$ captures all unique rows and columns as if they were part of a larger "super set." The DSU structure operates on this set $U$, merging elements as we process each stone. Note that the number of connected components in this graph is given by $|U| - (|R \\cup C| - |S|)$, where $|R \\cup C|$ represents the total number of unique rows and columns.

The number of stones we can remove is $|S| - (|R| + |C| - (|R \\cup C| - |S|)) = 2|S| - |R \\cup C|$. In simpler terms, $|S| - |U| + 1$ gives the number of stones that can be removed because $|U|$ represents the number of connected components and in each component we can remove all except one stone. This formulation shows how we\'ve transformed a 2D problem into a 1D set operation, allowing us to count the number of removable stones.

This approach using DSU with rows and columns as elements is better to any of those DFS or other appraoches that you might see as  We process each stone exactly once, performing constant-time DSU operations for each. This scales well even for the maximum input size of 1000 stones. We\'ve eliminated the need to explicitly track connections between stones. The row-column unions implicitly capture all necessary relationships.
It handles all possible configurations of stones, from highly connected to completely disconnected, without any special cases.

**Approach**

Let\'s break it down in detail:

1. **Data Structure Initialization:**
   - We create an array `setRepresentatives` of size 20003. Why this specific size?
     * Rows are represented by indices 1 to 10001 (adding 1 to avoid using index 0)
     * Columns are represented by indices 10002 to 20002 (adding 10002 to differentiate from rows)
     * This allows us to handle the maximum possible coordinate value of 10000 for both rows and columns
   - We initialize a `connectedComponentCount` to 0. This will keep track of the number of unique components in our DSU structure.

2. **Stone Processing:**
   For each stone, we perform the following steps:
   - Convert the row coordinate to a unique identifier: `rowElement = stonePosition[0] + 1`
     * Adding 1 ensures we don\'t use index 0, which we reserve to indicate an uninitialized state
   - Convert the column coordinate to a unique identifier: `columnElement = stonePosition[1] + 10002`
     * Adding 10002 shifts all column identifiers above the range used for rows, preventing any overlap
   - Call `mergeComponents(rowElement, columnElement, setRepresentatives)`
     * This step connects the row and column of the current stone

3. **The `findRepresentative` Method:**
   This method is the core of our DSU structure. It does three crucial things:
   a) Initializes new elements:
      - If `setRepresentatives[element] == 0`, it means we\'ve encountered this element for the first time
      - We set it as its own representative: `setRepresentatives[element] = element`
      - We increment `connectedComponentCount`, as we\'ve found a new unique component
   b) Finds the representative of a set:
      - If an element is its own representative (`setRepresentatives[element] == element`), we return it
      - Otherwise, we recursively find the representative of its parent
   c) Implements path compression:
      - After finding the true representative, we update `setRepresentatives[element]` to point directly to it
      - This flattens the tree structure, optimizing future lookups

4. **The `mergeComponents` Method:**
   This method connects two elements (in our case, a row and a column). Here\'s what it does:
   - Find the representatives of both elements using `findRepresentative`
   - If the representatives are different (i.e., the elements are in different sets):
     * We merge the sets by making one representative point to the other: `setRepresentatives[repB] = repA`
     * We decrement `connectedComponentCount`, as two components have become one

5. **Result Calculation:**
   - The total number of stones that can be removed is the difference between the total number of stones and the number of connected components
   - This works because in each connected component, we can remove all stones except one

By representing rows and columns as separate elements in our DSU structure, we automatically connect all stones that share a row or column. When we merge a row and column, we\'re effectively saying "all stones in this row are connected to all stones in this column."

This approach  solves the problem without need for explicit graph construction or DFS traversal, making it both time and space efficient.

**Complexity**

**Time Complexity: $O(N * \u03B1(N) + M)$**
Here N is the number of stones \u03B1(N) is the inverse Ackermann function and M is 20003 (the size of the setRepresentatives array)

- $O(M)$ for initializing the setRepresentatives array
- $O(N * \u03B1(N))$ for processing N stones using Union-Find operations
The overall time complexity is $O(N \\cdot \\alpha(N) + M)$ Since $M$ is a constant (20003), it can be considered negligible compared to $N \\cdot \\alpha(N)$ for large $N$ and also $\u03B1(N)$ grows extremely slowly and is effectively constant for all practical values of N \u03B1(N) \u2264 4. So, the time complexity is nearly linear O(N), for practical purposes $O(N \\cdot \\alpha(N))$ dominates.

>Thanks to @xkatianx for pointing out the correct TC

**Space Complexity: $O(N)$**

1. While we use a fixed-size array of 20003 elements, the actual space usage scales with N (number of stones) in the worst case.

2. The stones can be distributed sparsely across a large coordinate range (0 <= xi, yi <= 10^4), potentially utilizing O(N) elements of the array.

3. Even though the total allocated space is constant, the effective space used within this allocation can be proportional to N.

4. In the worst-case scenario, we might need to use a distinct element in the array for each stone, resulting in O(N) space usage. The space complexity is determined by the maximum amount of memory that could be actively used, not just the total allocation.

**Given Stones**

- Stones are located at: \\((0,0), (0,1), (1,0), (1,2), (2,1), (2,2)\\).

**Initialization**

- `setRepresentatives` is used to store the representative (leader) for both rows and columns.
- Rows are indexed from 1 to 10001, and columns are indexed from 10002 to 20002.
- `connectedComponentCount` keeps track of the number of connected components.

 **Step-by-Step**

**Step 1: Process the First Stone \\([0, 0]\\)**
- \\(x = 0\\), \\(y = 0\\).
- Row index for \\(0\\) is `1`.
- Column index for \\(0\\) is `10002`.
- Call `findRepresentative(1)` and `findRepresentative(10002)`.
  - Since both are new elements, they become their own representatives:
    - `findRepresentative(1) = 1`
    - `findRepresentative(10002) = 10002`
- Since they belong to different components, call `mergeComponents(1, 10002)`:
  - The smaller index `1` becomes the representative.
  - `setRepresentatives[10002] = 1`
  - `connectedComponentCount` is incremented by 1 for both row and column, but then decremented by 1 after the union, so it remains `1`.

**Step 2: Process the Second Stone \\([0, 1]\\)**
- \\(x = 0\\), \\(y = 1\\).
- Row index for \\(0\\) is `1`.
- Column index for \\(1\\) is `10003`.
- Call `findRepresentative(1)` and `findRepresentative(10003)`.
  - `findRepresentative(1) = 1` (already merged from the previous step).
  - Since column `1` is new, `findRepresentative(10003) = 10003`.
- Since they belong to different components, call `mergeComponents(1, 10003)`:
  - `1` remains the representative.
  - `setRepresentatives[10003] = 1`
  - `connectedComponentCount` remains `1` after the union.

**Step 3: Process the Third Stone \\([1, 0]\\)**
- \\(x = 1\\), \\(y = 0\\).
- Row index for \\(1\\) is `2`.
- Column index for \\(0\\) is `10002`.
- Call `findRepresentative(2)` and `findRepresentative(10002)`.
  - Since row `1` is new, `findRepresentative(2) = 2`.
  - `findRepresentative(10002) = 1` (already merged with \\([0, 0]\\)).
- Since they belong to different components, call `mergeComponents(2, 1)`:
  - `1` remains the representative.
  - `setRepresentatives[2] = 1`
  - `connectedComponentCount` remains `1` after the union.

**Step 4: Process the Fourth Stone \\([1, 2]\\)**
- \\(x = 1\\), \\(y = 2\\).
- Row index for \\(1\\) is `2`.
- Column index for \\(2\\) is `10004`.
- Call `findRepresentative(2)` and `findRepresentative(10004)`.
  - `findRepresentative(2) = 1` (already merged with \\([1, 0]\\)).
  - Since column `2` is new, `findRepresentative(10004) = 10004`.
- Since they belong to different components, call `mergeComponents(1, 10004)`:
  - `1` remains the representative.
  - `setRepresentatives[10004] = 1`
  - `connectedComponentCount` remains `1` after the union.

**Step 5: Process the Fifth Stone \\([2, 1]\\)**
- \\(x = 2\\), \\(y = 1\\).
- Row index for \\(2\\) is `3`.
- Column index for \\(1\\) is `10003`.
- Call `findRepresentative(3)` and `findRepresentative(10003)`.
  - Since row `2` is new, `findRepresentative(3) = 3`.
  - `findRepresentative(10003) = 1` (already merged with \\([0, 1]\\)).
- Since they belong to different components, call `mergeComponents(3, 1)`:
  - `1` remains the representative.
  - `setRepresentatives[3] = 1`
  - `connectedComponentCount` remains `1` after the union.

**Step 6: Process the Sixth Stone \\([2, 2]\\)**
- \\(x = 2\\), \\(y = 2\\).
- Row index for \\(2\\) is `3`.
- Column index for \\(2\\) is `10004`.
- Call `findRepresentative(3)` and `findRepresentative(10004)`.
  - `findRepresentative(3) = 1` (already merged with \\([2, 1]\\)).
  - `findRepresentative(10004) = 1` (already merged with \\([1, 2]\\)).
- Both already belong to the same component, so no union is needed.

**Connected Components**

After processing all stones, the entire grid is connected as a single component, with `1` as the root representative.

**Calculating Removable Stones**

The algorithm calculates the number of removable stones as `|S| - C`, where:
- `|S| = 6` (total number of stones).
- `C = 1` (only one connected component).

Thus, the number of removable stones is `6 - 1 = 5`.

---
**Mathematical Proof**

**1. Problem Recap**

Given $n$ stones on a 2D plane at integer coordinates, the goal is to determine the maximum number of stones that can be removed. A stone can be removed if it shares a row or column with at least one other stone.

**2. Key Insight**

The maximum number of stones that can be removed equals the total number of stones minus the number of connected components on the grid.

**3. Graph Representation**

The stones and their relationships can be modeled as a graph:
- **Nodes**: Each stone is a node.
- **Edges**: An edge exists between two nodes if the corresponding stones share the same row or column.

**Connected Component**: A connected component is a group of stones such that every stone in the group is connected, directly or indirectly, through shared rows or columns.

**4. Lemma: Maximum Stones Removable from a Connected Component**

**Lemma**: In a connected component of $k$ stones, the maximum number of removable stones is $k - 1$.

**Inductive Proof**:

1. **Base Case (k \u2264 2)**:
   - For $k = 1$: No stones can be removed, so $k - 1 = 0$.
   - For $k = 2$: One stone can be removed, so $k - 1 = 1$.

2. **Induction Hypothesis**:
   - Assume the statement holds for all connected components with $k$ stones.

3. **Inductive Step**:
   - Consider a connected component $C$ of size $k + 1$.
   - Label each stone in $C$ with the number of other stones in $C$ it shares a coordinate with.
   - Remove the stone with the smallest label and decrement the labels of stones that share a coordinate with this removed stone.
   - The remaining component(s) have a combined size of $k$. No stone could be isolated in this process since if it were, the component would have been of size $\u2264 2$ originally.
   - By the induction hypothesis, we can remove $k - 1$ stones from the remaining component(s), allowing a total of $k$ stones to be removed from $C$.

Thus, the maximum number of stones that can be removed from a connected component of size $k + 1$ is $k$.

**5. Theorem: Maximum Removable Stones**

The maximum number of removable stones $R$ is given by $R = |S| - C$, where:
- $|S|$ is the total number of stones.
- $C$ is the number of connected components.

**Proof**:
1. **Sum of Stones in All Components**:
   - Let $k_1, k_2, ..., k_C$ be the number of stones in each of the $C$ connected components.
   - The total number of stones is $|S| = k_1 + k_2 + ... + k_C$.

2. **Removable Stones in Each Component**:
   - From the lemma, in each component $i$, we can remove $k_i - 1$ stones.
   - Therefore, the total number of removable stones is $R = \u2211(k_i - 1)$ for $i$ from 1 to $C$.

3. **Simplifying the Formula**:
   - Expand the sum: $R = (k_1 - 1) + (k_2 - 1) + ... + (k_C - 1)$.
   - This simplifies to $R = (k_1 + k_2 + ... + k_C) - C$.
   - Since $|S| = k_1 + k_2 + ... + k_C$, we have $R = |S| - C$.

This shows that the maximum number of stones that can be removed is the total number of stones minus the number of connected components.

**6. Induction Proof for Algorithm Correctness**

To ensure the algorithm correctly computes the number of stones that can be removed, we\'ll use induction:

**Base Case**:
- If there is 1 stone, $|S| = 1$ and $C = 1$. The formula gives $R = 1 - 1 = 0$, which is correct since the stone cannot be removed.

**Induction Hypothesis**:
- Assume the formula $R = |S| - C$ holds for any configuration of $n$ stones.

**Induction Step**:
- Consider the scenario with $n + 1$ stones.
- The new stone either:
  1. **Forms a New Component**:
     - In this case, before the addition, we had $n$ stones with $C$ components.
     - The new stone forms a new component, so the number of components increases to $C + 1$.
     - The removable stones count is now $R = n - C + 1 - (C + 1) = n - C = R(n)$, meaning the stone cannot be removed, and the formula still holds.

  2. **Connects to an Existing Component**:
     - Here, the new stone merges with an existing component, reducing the total number of components by one, i.e., $C - 1$.
     - The formula now is $R(n + 1) = (n + 1) - (C - 1) = R(n) + 1$, which aligns with the ability to remove one more stone.

Thus, the algorithm correctness is upheld by induction, validating that the formula $R = |S| - C$ holds for any number of stones.

**7. Alternative Proof and Algorithm**

Another way to prove this statement and derive a corresponding algorithm is using **spanning trees**:

1. **Construct a Spanning Tree**:
   - For each connected component, construct a spanning tree where each stone is a node, and edges are formed by shared rows or columns.

2. **Postorder Traversal**:
   - Perform a postorder traversal of the spanning tree.
   - In postorder traversal, you process the leaf nodes first. Removing stones in this order ensures that every time you remove a stone, it leaves the remaining stones still connected, except for the last one, which cannot be removed.

This alternative approach also reinforces the claim that in each connected component of size $k$, exactly $k - 1$ stones can be removed.

**8. Complexity Analysis**

- **Time Complexity**: The Union-Find algorithm operates in $O(n * \u03B1(n) + m)$, where $\u03B1(n)$ is the inverse Ackermann function, effectively constant for practical purposes.
- **Space Complexity**: $O(m)$, where $m$ is the range of coordinates, to store the Union-Find structure.

This proof, validates the claim that the maximum number of removable stones is given by $R = |S| - C$. The Union-Find algorithm provides a computationally efficient solution, ensuring correctness and optimality for large inputs.

---
**P.S. The original author of this optimized code is [Fabio breo](https://leetcode.com/u/Fabiobreo/). Thanks to him for this brilliant solution**

_Explanation source: [original post](https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/solutions/5705563/)_

```java
import java.util.*;

public class Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1 {

    public int removeStones(int[][] stones) {
        int n = stones.length;

        // Adjacency list to store graph connections
        List<Integer>[] adjacencyList = new List[n];
        for (int i = 0; i < n; i++) {
            adjacencyList[i] = new ArrayList<>();
        }

        // Build the graph: Connect stones that share the same row or column
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (
                    stones[i][0] == stones[j][0] || stones[i][1] == stones[j][1]
                ) {
                    adjacencyList[i].add(j);
                    adjacencyList[j].add(i);
                }
            }
        }

        int numOfConnectedComponents = 0;
        boolean[] visited = new boolean[n];

        // Traverse all stones using DFS to count connected components
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                depthFirstSearch(adjacencyList, visited, i);
                numOfConnectedComponents++;
            }
        }

        // Maximum stones that can be removed is total stones minus number of connected components
        return n - numOfConnectedComponents;
    }

    // DFS to visit all stones in a connected component
    private void depthFirstSearch(
        List<Integer>[] adjacencyList,
        boolean[] visited,
        int stone
    ) {
        visited[stone] = true;

        for (int neighbor : adjacencyList[stone]) {
            if (!visited[neighbor]) {
                depthFirstSearch(adjacencyList, visited, neighbor);
            }
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2.java`](./Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2.java)

```java
import java.util.*;

public class Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2 {

    public int removeStones(int[][] stones) {
        int n = stones.length;
        UnionFind uf = new UnionFind(n);

        // Populate uf by connecting stones that share the same row or column
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (
                    stones[i][0] == stones[j][0] || stones[i][1] == stones[j][1]
                ) {
                    uf.union(i, j);
                }
            }
        }

        return n - uf.count;
    }

    // Union-Find data structure for tracking connected components
    private class UnionFind {

        int[] parent; // Array to track the parent of each node
        int count; // Number of connected components

        UnionFind(int n) {
            parent = new int[n];
            Arrays.fill(parent, -1); // Initialize all nodes as their own parent
            count = n; // Initially, each stone is its own connected component
        }

        // Find the root of a node with path compression
        int find(int node) {
            if (parent[node] == -1) {
                return node;
            }
            return parent[node] = find(parent[node]);
        }

        // Union two nodes, reducing the number of connected components
        void union(int n1, int n2) {
            int root1 = find(n1);
            int root2 = find(n2);

            if (root1 == root2) {
                return; // If they are already in the same component, do nothing
            }

            // Merge the components and reduce the count of connected components
            count--;
            parent[root1] = root2;
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach3.java`](./Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach3.java)

```java
import java.util.*;

public class Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach3 {

    public int removeStones(int[][] stones) {
        int n = stones.length;
        UnionFind uf = new UnionFind(20002); // Initialize UnionFind with a large enough range to handle coordinates

        // Union stones that share the same row or column
        for (int i = 0; i < n; i++) {
            uf.union(stones[i][0], stones[i][1] + 10001); // Offset y-coordinates to avoid conflict with x-coordinates
        }

        return n - uf.componentCount;
    }

    // Union-Find data structure for tracking connected components
    class UnionFind {

        int[] parent; // Array to track the parent of each node
        int componentCount; // Number of connected components
        Set<Integer> uniqueNodes; // Set to track unique nodes

        UnionFind(int n) {
            parent = new int[n];
            Arrays.fill(parent, -1); // Initialize all nodes as their own parent
            componentCount = 0;
            uniqueNodes = new HashSet<>();
        }

        // Find the root of a node with path compression
        int find(int node) {
            // If node is not marked, increase the component count
            if (!uniqueNodes.contains(node)) {
                componentCount++;
                uniqueNodes.add(node);
            }

            if (parent[node] == -1) {
                return node;
            }
            return parent[node] = find(parent[node]);
        }

        // Union two nodes, reducing the number of connected components
        void union(int node1, int node2) {
            int root1 = find(node1);
            int root2 = find(node2);

            if (root1 == root2) {
                return; // If they are already in the same component, do nothing
            }

            // Merge the components and reduce the component count
            parent[root1] = root2;
            componentCount--;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0947_most_stones_removed_with_same_row_or_column/java/Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1Test.java)
- [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0947_most_stones_removed_with_same_row_or_column/java/Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2Test.java)
- [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0947_most_stones_removed_with_same_row_or_column/java/Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

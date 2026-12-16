<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3559 — Number of Ways to Assign Edge Weights II

### *Trees & Tries · Array, Math, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3559** | 🔴 Hard | Array, Math, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search | [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1.java`](./Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1.java) · [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach2.java`](./Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach2.java) · [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3.java`](./Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from 1 to `n`, rooted at node 1. The tree is represented by a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i`.

Initially, all edges have a weight of 0. You must assign each edge a weight of either **1** or **2**.

The **cost** of a path between any two nodes `u` and `v` is the total weight of all edges in the path connecting them.

You are given a 2D integer array `queries`. For each `queries[i] = [u_i, v_i]`, determine the number of ways to assign weights to edges **in the path** such that the cost of the path between `u_i` and `v_i` is **odd**.

Return an array `answer`, where `answer[i]` is the number of valid assignments for `queries[i]`.

Since the answer may be large, apply **modulo** `10^9 + 7` to each `answer[i]`.

**Note:** For each query, disregard all edges **not** in the path between node `u_i` and `v_i`.

**Example 1:**

![](./images/lc_3559_number_of_ways_to_assign_edge_weights_ii_img1.png)

**Input:** edges = [[1,2]], queries = [[1,1],[1,2]]

**Output:** [0,1]

**Explanation:**

  * Query `[1,1]`: The path from Node 1 to itself consists of no edges, so the cost is 0. Thus, the number of valid assignments is 0.
  * Query `[1,2]`: The path from Node 1 to Node 2 consists of one edge (`1 → 2`). Assigning weight 1 makes the cost odd, while 2 makes it even. Thus, the number of valid assignments is 1.



**Example 2:**

![](./images/lc_3559_number_of_ways_to_assign_edge_weights_ii_img2.png)

**Input:** edges = [[1,2],[1,3],[3,4],[3,5]], queries = [[1,4],[3,4],[2,5]]

**Output:** [2,1,4]

**Explanation:**

  * Query `[1,4]`: The path from Node 1 to Node 4 consists of two edges (`1 → 3` and `3 → 4`). Assigning weights (1,2) or (2,1) results in an odd cost. Thus, the number of valid assignments is 2.
  * Query `[3,4]`: The path from Node 3 to Node 4 consists of one edge (`3 → 4`). Assigning weight 1 makes the cost odd, while 2 makes it even. Thus, the number of valid assignments is 1.
  * Query `[2,5]`: The path from Node 2 to Node 5 consists of three edges (`2 → 1, 1 → 3`, and `3 → 5`). Assigning (1,2,2), (2,1,2), (2,2,1), or (1,1,1) makes the cost odd. Thus, the number of valid assignments is 4.



**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i] == [u_i, v_i]`
  * `1 <= queries.length <= 10^5`
  * `queries[i] == [u_i, v_i]`
  * `1 <= u_i, v_i <= n`
  * `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1.java`](./Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1.java)

```java
import java.util.*;

class LCA {

    private int n;
    private int m;
    private int[] d;
    private List<Integer>[] e;
    private int[][] f;

    public LCA(int[][] edges, int root) {
        n = edges.length + 1;
        m = (int) (Math.log(n) / Math.log(2)) + 1;
        e = new ArrayList[n + 1];
        d = new int[n + 1];
        f = new int[n + 1][m];

        for (int i = 0; i <= n; i++) {
            e[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            e[u].add(v);
            e[v].add(u);
        }

        dfs(root, 0);

        for (int i = 1; i < m; i++) {
            for (int x = 1; x <= n; x++) {
                f[x][i] = f[f[x][i - 1]][i - 1];
            }
        }
    }

    private void dfs(int x, int fa) {
        f[x][0] = fa;
        for (int y : e[x]) {
            if (y == fa) {
                continue;
            }
            d[y] = d[x] + 1;
            dfs(y, x);
        }
    }

    public int lca(int x, int y) {
        if (d[x] > d[y]) {
            int temp = x;
            x = y;
            y = temp;
        }

        for (int i = m - 1; i >= 0; i--) {
            if (d[x] <= d[f[y][i]]) {
                y = f[y][i];
            }
        }

        if (x == y) {
            return x;
        }

        for (int i = m - 1; i >= 0; i--) {
            if (f[y][i] != f[x][i]) {
                x = f[x][i];
                y = f[y][i];
            }
        }

        return f[x][0];
    }

    public int dis(int x, int y) {
        return d[x] + d[y] - d[lca(x, y)] * 2;
    }
}

public class Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1 {

    private static final int MOD = 1000000007;
    private static final int N = 100010;
    private static int[] p2 = new int[N];

    static {
        p2[0] = 1;
        for (int i = 1; i < N; i++) {
            p2[i] = (int) (((long) p2[i - 1] * 2) % MOD);
        }
    }

    public int[] assignEdgeWeights(int[][] edges, int[][] queries) {
        LCA lca = new LCA(edges, 1);
        int m = queries.length;
        int[] res = new int[m];

        for (int i = 0; i < m; i++) {
            int x = queries[i][0];
            int y = queries[i][1];
            if (x != y) {
                res[i] = p2[lca.dis(x, y) - 1];
            }
        }

        return res;
    }
}
```

### 💡 Approach 2: 💡 Master the Entire Thought Process | Math Observation, Distance Formula, LCA & Binary Lifting — [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach2.java`](./Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach2.java)

#### 📝 Explanation

**📝 Phase 1: Understanding the Problem & Why Brute Force Fails**

Before jumping into trees, LCA, or Binary Lifting, let's first understand what the problem is actually asking.

We are given a tree where every edge can be assigned a weight of either:

For every query `(u, v)`, we consider only the edges present on the path between `u` and `v`.

Our goal is to determine:

> How many different assignments of edge weights make the total path cost odd?

---

**Example**

Suppose the path between two nodes contains 3 edges.

Each edge can be assigned:

Therefore the possible assignments are:

A total of:

assignments.

Among these, some produce an odd path cost while others produce an even path cost.

---

**First Brute Force Idea**

For every query:

**Step 1**

Find all edges on the path between `u` and `v`.

**Step 2**

Suppose the path contains `L` edges.

Generate all possible assignments:

because every edge has two choices.

**Step 3**

For every assignment:

* Calculate the path cost.
* Check whether it is odd.
* Count valid assignments.

---

**Time Complexity**

For a path of length `L`:

assignments need to be checked.

Now consider:

A path can contain thousands of edges.

Even for:

we get:

possible assignments.

This is already impossible to process.

---

**So What Do We Really Need?**

Instead of generating all assignments, we should ask:

> Can we directly count the number of valid assignments mathematically?

And this observation completely changes the problem.

In the next phase, we'll derive a simple formula that lets us answer any path of length `L` in O(1) time.

---

---

**💡 Phase 2 -**

**Part 1: Deriving the Mathematical Formula**

In Phase 1, we realized that brute forcing all assignments is impossible.

Now let's forget the tree completely for a moment.

Suppose the path contains:

We only want to know:

> How many assignments of `1` and `2` produce an odd total path cost?

Let's start experimenting with small path lengths and look for a pattern.

---

**🔍 Path Length = 1**

Only one edge exists.

Possible assignments:

Valid assignments:

Answer:

---

**🔍 Path Length = 2**

Possible assignments:

Valid assignments:

Answer:

---

**🔍 Path Length = 3**

Now things get interesting.

To obtain an odd sum:

**Case 1**

All edges are assigned 1.

Only:

---

**Case 2**

Exactly one edge is assigned 1.

Number of ways:

---

Total valid assignments:

Let's verify mathematically.

Using combinations:

Answer:

---

**🔍 Path Length = 4**

To obtain an odd sum:

We need an odd number of edges assigned weight 1.

Possible counts of ones:

---

Number of assignments:

Answer:

---

**🔍 Path Length = 5**

Odd count of ones can be:

Therefore:

Answer:

---

**🔍 Path Length = 6**

Odd count of ones can be:

Therefore:

***$$[
6!\left(\frac{1}{5!\cdot1!}+\frac{1}{3!\cdot3!}+\frac{1}{1!\cdot5!}\right)
]
$$***

Expanding:

Answer:

---

---

**🎯 Pattern Discovered**

This strongly suggests:

---

**✅ Mathematical Proof**

For a path containing `L` edges:

Total assignments:

Each assignment can be represented by choosing which edges receive weight `1`.

An assignment produces an odd sum iff the number of edges assigned weight `1` is odd.

Therefore:

A well-known combinatorial identity states:

In other words:

> Among all `2^L` assignments, exactly half produce an odd sum and half produce an even sum.

Hence:

---

**🎉 Final Result**

If the path between `u` and `v` contains:

then:

So the original problem is now reduced to:

> Find the length of the path between two nodes efficiently.
---
**Now**

We will use the same tree throughout the explanation.

**💡 Part 2 : Finding the Path Length Efficiently**

In Part 1, we proved that if the path between two nodes contains:

then the number of valid assignments is:

So the original problem is no longer about assigning weights.

It has now been reduced to a much simpler question:

> How can we find the number of edges present between two nodes efficiently?

---

**Let's Take An Example**

We will use the same tree throughout the explanation.

Suppose:

The actual path is:

Number of edges:

Therefore:

Correct.

---

**The Problem With Finding The Entire Path**

One approach could be:

But if we do this for every query:

the solution becomes too slow.

We need a direct formula for calculating the path length.

---

**🎯 Key Observation**

If we know:

then the distance between two nodes can be calculated using:

This formula directly gives us the number of edges between the two nodes.

No path traversal required.

---

**🤔 Why Does This Formula Work?**

Again consider:

From our DFS:

And from Binary Lifting:

whose depth is:

---

**Visualizing The Path**

Now think carefully.

When we write:

it means:

Similarly:

means:

Adding them gives:

But there is a problem.

---

**What Got Counted Twice?**

The path:

belongs to both:

and

So while adding:

we counted the common part twice.

That common part ends at:

whose depth is:

Therefore we remove it twice:

Hence:

Exactly the number of edges present on the path.

---

**Connecting This To Code**

This is exactly what our function does:

Once we obtain the LCA, calculating the path length becomes an O(1) operation.

---

**One Final Missing Piece**

Now our problem has been reduced again:

So the only challenging part left is:

For that, we use:

which finds the Lowest Common Ancestor in:

time per query.

Since the complete Binary Lifting explanation is quite large, I have explained it separately from absolute scratch (with depth array, parent array, ancestor table, binary jumps, intuition, dry runs, and complexity analysis).

**📖 Detailed Binary Lifting Guide**

👉 **💯 Master Binary Lifting & LCA From Scratch | Brute Force → O(log N) Optimization with Detailed Examples**

https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-ii/solutions/8328738/master-binary-lifting-lca-from-scratch-b-jt02/

After understanding that post, the remaining code becomes very straightforward.

---

**🎯 Final Solution Flow**

Now let's move to the code walkthrough and see how each part is implemented.

---
**🚀 Code Walkthrough**

Now that we have derived:

the entire solution boils down to finding the distance between two nodes efficiently.

Let's see how the code achieves that.

---

**Phase 1 : Precompute Powers of 2**

Since we already proved:

for every possible path length, we precompute:

once in advance.

This allows every query to obtain:

in O(1) time.

---

**Phase 2 : Build The Tree**

The given edges are converted into an adjacency list.

This allows us to perform DFS efficiently.

---

**Phase 3 : DFS For Depth & Parent**

During DFS we compute:

and

using:

These arrays become the foundation for Binary Lifting.

---

**Phase 4 : Build Binary Lifting Table**

Here we construct:

where:

This preprocessing takes:

and allows future LCA queries in:

time.

---

**Phase 5 : Find LCA(u, v)**

The LCA function performs two steps:

**Step 1**

Bring both nodes to the same depth.

**Step 2**

Move both upward using the largest possible binary jumps until they are just below the LCA.

Finally:

returns the Lowest Common Ancestor.

---

**Phase 6 : Compute Path Length**

Once LCA is known:

implemented as:

This directly gives the number of edges on the path.

---

**Phase 7 : Calculate Final Answer**

For every query:

and since we already proved:

we simply return:

in O(1) time.

---

**🎯 Final Complexity**

**⏱️ Time Complexity**

| Operation                              | Complexity           |
| -------------------------------------- | -------------------- |
| DFS Traversal                          | O(N)                 |
| Build Ancestor Table                   | O(N log N)           |
| Single Query (LCA + Distance + Answer) | O(log N)             |
| Q Queries                              | O(Q log N)           |
| **Overall Time Complexity**            | **O((N + Q) log N)** |

---

**📦 Space Complexity**

| Data Structure               | Complexity     |
| ---------------------------- | -------------- |
| Adjacency List               | O(N)           |
| Depth Array                  | O(N)           |
| Parent Array                 | O(N)           |
| Visited Array                | O(N)           |
| Binary Lifting Table         | O(N log N)     |
| **Overall Space Complexity** | **O(N log N)** |

> Here, **N = number of nodes** and **Q = number of queries**.
---

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-ii/solutions/8328758/)_

```java
import java.util.*;

public class Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach2 {
    static int[] binaryExponent;
    static final long mod = 1000000007l;

    static {
        binaryExponent = new int[100001];
        long pro = 1l;
        for (int i = 1; i < binaryExponent.length; i++) {
            binaryExponent[i] = (int) (pro);
            pro = (pro * 2l) % mod;
        }
    }
    
    int[][] ancestors;
    int[] ans, parent;
    int[] depth;
    boolean[] visited;

    private void buildAncestors(int[] parent, int numNodes) {
        ancestors = new int[(int) (Math.log(numNodes) / Math.log(2)) + 1][numNodes + 1];
        int n = ancestors.length, m = ancestors[0].length;
        for (int i = 0; i < m; i++) {
            ancestors[0][i] = parent[i];
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                ancestors[i][j] = ancestors[i - 1][ancestors[i - 1][j]];
            }
        }
    }

    public int[] assignEdgeWeights(int[][] edges, int[][] queries) {
        int n = edges.length, q = queries.length;
        ans = new int[q];
        parent = new int[n + 2];
        visited = new boolean[n + 2];
        depth = new int[n + 2];

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n + 1; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }

        parent[1] = 1;

        dfs(1, adj, 0);
        buildAncestors(parent, n + 1);
        
        for (int i = 0; i < q; i++) {
            ans[i] = binaryExponent[getPathCount(queries[i][0], queries[i][1])];
        }
        return ans;
    }

    private int getPathCount(int u, int v) {
        int depthU = depth[u], depthV = depth[v], lca = -1;

        if (depthU > depthV) lca = LCA(u, v);
        else lca = LCA(v, u);
    
        return depth[u] + depth[v] - 2 * depth[lca];
    }

    private int LCA(int u, int v) {
        int depthU = depth[u];
        int depthV = depth[v];

        int diff = depthU - depthV;
        int mask = 1, idx = 0;

        while (mask <= diff) {
            if ((mask & diff) > 0) {
                u = ancestors[idx][u];
            }

            mask <<= 1;
            idx++;
        }

        if (u == v) return u;

        int maxJumps = ancestors.length - 1;

        while (maxJumps >= 0) {
            if (ancestors[maxJumps][u] != ancestors[maxJumps][v]) {
                u = ancestors[maxJumps][u];
                v = ancestors[maxJumps][v];
            }
            maxJumps--;
        }

        int lca = ancestors[0][u];
        return lca;
    }

    private void dfs(int node, List<List<Integer>> adj, int depthValue) {
        visited[node] = true;
        depth[node] = depthValue;
        List<Integer> children = adj.get(node);

        for (int v : children) {
            if (visited[v]) continue;
            parent[v] = node;
            dfs(v, adj, depthValue + 1);
        }
    }

}
```

### 💡 Approach 3: 💯 Master Binary Lifting & LCA From Scratch | Brute Force → O(log N) Optimization with Detailed ex — [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3.java`](./Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3.java)

#### 📝 Explanation

**Section 1 : Why Do We Need LCA?**

Before learning Binary Lifting, let's first understand the problem we are trying to solve.

We will use the same tree throughout the explanation.

---

**Phase 1 : Brute Force Approach**

Suppose we want:

One simple idea is:

Move both nodes towards the root and find the first common node.

Path of 14:

Path of 11:

First common node:

Therefore:

---
- *Graphically*

**Complexity**

Worst case:

For a skew tree:

per query.

If:

then:

which is impossible.

So we need something faster.

---

**Phase 2 : Understanding Depth**

Before moving further, let's define one important term.

**What is Depth?**

Depth of a node = Number of edges from root.

Examples:

---

**🤔 Why Do We Need Depth?**

Let's again use our example:

From our tree:

Visualize the paths to root:

Notice something important.

Node `14` is currently **2 levels deeper** than node `11`.

---

**What Happens If We Directly Compare Parents?**

Let's try it.

Move both one step up:

Again:

Again:

Again:

Again:

Now they become equal.

So according to this process:

❌ Wrong Answer

Actual LCA is:

---

**Why Did This Happen?**

Because node `14` started much deeper than node `11`.

While moving both upward together:

node `14` actually reached the LCA.

But at that moment:

had not yet reached the same position in the comparison process.

So we completely skipped the correct answer.

---

**The Real Problem**

We are comparing:

with

which is unfair.

It's like comparing two people standing on different floors of a building.

If both start climbing down together, they are not aligned.

First they must stand on the same floor.

Only then can we compare their movements correctly.

---

**So What Should We Do?**

First move the deeper node upward.

Now:

Both nodes are at the same depth.

Current comparison:

Now when we move them upward together:

and then:

Both reach:

at exactly the same time.

✅ Correct LCA found.

---

**Key Idea**

Before finding LCA:

Because:

> 💡 **Once both nodes are at the same level, we can safely move them upward together and the first point where their paths meet will be the Lowest Common Ancestor.**

---
---

**Phase 3 : Understanding Parent Array**

During DFS:

we store the immediate parent of every node.

Examples:

Think of:

as:

For example:

So:

---

**Section 2 : Binary Lifting**

Now comes the real optimization.

---

**Phase 4 : Why Sequential Jump Is Slow?**

Suppose:

We want to move:

Normal way:

Total:

For large trees:

Again too slow.

---

**Phase 5 : Binary Jump Idea**

Instead of storing only:

why not store:

Just like binary representation.

Example:

Move:

Binary:

Instead of:

we do:

Only:

needed.

---

**Phase 6 : Building Ancestor Table**

This is the heart of Binary Lifting.

---

**Row 0**

Store:

Therefore:

Examples:

---

**Row 1**

Store:

Example:

For node:

Two jumps:

Therefore:

---

**Row 2**

Store:

For node:

Four jumps:

Therefore:

---

**🤔 How Do We Fill The Next Row?**

We already know:

Example:

because:

is exactly 1 jump.

---

Now suppose I ask:

We could manually do:

Answer:

But can we calculate it using information already stored in Row 0?

Yes.

---

**Think Like This**

We already know:

And we also know:

Therefore:

or:

---

This is exactly what the code does.

Substituting values:

Done ✅

---

**Let's Go One More Level**

Now suppose I ask:

Manually:

Answer:

---

But notice something.

We already know:

and

Therefore:

or:

---

Which becomes:

Substituting values:

Done ✅

---

**Now The Pattern Becomes Obvious**

Suppose:

To calculate:

we simply do:

Similarly:

---

**General Formula**

Now the scary line becomes very natural:

Meaning:

---

**🎯 Final Intuition**

Think of it exactly like exponentiation:

We're building larger jumps by combining two smaller jumps that we have already calculated.

That's why:

fills the entire Binary Lifting table in:

time.

---
// build ancestors fn

**Actual table for node 15** :

| Row | Meaning         | Value |
| --- | --------------- | ----- |
| 0   | 1 jump ancestor | 14    |
| 1   | 2 jump ancestor | 12    |
| 2   | 4 jump ancestor | 6     |
| 3   | 8 jump ancestor | 1     |

---
---
**Phase 7 : Why Only O(N log N) Space?**

A bad idea would be:

Space:

Impossible.

---

Binary Lifting stores only:

How many powers of two are there?

Therefore:

Total space:

---

**🚀 Phase 8 : Finding LCA in O(log N)**

Now we finally have everything ready:

✅ Depth Array

✅ Parent Array

✅ Binary Lifting Table

Let's use them to find:

using our tree.

---

**Step 1 : Bring Both Nodes To The Same Depth**

From our DFS:

Clearly:

Difference:

---

**Why Move The Deeper Node First?**

As discussed in the Depth section, comparing nodes at different levels may cause us to skip the actual LCA.

Therefore, before comparing ancestors, we first move the deeper node upward until both nodes are at the same depth.

---

**Using Binary Lifting**

Difference:

Binary:

Meaning:

So instead of:

doing two single separate jumps manually,

we directly use:

because:

Result:

Now:

and both have:

Perfect ✅

---

---

**🚀 Optimized way of Bringing the Deeper Node to the Same Depth**

Suppose:

Then:

Meaning node `14` is **13 levels deeper** and must be moved up by exactly 13 levels.

A brute force approach would perform:

which takes **O(13)** jumps.

Instead, Binary Lifting uses the binary representation of the difference:

So rather than taking 13 individual jumps, we can take:

directly from our ancestor table.

---

**How Does The Code Do This?**

Here:

`mask` is used to check whether that power of 2 exists in the binary representation of `diff`.

For:

the set bits correspond to:

Therefore we perform:

and move up exactly:

---

**🎯 Key Idea**

The loop simply says:

This allows us to move a node up in:

instead of:

🔥 That's the first place where Binary Lifting gives us its speedup.

//taking node (u) to same level as of node (v).

---

**Step 2 : Move Both Nodes Up Together**

Current situation:

---

**First Thought**

A beginner might think:

Example:

Again:

Answer:

Correct.

But this still takes:

in the worst case.

We want:

---

**The Binary Lifting Trick**

Instead of checking:

first,

we try the largest possible jump.

Why?

Because larger jumps reduce the search space much faster.

Exactly the same idea as Binary Search.

---

**Important Rule**

We only jump if:

Why?

Because if they become equal,

it means we have already reached or crossed the LCA.

And we never want to cross the LCA.

---

**Let's Apply It**

After equalizing depths, we have:

Now both nodes are at the same level.

Our goal is simple:

---

**Why Do We Compare Largest Jumps First?**

Suppose we blindly start taking 1-step jumps:

Then:

This works, but in a large tree it may require many jumps.

Instead, Binary Lifting tries the largest possible jump first, exactly like Binary Search tries the middle element first.

---

**Important Observation**

We only jump when:

Why?

Because if they become equal, it means both nodes would reach the same ancestor, and that ancestor could already be the LCA (or above it).

In other words:

So we stop before that happens.

---

**What Happens In Our Example?**

Starting from:

After checking possible jumps, we eventually reach:

Now observe:

Interesting! 👀

Both nodes have the same parent.

This tells us that:

are standing immediately below the LCA.

---

**Final Step**

Once two nodes are directly below the LCA, finding the answer is easy.

Their common parent is:

Therefore:

✅ Answer Found

---

Once both nodes are just below the LCA, their common parent automatically becomes the answer.

This small idea is what allows us to find the LCA in:

instead of:

---

**🎯 Key Intuition**

Binary Lifting never tries to directly find the LCA.

Instead:

This is why we can find LCA in:

instead of:

---

**🎯 Final Complexity**

| Operation | Complexity |
|------------|------------|
| DFS (Depth + Parent) | O(N) |
| Build Ancestor Table | O(N log N) |
| One LCA Query | O(log N) |
| Space Complexity | O(N log N) |

Where N is the number of nodes in the tree.

---

**Imp. -> Code walkthrough to find LCA only in (logn) TC not lc 3559 soln.**

---

---

**📌 Looking For The Complete Solution?**

This post was focused only on:

I intentionally kept the discussion centered around Binary Lifting so that the core intuition remains easy to understand.

However, if you're solving the actual problem and want to understand the **entire thought process from scratch**, including:

then make sure to check out the complete solution here:

**🚀 Complete Detailed Solution**

👉 **Master The Entire Thought Process | Math + Binary Lifting + LCA + Code Walkthrough**

[https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-ii/solutions/8328758/master-the-entire-thought-process-math-o-bgcg/](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-ii/solutions/8328758/master-the-entire-thought-process-math-o-bgcg/)

---

❤️ If this post helped you understand Binary Lifting a little better, I'd love to hear your thoughts.

Your support motivates me to create more beginner-friendly deep dives like this.

**Happy Coding! 🚀**

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-ii/solutions/8328738/)_

```java
import java.util.*;

public class Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3 {

    int[][] ancestors;
    int[] parent;
    int[] depth;
    boolean[] visited;

    public int lowestCommonAncestor(int n, int[][] edges, int u, int v) {

        parent = new int[n + 1];
        depth = new int[n + 1];
        visited = new boolean[n + 1];

        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i <= n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int a = edge[0];
            int b = edge[1];

            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        parent[1] = 1;

        dfs(1, adj, 0);

        buildAncestors(parent, n);

        if(depth[u] > depth[v]){
            return LCA(u, v);
        }

        return LCA(v, u);
    }

    private void buildAncestors(int[] parent, int numNodes) {

        ancestors =
            new int[(int)(Math.log(numNodes) / Math.log(2)) + 1][numNodes + 1];

        int rows = ancestors.length;
        int cols = ancestors[0].length;

        for(int i = 0; i < cols; i++){
            ancestors[0][i] = parent[i];
        }

        for(int i = 1; i < rows; i++){
            for(int j = 1; j < cols; j++){
                ancestors[i][j] = ancestors[i - 1][ancestors[i - 1][j]];
            }
        }
    }

    private int LCA(int u, int v) {

        int diff = depth[u] - depth[v];

        int mask = 1;
        int idx = 0;

        while(mask <= diff){

            if((mask & diff) != 0){
                u = ancestors[idx][u];
            }

            mask <<= 1;
            idx++;
        }

        if(u == v){
            return u;
        }

        int maxJump = ancestors.length - 1;

        while(maxJump >= 0){

            if(ancestors[maxJump][u]
                != ancestors[maxJump][v]){

                u = ancestors[maxJump][u];
                v = ancestors[maxJump][v];
            }

            maxJump--;
        }

        return ancestors[0][u];
    }

    private void dfs(int node, List<List<Integer>> adj, int depthValue){

        visited[node] = true;
        depth[node] = depthValue;

        for(int child : adj.get(node)){
            if(visited[child]) continue;
            parent[child] = node;
            dfs(child, adj, depthValue + 1);
        }
    }

    public static void main(String[] args) {

        int[][] edges = {{1,2},{1,3},{2,4},{2,5},{4,8},{5,9},{3,6},{6,10},{10,12},{12,14},{14,15},{10,13},{3,7},
            {7,11}
        };

        Solution obj = new Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3();

        System.out.println(
            obj.lowestCommonAncestor(15,edges,14,11)
        );

        // Output : 3
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3559_number_of_ways_to_assign_edge_weights_ii/java/Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1Test.java)
- [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3559_number_of_ways_to_assign_edge_weights_ii/java/Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach2Test.java)
- [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3559_number_of_ways_to_assign_edge_weights_ii/java/Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

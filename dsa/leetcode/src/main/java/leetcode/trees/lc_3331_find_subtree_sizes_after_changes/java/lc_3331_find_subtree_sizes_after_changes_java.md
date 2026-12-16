<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3331 — Find Subtree Sizes After Changes

### *Trees & Tries · Array, Hash Table, String, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3331** | 🟡 Medium | Array, Hash Table, String, Tree, Depth-First Search | [`Solution3331_FindSubtreeSizesAfterChanges_Approach1.java`](./Solution3331_FindSubtreeSizesAfterChanges_Approach1.java) · [`Solution3331_FindSubtreeSizesAfterChanges_Approach2.java`](./Solution3331_FindSubtreeSizesAfterChanges_Approach2.java) · [`Solution3331_FindSubtreeSizesAfterChanges_Approach3.java`](./Solution3331_FindSubtreeSizesAfterChanges_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-subtree-sizes-after-changes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a tree rooted at node 0 that consists of `n` nodes numbered from `0` to `n - 1`. The tree is represented by an array `parent` of size `n`, where `parent[i]` is the parent of node `i`. Since node 0 is the root, `parent[0] == -1`.

You are also given a string `s` of length `n`, where `s[i]` is the character assigned to node `i`.

We make the following changes on the tree **one** time **simultaneously** for all nodes `x` from `1` to `n - 1`:

  * Find the **closest** node `y` to node `x` such that `y` is an ancestor of `x`, and `s[x] == s[y]`.
  * If node `y` does not exist, do nothing.
  * Otherwise, **remove** the edge between `x` and its current parent and make node `y` the new parent of `x` by adding an edge between them.



Return an array `answer` of size `n` where `answer[i]` is the **size** of the subtree rooted at node `i` in the **final** tree.

**Example 1:**

**Input:** parent = [-1,0,0,1,1,1], s = "abaabc"

**Output:** [6,3,1,1,1,1]

**Explanation:**

![](./images/lc_3331_find_subtree_sizes_after_changes_img1.png)

The parent of node 3 will change from node 1 to node 0.

**Example 2:**

**Input:** parent = [-1,0,4,0,1], s = "abbba"

**Output:** [5,2,1,1,1]

**Explanation:**

![](./images/lc_3331_find_subtree_sizes_after_changes_img2.png)

The following changes will happen at the same time:

  * The parent of node 4 will change from node 1 to node 0.
  * The parent of node 2 will change from node 4 to node 1.



**Constraints:**

  * `n == parent.length == s.length`
  * `1 <= n <= 10^5`
  * `0 <= parent[i] <= n - 1` for all `i >= 1`.
  * `parent[0] == -1`
  * `parent` represents a valid tree.
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ New Parents Are Old Ancestors | One DFS | Beats 100% — [`Solution3331_FindSubtreeSizesAfterChanges_Approach1.java`](./Solution3331_FindSubtreeSizesAfterChanges_Approach1.java)

#### 📝 Explanation

**New parents are old ancestors.**
Every node moves up to its closest ancestor with the same letter, or stays where it is. Either way its new subtree lies inside its old one, so one walk down the original tree can do everything. Example 2, :

**The closest ancestor with each letter.**
On the way down, keep the deepest node of each letter on the current path. A node's new parent is the one stored for its letter when it arrives. The node then takes that place for its own subtree and gives it back when it leaves:

**Count on the way back.**
When a node finishes, its subtree is complete, and its new parent is an ancestor still on the path, still collecting. So its size goes straight there:

**Complexity**

**Time** $$O(n)$$: every node is entered and left once.
**Space** $$O(n)$$ for the children lists and the recursion.

**2 Arrays Instead of n Lists | Beats 100%**

The DFS stays exactly as it is. Only the way children are stored changes.

**n lists cost n allocations.**
The  lists are one small list per node, each allocated separately and all alive until the end. That's n allocations scattered across memory, and in a language with a garbage collector, n more objects for it to track. Two int arrays are just two allocations of plain numbers, side by side.

**Children as two int arrays.**
Each node points to its first child, and each child to its next sibling. Filling them from the last node down keeps every node's children in increasing order:

The loop over children follows the links:

_Explanation source: [original post](https://leetcode.com/problems/find-subtree-sizes-after-changes/solutions/8619435/)_

```java
import java.util.*;

public class Solution3331_FindSubtreeSizesAfterChanges_Approach1 {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        List<List<Integer>> children = new ArrayList<>();
        for (int x = 0; x < n; x++)
            children.add(new ArrayList<>());
        for (int x = 1; x < n; x++)
            children.get(parent[x]).add(x);
        int[] size = new int[n], above = new int[n], last = new int[26];  // last[c]: the deepest node with letter c on the path from the root
        Arrays.fill(size, 1);
        Arrays.fill(last, -1);
        Deque<Integer> stack = new ArrayDeque<>(List.of(0));  // x enters x, ~x leaves it: no recursion, so no stack overflow on a deep tree
        while (!stack.isEmpty()) {
            int x = stack.pop();
            if (x >= 0) {
                int c = s.charAt(x) - 'a';
                above[x] = last[c];  // the closest ancestor with the same letter, or -1
                last[c] = x;
                stack.push(~x);  // leave x after all its children
                for (int child : children.get(x))
                    stack.push(child);
            } else {
                x = ~x;
                last[s.charAt(x) - 'a'] = above[x];
                if (x > 0)  // the root has no parent
                    size[above[x] >= 0 ? above[x] : parent[x]] += size[x];
            }
        }
        return size;
    }
}
```

### 💡 Approach 2: ✅ Efficient Solution → ⏳ O(n) | DFS + Ancestor Tracking — [`Solution3331_FindSubtreeSizesAfterChanges_Approach2.java`](./Solution3331_FindSubtreeSizesAfterChanges_Approach2.java)

#### 📝 Explanation

**Idea**

Use **DFS + Last Seen Character** to find the nearest matching ancestor in **O(1)**.

- Track the nearest ancestor of each character using `last[26]`.
- Update each node's parent during DFS.
- Restore previous values while backtracking.
- Rebuild the modified tree and calculate subtree sizes using postorder DFS.

> **Ancestor Tracking + DFS + Postorder = Efficient solution.**

---

**Solution**

**Approach**

**Step 1: Build Original Tree**

Create an adjacency list using the given parent array.

**Step 2: Track Ancestors**

Maintain `last[26]` to store the nearest ancestor for each character.

**Step 3: Update Parents**

If a matching ancestor exists, update the current node's parent.

**Step 4: Backtrack**

Restore the previous `last[c]` value after processing children to maintain the correct DFS path.

**Step 5: Build Modified Tree**

Rebuild the adjacency list using the updated parent array.

**Step 6: Calculate Subtree Sizes**

Use postorder DFS. Initialize each node's size to 1 and add the subtree sizes of its children.

**Complexity**

- **Time Complexity:** `(O(n))`
- **Space Complexity:** `(O(n))`

Here, (`n`) is the number of nodes. Each node is visited twice.

**Key Insight**

> `last[26]` finds the nearest matching ancestor in O(1). Restoring its previous value during backtracking ensures that different DFS branches do not interfere with each other.

**⬆️ Upvote if it helps ⬆️**

**💬 Feedback**

- Suggestions or better optimization ideas are always welcome.
- Feel free to ask if anything is unclear.

**👉 [Follow me](https://leetcode.com/u/BijoySingh7) for more clean and structured problem-solving approaches.**

_Explanation source: [original post](https://leetcode.com/problems/find-subtree-sizes-after-changes/solutions/8619453/)_

```java
import java.util.*;

public class Solution3331_FindSubtreeSizesAfterChanges_Approach2 {
    int[] ans;

    void dfs(int u, List<Integer>[] adj, String s,
             int[] p, int[] last) {
        int c = s.charAt(u) - 'a', old = last[c];

        if (u > 0 && old != -1) p[u] = old;
        last[c] = u;

        for (int v : adj[u])
            dfs(v, adj, s, p, last);

        last[c] = old;
    }

    int calc(int u, List<Integer>[] tree) {
        ans[u] = 1;
        for (int v : tree[u])
            ans[u] += calc(v, tree);
        return ans[u];
    }

    public int[] findSubtreeSizes(int[] p, String s) {
        int n = p.length;
        List<Integer>[] adj = new ArrayList[n];
        List<Integer>[] tree = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
            tree[i] = new ArrayList<>();
        }

        for (int i = 1; i < n; i++)
            adj[p[i]].add(i);

        int[] last = new int[26];
        Arrays.fill(last, -1);
        dfs(0, adj, s, p, last);

        for (int i = 1; i < n; i++)
            tree[p[i]].add(i);

        ans = new int[n];
        calc(0, tree);
        return ans;
    }
}
```

### 💡 Approach 3: 31 ms 💯 | Beats 100% ✅ | Iterative DFS + Last-Ancestor Array 🔥 | Java, C++, Python, JS — [`Solution3331_FindSubtreeSizesAfterChanges_Approach3.java`](./Solution3331_FindSubtreeSizesAfterChanges_Approach3.java)

#### 📝 Explanation

**Intuition**

Every node needs its nearest ancestor with the same letter. If we walk down the original tree and remember, for each of the 26 letters, the closest ancestor currently on the path, that ancestor is available instantly at every node. A node's new parent is always one of its original ancestors, so in a DFS preorder it appears before the node. Reading that preorder backwards therefore finalises every subtree size before it is added to its new parent.

**Approach**

**Technique:** Iterative DFS with a per-letter "last ancestor" array, followed by a reverse-preorder accumulation of subtree sizes.

- Build child lists from `parent` using `head` and `nxt` arrays. Inserting from `n-1` down to `1` makes children visit in increasing index order.
- Run an iterative DFS from node `0`, because `n` can be $10^5$ and recursion can overflow the stack.
- Keep `last[26]`, where `last[c]` is the nearest ancestor on the current path with letter `c`, or `-1`.
- On entering node `v`, set `prev[v] = last[s[v]]`, then `last[s[v]] = v`, and append `v` to `order`.
- On leaving `u`, restore `last[s[u]] = prev[u]`.
- The new parent of `x` is `prev[x]` if it is not `-1`, otherwise `parent[x]`.
- Start with `ans[i] = 1`. For `k = n-1 .. 1`, take `x = order[k]` and add `ans[x]` to `ans[newParent(x)]`.
- This is valid because every new-tree descendant of `x` is also an original descendant, so it comes later in `order` and is processed before `x`.
- Edge case: for `n = 1` the loops do nothing and the answer is `[1]`.

**Example Dry Run**

**Input:** `parent = [-1,0,0,1,1,1]`, `s = "abaabc"`
**Output:** `[6,3,1,1,1,1]`

Initial state:

| Item | Value |
|---|---|
| Children lists | $0 \to \{1,2\}$, $1 \to \{3,4,5\}$ |
| `ans` | `[1,1,1,1,1,1]` |
| `last` (all letters) | `-1` |

Step 1: DFS preorder, which is `order = [0,1,3,4,5,2]`.

| Step | Node | Letter | `prev` (nearest same-letter ancestor) | New parent |
|---|---|---|---|---|
| 1 | 0 | a | -1 | root |
| 2 | 1 | b | -1 | 0 (original) |
| 3 | 3 | a | 0 | 0 |
| 4 | 4 | b | 1 | 1 |
| 5 | 5 | c | -1 | 1 (original) |
| 6 | 2 | a | 0 | 0 |

Step 2: reverse accumulation.

| `k` | `x` | New parent `p` | Update | `ans` after |
|---|---|---|---|---|
| 5 | 2 | 0 | $ans[0] = 1 + 1$ | `[2,1,1,1,1,1]` |
| 4 | 5 | 1 | $ans[1] = 1 + 1$ | `[2,2,1,1,1,1]` |
| 3 | 4 | 1 | $ans[1] = 2 + 1$ | `[2,3,1,1,1,1]` |
| 2 | 3 | 0 | $ans[0] = 2 + 1$ | `[3,3,1,1,1,1]` |
| 1 | 1 | 0 | $ans[0] = 3 + 3$ | `[6,3,1,1,1,1]` |

Final answer:

| Result | Matches expected |
|---|---|
| `[6,3,1,1,1,1]` | Yes |

**Complexity**

- Time complexity:

  $$O(n)$$

- Space complexity:

  $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/find-subtree-sizes-after-changes/solutions/8619494/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution3331_FindSubtreeSizesAfterChanges_Approach3 {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        int[] head = new int[n];
        int[] nxt = new int[n];
        int[] prev = new int[n];
        int[] order = new int[n];
        int[] stack = new int[n];
        int[] ans = new int[n];
        int[] last = new int[26];
        Arrays.fill(head, -1);
        Arrays.fill(nxt, -1);
        Arrays.fill(last, -1);

        for (int i = n - 1; i >= 1; i--) {
            nxt[i] = head[parent[i]];
            head[parent[i]] = i;
        }

        char[] c = s.toCharArray();
        int cnt = 0, top = 0;
        stack[top++] = 0;
        prev[0] = -1;
        last[c[0] - 'a'] = 0;
        order[cnt++] = 0;

        while (top > 0) {
            int u = stack[top - 1];
            int v = head[u];
            if (v != -1) {
                head[u] = nxt[v];
                int ch = c[v] - 'a';
                prev[v] = last[ch];
                last[ch] = v;
                order[cnt++] = v;
                stack[top++] = v;
            } else {
                last[c[u] - 'a'] = prev[u];
                top--;
            }
        }

        Arrays.fill(ans, 1);
        for (int k = n - 1; k >= 1; k--) {
            int x = order[k];
            int p = prev[x] != -1 ? prev[x] : parent[x];
            ans[p] += ans[x];
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3331_FindSubtreeSizesAfterChanges_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3331_find_subtree_sizes_after_changes/java/Solution3331_FindSubtreeSizesAfterChanges_Approach1Test.java)
- [`Solution3331_FindSubtreeSizesAfterChanges_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3331_find_subtree_sizes_after_changes/java/Solution3331_FindSubtreeSizesAfterChanges_Approach2Test.java)
- [`Solution3331_FindSubtreeSizesAfterChanges_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3331_find_subtree_sizes_after_changes/java/Solution3331_FindSubtreeSizesAfterChanges_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

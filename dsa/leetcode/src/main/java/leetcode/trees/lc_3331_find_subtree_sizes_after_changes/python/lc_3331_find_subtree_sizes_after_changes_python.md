[← Back to Trees & Tries](../../README.md)

# 🧩 #3331 — Find Subtree Sizes After Changes (Python)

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

![](../java/images/lc_3331_find_subtree_sizes_after_changes_img1.png)

The parent of node 3 will change from node 1 to node 0.

**Example 2:**

**Input:** parent = [-1,0,4,0,1], s = "abbba"

**Output:** [5,2,1,1,1]

**Explanation:**

![](../java/images/lc_3331_find_subtree_sizes_after_changes_img2.png)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3331_FindSubtreeSizesAfterChanges_Approach1_test.py`](../../../../../../test/python/trees/lc_3331_find_subtree_sizes_after_changes/Solution3331_FindSubtreeSizesAfterChanges_Approach1_test.py) · [`Solution3331_FindSubtreeSizesAfterChanges_Approach2_test.py`](../../../../../../test/python/trees/lc_3331_find_subtree_sizes_after_changes/Solution3331_FindSubtreeSizesAfterChanges_Approach2_test.py) · [`Solution3331_FindSubtreeSizesAfterChanges_Approach3_test.py`](../../../../../../test/python/trees/lc_3331_find_subtree_sizes_after_changes/Solution3331_FindSubtreeSizesAfterChanges_Approach3_test.py)

### 🐍 Python 1: ✅ New Parents Are Old Ancestors | One DFS | Beats 100% — [`Solution3331_FindSubtreeSizesAfterChanges_Approach1.py`](./Solution3331_FindSubtreeSizesAfterChanges_Approach1.py)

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

```python
class Solution3331_FindSubtreeSizesAfterChanges_Approach1:
    def findSubtreeSizes(self, parent: list[int], s: str) -> list[int]:
        children = [[] for _ in s]
        for x in range(1, len(s)):
            children[parent[x]].append(x)
        size, last = [1] * len(s), {}  # last[c]: the deepest node with letter c on the path from the root

        def dfs(x: int) -> None:
            c = s[x]
            above = last.get(c, -1)  # the closest ancestor with the same letter, or -1
            last[c] = x
            for child in children[x]:
                dfs(child)
            last[c] = above
            if x:  # the root has no parent
                size[above if above >= 0 else parent[x]] += size[x]

        dfs(0)
        return size
```

### 🐍 Python 2: God is Great 531 — [`Solution3331_FindSubtreeSizesAfterChanges_Approach2.py`](./Solution3331_FindSubtreeSizesAfterChanges_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-subtree-sizes-after-changes/solutions/8619516/)_

```python
class Solution3331_FindSubtreeSizesAfterChanges_Approach2:
    def findSubtreeSizes(self, parent: List[int], s: str) -> List[int]:

        def dfs(i: int)-> None:

            ch = s[i]

            if ch in ancestor: prev = ancestor[ch]
            else: prev = None

            ancestor[ch] = i

            for node in graph[i]:
                dfs(node)
                ans[parent[node]]+= ans[node]

            ancestor[ch] = prev
            if prev is None: return
            parent[i] = prev

            return 


        ans = [1] * len(s)
        graph, ancestor = defaultdict(list), defaultdict(int)

        for node, par in enumerate(parent):
            graph[par].append(node)

        dfs(0)

        return ans
```

### 🐍 Python 3: ✅ Efficient Solution → ⏳ O(n) | DFS + Ancestor Tracking — [`Solution3331_FindSubtreeSizesAfterChanges_Approach3.py`](./Solution3331_FindSubtreeSizesAfterChanges_Approach3.py)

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

```python
class Solution3331_FindSubtreeSizesAfterChanges_Approach3:
    def findSubtreeSizes(self, p: List[int], s: str) -> List[int]:
        n = len(p)
        adj = [[] for _ in range(n)]
        tree = [[] for _ in range(n)]
        ans = [0] * n
        last = [-1] * 26

        for i in range(1, n):
            adj[p[i]].append(i)

        def dfs(u):
            c = ord(s[u]) - ord('a')
            old = last[c]

            if u and old != -1:
                p[u] = old
            last[c] = u

            for v in adj[u]:
                dfs(v)

            last[c] = old

        def calc(u):
            ans[u] = 1
            for v in tree[u]:
                ans[u] += calc(v)
            return ans[u]

        dfs(0)

        for i in range(1, n):
            tree[p[i]].append(i)

        calc(0)
        return ans
```

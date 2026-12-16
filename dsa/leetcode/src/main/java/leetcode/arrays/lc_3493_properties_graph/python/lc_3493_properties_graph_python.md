[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3493 — Properties Graph (Python)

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

![](../java/images/lc_3493_properties_graph_img1.png)

**Example 2:**

**Input:** properties = [[1,2,3],[2,3,4],[4,3,5]], k = 2

**Output:** 1

**Explanation:**

The graph formed has 1 connected component:

![](../java/images/lc_3493_properties_graph_img2.png)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3493_PropertiesGraph_Approach1_test.py`](../../../../../../test/python/arrays/lc_3493_properties_graph/Solution3493_PropertiesGraph_Approach1_test.py) · [`Solution3493_PropertiesGraph_Approach2_test.py`](../../../../../../test/python/arrays/lc_3493_properties_graph/Solution3493_PropertiesGraph_Approach2_test.py) · [`Solution3493_PropertiesGraph_Approach3_test.py`](../../../../../../test/python/arrays/lc_3493_properties_graph/Solution3493_PropertiesGraph_Approach3_test.py)

### 🐍 Python 1: ⚡EASY✅ AND SHORT CODE🍨|| BEATS 💯🚀||【C++/Java/Py3/JS】⌚CLEAN EXPLANATION ⌚ — [`Solution3493_PropertiesGraph_Approach1.py`](./Solution3493_PropertiesGraph_Approach1.py)

#### 📝 Explanation

**Intuition**

We need to construct an undirected graph where each node represents a row in the `properties` matrix. An edge exists between two nodes if the intersection of their respective lists contains at least `k` common elements. The problem then reduces to counting the number of connected components in this graph using the **Union-Find (Disjoint Set Union, DSU)** data structure.

---

**Approach**

1. **Initialize Union-Find (DSU) and Presence Array:**
   - Maintain a `parent` array where each node is initially its own parent.
   - Use a `cnt` array to store the presence of numbers in each row for quick lookups.

2. **Mark Presence of Numbers in Each Row:**
   - Iterate through each row and mark the numbers present in `cnt[i]`.

3. **Check for Intersections Between Rows:**
   - For every row `i`, compare it with all previous rows `j`.
   - Count the number of common elements between `properties[i]` and `properties[j]`.
   - If the common element count is **at least `k`**, merge the two rows using Union-Find.

4. **Count Connected Components:**
   - Traverse the `parent` array and count the number of unique roots (nodes that are their own parent).

---

**Complexity Analysis**

- **Preprocessing Presence Array:** `O(n m)`
- **Checking Intersections:** `O(n² . 100)`  (since we check up to 100 numbers per pair)
- **Union-Find Operations:** `O(n . alpha(n))`, where `alpha(n)` is the inverse Ackermann function (almost constant).
**Overall Time Complexity: O(n² + n * m)**

**Overall Space Complexity: O(n)**

---

**Code**  (commented explanation)**

**Code**  (withot comments)**

_Explanation source: [original post](https://leetcode.com/problems/properties-graph/solutions/6569122/)_

```python
class Solution3493_PropertiesGraph_Approach1:
    def find(self, x, parent):
        if parent[x] == x:
            return x
        parent[x] = self.find(parent[x], parent)  # Path compression
        return parent[x]

    def numberOfComponents(self, properties, k):
        n = len(properties)
        parent = [i for i in range(n)]
        cnt = [[0] * 101 for _ in range(n)]  # Presence array

        for i in range(n):
            for num in properties[i]:
                cnt[i][num] = 1

            for j in range(i):
                common_count = sum(1 for num in range(1, 101) if cnt[i][num] and cnt[j][num])

                if common_count >= k:
                    parent[self.find(j, parent)] = self.find(i, parent)

        return sum(1 for i in range(n) if self.find(i, parent) == i)
```

### 🐍 Python 2: Python3 ||  dfs || T/S: 84% / 99% — [`Solution3493_PropertiesGraph_Approach2.py`](./Solution3493_PropertiesGraph_Approach2.py)

#### 📝 Explanation

[https://leetcode.com/problems/properties-graph/submissions/1583589292/](https://leetcode.com/problems/properties-graph/submissions/1583589292/)

I could be wrong, but I think that time complexity is **O*(*N* ^2 * *M*) and space complexity is *O*(*N* + *M*), in which *N* ~ `len(nums)`. and *M* ~ maximum length of lists in `g.values()`

_Explanation source: [original post](https://leetcode.com/problems/properties-graph/solutions/6571281/)_

```python
class Solution3493_PropertiesGraph_Approach2:
    def numberOfComponents(self, properties: List[List[int]], k: int) -> int:

        def areConnected(list1, list2):
            return len(set(list1) & set(list2)) >= k

        def dfs(node: int) -> None:
            stack = [node]

            while stack:
                node = stack.pop()

                for nei in range(n):
                    if nei not in unseen: continue
                    if areConnected(properties[node], properties[nei]):
                        unseen.remove(nei)
                        stack.append(nei)
            return


        n, ans = len(properties), 0
        unseen = set(range(n))

        while unseen:
            ans += 1
            node = unseen.pop()
            dfs(node)

        return ans
```

### 🐍 Python 3: Easy & Detailed Explanation✅ | DSU | Union - Find | C++ | Java | Python | Js  — [`Solution3493_PropertiesGraph_Approach3.py`](./Solution3493_PropertiesGraph_Approach3.py)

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

```python
from collections import defaultdict

class Solution3493_PropertiesGraph_Approach3:
    def __init__(self):
        self.parent = {}  # Dictionary for parent references in union-find
        self.rank = {}  # Dictionary for rank of sets

    def find(self, i):
        """Find the root of node i with path compression."""
        if self.parent[i] != i:
            self.parent[i] = self.find(self.parent[i])  # Path compression
        return self.parent[i]

    def unite(self, i, k):
        """Union by rank of two sets."""
        a = self.find(i)
        b = self.find(k)

        if a != b:  # Merge only if they are in different sets
            if self.rank[a] > self.rank[b]:
                self.parent[b] = a
            elif self.rank[a] < self.rank[b]:
                self.parent[a] = b
            else:
                self.parent[b] = a
                self.rank[a] += 1

    def numberOfComponents(self, p, k):
        n = len(p)  # Number of nodes

        # Initialize union-find structure
        for i in range(n):
            self.parent[i] = i
            self.rank[i] = 0

        # Create a dictionary to store element occurrences per node
        mp = [defaultdict(int) for _ in range(n)]
        for i in range(n):
            for num in p[i]:
                mp[i][num] += 1

        # Compare each pair of nodes to check common elements
        for i in range(n):
            for j in range(i + 1, n):
                cmn = sum(1 for num in mp[i] if num in mp[j])

                # If the count of common elements is >= k, merge the sets
                if cmn >= k:
                    self.unite(i, j)

        # Count the number of unique connected components
        return len(set(self.find(i) for i in range(n)))
```

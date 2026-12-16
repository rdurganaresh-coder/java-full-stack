[← Back to Trees & Tries](../../README.md)

# 🧩 #1948 — Delete Duplicate Folders in System (Python)

## 📖 Problem Statement

Due to a bug, there are many duplicate folders in a file system. You are given a 2D array `paths`, where `paths[i]` is an array representing an absolute path to the `i^th` folder in the file system.

  * For example, `["one", "two", "three"]` represents the path `"/one/two/three"`.



Two folders (not necessarily on the same level) are **identical** if they contain the **same non-empty** set of identical subfolders and underlying subfolder structure. The folders **do not** need to be at the root level to be identical. If two or more folders are **identical** , then **mark** the folders as well as all their subfolders.

  * For example, folders `"/a"` and `"/b"` in the file structure below are identical. They (as well as their subfolders) should **all** be marked: 
    * `/a`
    * `/a/x`
    * `/a/x/y`
    * `/a/z`
    * `/b`
    * `/b/x`
    * `/b/x/y`
    * `/b/z`
  * However, if the file structure also included the path `"/b/w"`, then the folders `"/a"` and `"/b"` would not be identical. Note that `"/a/x"` and `"/b/x"` would still be considered identical even with the added folder.



Once all the identical folders and their subfolders have been marked, the file system will **delete** all of them. The file system only runs the deletion once, so any folders that become identical after the initial deletion are not deleted.

Return _the 2D array_`ans` _containing the paths of the**remaining** folders after deleting all the marked folders. The paths may be returned in **any** order_.

**Example 1:**

![](../java/images/lc_1948_delete_duplicate_folders_in_system_img1.jpg)
    
    
    **Input:** paths = [["a"],["c"],["d"],["a","b"],["c","b"],["d","a"]]
    **Output:** [["d"],["d","a"]]
    **Explanation:** The file structure is as shown.
    Folders "/a" and "/c" (and their subfolders) are marked for deletion because they both contain an empty
    folder named "b".
    

**Example 2:**

![](../java/images/lc_1948_delete_duplicate_folders_in_system_img2.jpg)
    
    
    **Input:** paths = [["a"],["c"],["a","b"],["c","b"],["a","b","x"],["a","b","x","y"],["w"],["w","y"]]
    **Output:** [["c"],["c","b"],["a"],["a","b"]]
    **Explanation:** The file structure is as shown. 
    Folders "/a/b/x" and "/w" (and their subfolders) are marked for deletion because they both contain an empty folder named "y".
    Note that folders "/a" and "/c" are identical after the deletion, but they are not deleted because they were not marked beforehand.
    

**Example 3:**

![](../java/images/lc_1948_delete_duplicate_folders_in_system_img3.jpg)
    
    
    **Input:** paths = [["a","b"],["c","d"],["c"],["a"]]
    **Output:** [["c"],["c","d"],["a"],["a","b"]]
    **Explanation:** All folders are unique in the file system.
    Note that the returned array can be in a different order as the order does not matter.
    

**Constraints:**

  * `1 <= paths.length <= 2 * 10^4`
  * `1 <= paths[i].length <= 500`
  * `1 <= paths[i][j].length <= 10`
  * `1 <= sum(paths[i][j].length) <= 2 * 10^5`
  * `path[i][j]` consists of lowercase English letters.
  * No two paths lead to the same folder.
  * For any folder not at the root level, its parent folder will also be in the input.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1948_DeleteDuplicateFoldersInSystem_Approach1_test.py`](../../../../../../test/python/trees/lc_1948_delete_duplicate_folders_in_system/Solution1948_DeleteDuplicateFoldersInSystem_Approach1_test.py) · [`Solution1948_DeleteDuplicateFoldersInSystem_Approach2_test.py`](../../../../../../test/python/trees/lc_1948_delete_duplicate_folders_in_system/Solution1948_DeleteDuplicateFoldersInSystem_Approach2_test.py) · [`Solution1948_DeleteDuplicateFoldersInSystem_Approach3_test.py`](../../../../../../test/python/trees/lc_1948_delete_duplicate_folders_in_system/Solution1948_DeleteDuplicateFoldersInSystem_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1948_DeleteDuplicateFoldersInSystem_Approach1.py`](./Solution1948_DeleteDuplicateFoldersInSystem_Approach1.py)

```python
class Trie:
    # current node structure's serialized representation
    serial: str = ""
    # current node's child nodes
    children: dict

    def __init__(self):
        self.children = dict()


class Solution1948_DeleteDuplicateFoldersInSystem_Approach1:
    def deleteDuplicateFolder(self, paths: List[List[str]]) -> List[List[str]]:
        # root node
        root = Trie()

        for path in paths:
            cur = root
            for node in path:
                if node not in cur.children:
                    cur.children[node] = Trie()
                cur = cur.children[node]

        # hash table records the occurrence times of each serialized representation
        freq = Counter()

        # post-order traversal based on depth-first search, calculate the serialized representation of each node structure
        def construct(node: Trie) -> None:
            # if it is a leaf node, then the serialization is represented as an empty string, and no operation is required.
            if not node.children:
                return

            v = list()
            # if it is not a leaf node, the serialization representation of the child node structure needs to be calculated first.
            for folder, child in node.children.items():
                construct(child)
                v.append(folder + "(" + child.serial + ")")

            # to prevent issues with order, sorting is needed
            v.sort()
            node.serial = "".join(v)
            # add to hash table
            freq[node.serial] += 1

        construct(root)

        ans = list()
        # record the path from the root node to the current node.
        path = list()

        def operate(node: Trie) -> None:
            # if the serialization appears more than once in the hash table, it needs to be deleted.
            if freq[node.serial] > 1:
                return
            # otherwise add the path to the answer
            if path:
                ans.append(path[:])

            for folder, child in node.children.items():
                path.append(folder)
                operate(child)
                path.pop()

        operate(root)
        return ans
```

### 🐍 Python 2: 💥 100% Folder Deduplication with Just Two DFS Passes — Insane Optimization! — [`Solution1948_DeleteDuplicateFoldersInSystem_Approach2.py`](./Solution1948_DeleteDuplicateFoldersInSystem_Approach2.py)

#### 📝 Explanation

**📘 Problem Overview – What's Going On?**

You’re given a list of folder paths where each path is an array of strings (representing folders).
Your task is to identify all folders that are structurally identical, even if they’re at different locations in the file system — and delete them and their entire subtrees.

Example:

Both /a and /b have the exact same subfolder structure. Therefore, delete both completely.

**🔍 What Is a Duplicate Folder Structure?**

A folder structure is not considered duplicate based on folder name alone. Instead, it’s considered duplicate if and only if:

"The set of child folders and their subfolders are identical in structure and names."

For example:

**✅ Same child structure → considered duplicates → deleted.**

Even though both /a/b and /d/b exist — they are not structurally identical → ❌ not deleted.

**🧠 Step-by-Step Solution Explained**

**✅ Step 1: Build the File Tree (Like a Trie)**

We represent the filesystem using a custom tree node structure, where each folder is a node.

Each node stores:

Folder name

A TreeMap of children (to ensure consistent order during serialization)

A string signature to uniquely represent its subtree structure

We build the tree by:

Inserting each path one by one.

Creating nodes if they don’t exist.

This gives us a full tree of the filesystem.

**🧬 Step 2: Serialize Each Subtree to Detect Duplicates**

We now perform post-order DFS (children first) to compute a signature for each subtree.

Example Signature:

Signature of "b" = b(c())
Signature of root = a(b(c())d())

This uniquely identifies the structure. If two nodes generate the same signature, then they’re identical folders.

We keep a Map<String, Integer> to count how many times each signature appears.

**❌ Step 3: Second DFS to Delete Duplicates**

Now we traverse the tree again:

For each node, if its signature occurs more than once, we skip that node and its children (i.e., delete it).

Otherwise, we record the full path and continue traversal.

This ensures that all duplicates and their subfolders are removed, and only unique paths remain.

**💡 Core Insights**

**🔐 Why TreeMap?**

To ensure the order of children is consistent.

So signature serialization doesn’t differ due to map ordering.

**🔒 Why Serialize Subtrees?**

Subtree comparison becomes a simple string comparison.

Avoids having to recursively check every structure again.

**🧮 Time and Space Complexity**

**Time Complexity**

- Build Tree: O(M), where M is total folder name length

- Serialization DFS: O(N), where N is the number of nodes

- Second DFS Traversal: O(N)

**Space Complexity**

- Tree Structure: O(N)

- Signature Map: O(N)

- Stack Depth: O(H) where H = max depth of the folder tree

**✅ Summary in 3 Simple Points**

1. Build a filesystem tree using a Trie-like structure for paths.

2. Serialize every subtree into a string that uniquely captures its structure and contents.

3. Skip duplicate subtrees by checking how many times each signature appears.

If this kitten can stand up for my code, maybe you can too 🧡

_Explanation source: [original post](https://leetcode.com/problems/delete-duplicate-folders-in-system/solutions/6980131/)_

```python
from collections import defaultdict

class Node:
    def __init__(self, name):
        self.name = name
        self.children = {}
        self.signature = ""

class Solution1948_DeleteDuplicateFoldersInSystem_Approach2:
    def deleteDuplicateFolder(self, paths):
        root = Node("")
        for path in paths:
            node = root
            for folder in path:
                if folder not in node.children:
                    node.children[folder] = Node(folder)
                node = node.children[folder]

        signature_count = defaultdict(int)

        def dfs(node):
            if not node.children:
                node.signature = ""
                return ""
            child_signatures = []
            for name, child in sorted(node.children.items()):
                child_signature = dfs(child)
                child_signatures.append(f"{name}({child_signature})")
            node.signature = "".join(child_signatures)
            signature_count[node.signature] += 1
            return node.signature

        dfs(root)

        result = []
        current_path = []

        def dfs2(node):
            if node.children and signature_count[node.signature] >= 2:
                return
            current_path.append(node.name)
            result.append(current_path.copy())
            for name, child in sorted(node.children.items()):
                dfs2(child)
            current_path.pop()

        for name, child in sorted(root.children.items()):
            dfs2(child)

        return result
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution1948_DeleteDuplicateFoldersInSystem_Approach3.py`](./Solution1948_DeleteDuplicateFoldersInSystem_Approach3.py)

#### 📝 Explanation

----
----

**Intuition**

The key insight is that duplicate folders have identical subtree structures. We can encode each subtree into a unique string representation and group nodes with the same encoding. Any group with multiple nodes represents duplicate subtrees that should be deleted.

**Approach**

1. **Build Tree**: Construct a tree from all given paths using a Node structure with children map
2. **Encode Subtrees**: Recursively encode each subtree into a canonical string by concatenating sorted child names with their encodings
3. **Group Duplicates**: Use a map to group nodes that have identical encodings
4. **Mark for Deletion**: Mark all nodes in groups with size > 1 as deleted
5. **Collect Results**: Traverse the tree and collect all paths that don't lead to deleted nodes

**Complexity**

- Time complexity: $$O(N \cdot M \cdot \log M)$$
  - N = total number of paths, M = average path length
  - Building tree: O(N·M), Encoding: O(N·M·log M) for sorting, Collection: O(N·M)

- Space complexity: $$O(N \cdot M)$$
  - Tree storage: O(N·M) for all nodes
  - Encoding map: O(N) for grouping nodes
  - Recursion stack: O(M) maximum depth

---
---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/delete-duplicate-folders-in-system/solutions/6980792/)_

```python
from collections import defaultdict
from typing import List

class Node:
    def __init__(self):
        self.children = {}
        self.deleted = False

class Solution1948_DeleteDuplicateFoldersInSystem_Approach3:
    def deleteDuplicateFolder(self, paths: List[List[str]]) -> List[List[str]]:
        root = Node()

        # Build the tree structure
        for path in paths:
            curr = root
            for name in path:
                if name not in curr.children:
                    curr.children[name] = Node()
                curr = curr.children[name]

        # Encode each subtree and group nodes with identical structures
        mapping = defaultdict(list)
        self._encode(root, mapping)

        # Mark duplicate subtrees for deletion
        for group in mapping.values():
            if len(group) > 1:
                for node in group:
                    node.deleted = True

        # Collect all non-deleted paths
        result = []
        self._collect(root, [], result)
        return result

    def _encode(self, node: Node, mapping: dict) -> str:
        if not node.children:
            return "()"

        parts = []
        for name, child in node.children.items():
            sub = self._encode(child, mapping)
            parts.append(name + sub)

        parts.sort()
        sign = "(" + "".join(parts) + ")"
        mapping[sign].append(node)
        return sign

    def _collect(self, node: Node, path: List[str], result: List[List[str]]):
        for name, child in node.children.items():
            if child.deleted:
                continue
            path.append(name)
            result.append(path[:])  # Create a copy of the current path
            self._collect(child, path, result)
            path.pop()
```

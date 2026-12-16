<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1948 — Delete Duplicate Folders in System

### *Trees & Tries · Array, Hash Table, String, Depth-First Search, Trie, Sorting, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1948** | 🔴 Hard | Array, Hash Table, String, Depth-First Search, Trie, Sorting, Hash Function | [`Solution1948_DeleteDuplicateFoldersInSystem_Approach1.java`](./Solution1948_DeleteDuplicateFoldersInSystem_Approach1.java) · [`Solution1948_DeleteDuplicateFoldersInSystem_Approach2.java`](./Solution1948_DeleteDuplicateFoldersInSystem_Approach2.java) · [`Solution1948_DeleteDuplicateFoldersInSystem_Approach3.java`](./Solution1948_DeleteDuplicateFoldersInSystem_Approach3.java) | [Open Problem](https://leetcode.com/problems/delete-duplicate-folders-in-system/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

![](./images/lc_1948_delete_duplicate_folders_in_system_img1.jpg)
    
    
    **Input:** paths = [["a"],["c"],["d"],["a","b"],["c","b"],["d","a"]]
    **Output:** [["d"],["d","a"]]
    **Explanation:** The file structure is as shown.
    Folders "/a" and "/c" (and their subfolders) are marked for deletion because they both contain an empty
    folder named "b".
    

**Example 2:**

![](./images/lc_1948_delete_duplicate_folders_in_system_img2.jpg)
    
    
    **Input:** paths = [["a"],["c"],["a","b"],["c","b"],["a","b","x"],["a","b","x","y"],["w"],["w","y"]]
    **Output:** [["c"],["c","b"],["a"],["a","b"]]
    **Explanation:** The file structure is as shown. 
    Folders "/a/b/x" and "/w" (and their subfolders) are marked for deletion because they both contain an empty folder named "y".
    Note that folders "/a" and "/c" are identical after the deletion, but they are not deleted because they were not marked beforehand.
    

**Example 3:**

![](./images/lc_1948_delete_duplicate_folders_in_system_img3.jpg)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1948_DeleteDuplicateFoldersInSystem_Approach1.java`](./Solution1948_DeleteDuplicateFoldersInSystem_Approach1.java)

```java
import java.util.*;

public class Solution1948_DeleteDuplicateFoldersInSystem_Approach1 {

    class Trie {

        String serial; // current node structure's serialized representation
        Map<String, Trie> children = new HashMap<>(); // current node's child nodes
    }

    public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
        Trie root = new Trie(); // root node

        // build a trie tree
        for (List<String> path : paths) {
            Trie cur = root;
            for (String node : path) {
                cur.children.putIfAbsent(node, new Trie());
                cur = cur.children.get(node);
            }
        }

        Map<String, Integer> freq = new HashMap<>(); // hash table records the occurrence times of each serialized representation
        // post-order traversal based on depth-first search, calculate the serialized representation of each node structure
        construct(root, freq);
        List<List<String>> ans = new ArrayList<>();
        List<String> path = new ArrayList<>();
        // operate the trie, delete duplicate folders
        operate(root, freq, path, ans);
        return ans;
    }

    private void construct(Trie node, Map<String, Integer> freq) {
        if (node.children.isEmpty()) return; // if it is a leaf node, no operation is needed.

        List<String> v = new ArrayList<>();
        for (Map.Entry<String, Trie> entry : node.children.entrySet()) {
            construct(entry.getValue(), freq);
            v.add(entry.getKey() + "(" + entry.getValue().serial + ")");
        }

        Collections.sort(v);
        StringBuilder sb = new StringBuilder();
        for (String s : v) {
            sb.append(s);
        }
        node.serial = sb.toString();
        freq.put(node.serial, freq.getOrDefault(node.serial, 0) + 1);
    }

    private void operate(
        Trie node,
        Map<String, Integer> freq,
        List<String> path,
        List<List<String>> ans
    ) {
        if (freq.getOrDefault(node.serial, 0) > 1) return; // if the serialization representation appears more than once, it needs to be deleted

        if (!path.isEmpty()) {
            ans.add(new ArrayList<>(path));
        }

        for (Map.Entry<String, Trie> entry : node.children.entrySet()) {
            path.add(entry.getKey());
            operate(entry.getValue(), freq, path, ans);
            path.remove(path.size() - 1);
        }
    }
}
```

### 💡 Approach 2: 💥 100% Folder Deduplication with Just Two DFS Passes — Insane Optimization! — [`Solution1948_DeleteDuplicateFoldersInSystem_Approach2.java`](./Solution1948_DeleteDuplicateFoldersInSystem_Approach2.java)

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

```java
import java.util.*;

public class Solution1948_DeleteDuplicateFoldersInSystem_Approach2 {
    static class Node {
        String name;
        TreeMap<String, Node> children;
        String signature;

        public Node(String name) {
            this.name = name;
            this.children = new TreeMap<>();
        }
    }

    public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
        Node root = new Node("");
        for (List<String> path : paths) {
            Node curr = root;
            for (String folder : path) {
                curr.children.putIfAbsent(folder, new Node(folder));
                curr = curr.children.get(folder);
            }
        }

        Map<String, Integer> countMap = new HashMap<>();
        dfs(root, countMap);

        List<List<String>> result = new ArrayList<>();
        List<String> currentPath = new ArrayList<>();
        for (Node child : root.children.values()) {
            dfs2(child, currentPath, result, countMap);
        }
        return result;
    }

    private void dfs(Node node, Map<String, Integer> countMap) {
        if (node.children.isEmpty()) {
            node.signature = "";
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Node child : node.children.values()) {
            dfs(child, countMap);
            sb.append(child.name).append('(').append(child.signature).append(')');
        }
        node.signature = sb.toString();
        countMap.put(node.signature, countMap.getOrDefault(node.signature, 0) + 1);
    }

    private void dfs2(Node node, List<String> currentPath, List<List<String>> result, Map<String, Integer> countMap) {
        if (!node.children.isEmpty() && countMap.getOrDefault(node.signature, 0) >= 2) {
            return;
        }
        currentPath.add(node.name);
        result.add(new ArrayList<>(currentPath));
        for (Node child : node.children.values()) {
            dfs2(child, currentPath, result, countMap);
        }
        currentPath.remove(currentPath.size() - 1);
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution1948_DeleteDuplicateFoldersInSystem_Approach3.java`](./Solution1948_DeleteDuplicateFoldersInSystem_Approach3.java)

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

```java
import java.util.*;

public class Solution1948_DeleteDuplicateFoldersInSystem_Approach3 {
    static class Node {
        Map<String, Node> children = new TreeMap<>();
        boolean deleted = false;
    }

    public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
        Node root = new Node();

        for (List<String> path : paths) {
            Node curr = root;
            for (String name : path) {
                curr = curr.children.computeIfAbsent(name, k -> new Node());
            }
        }

        Map<String, List<Node>> map = new HashMap<>();
        encode(root, map);

        for (List<Node> group : map.values()) {
            if (group.size() > 1) {
                for (Node n : group) {
                    n.deleted = true;
                }
            }
        }

        List<List<String>> result = new ArrayList<>();
        collect(root, new ArrayList<>(), result);
        return result;
    }

    private String encode(Node node, Map<String, List<Node>> map) {
        if (node.children.isEmpty()) return "()";

        List<String> parts = new ArrayList<>();
        for (Map.Entry<String, Node> entry : node.children.entrySet()) {
            String sub = encode(entry.getValue(), map);
            parts.add(entry.getKey() + sub);
        }
        Collections.sort(parts);
        String sign = "(" + String.join("", parts) + ")";
        map.computeIfAbsent(sign, k -> new ArrayList<>()).add(node);
        return sign;
    }

    private void collect(Node node, List<String> path, List<List<String>> res) {
        for (Map.Entry<String, Node> entry : node.children.entrySet()) {
            if (entry.getValue().deleted) continue;
            path.add(entry.getKey());
            res.add(new ArrayList<>(path));
            collect(entry.getValue(), path, res);
            path.remove(path.size() - 1);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1948_DeleteDuplicateFoldersInSystem_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1948_delete_duplicate_folders_in_system/java/Solution1948_DeleteDuplicateFoldersInSystem_Approach1Test.java)
- [`Solution1948_DeleteDuplicateFoldersInSystem_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1948_delete_duplicate_folders_in_system/java/Solution1948_DeleteDuplicateFoldersInSystem_Approach2Test.java)
- [`Solution1948_DeleteDuplicateFoldersInSystem_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1948_delete_duplicate_folders_in_system/java/Solution1948_DeleteDuplicateFoldersInSystem_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

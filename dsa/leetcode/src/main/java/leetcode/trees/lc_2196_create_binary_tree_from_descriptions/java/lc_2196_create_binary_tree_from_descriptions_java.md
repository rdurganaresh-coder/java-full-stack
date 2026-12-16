<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2196 — Create Binary Tree From Descriptions

### *Trees & Tries · Array, Hash Table, Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2196** | 🟡 Medium | Array, Hash Table, Tree, Binary Tree | [`Solution2196_CreateBinaryTreeFromDescriptions_Approach1.java`](./Solution2196_CreateBinaryTreeFromDescriptions_Approach1.java) · [`Solution2196_CreateBinaryTreeFromDescriptions_Approach2.java`](./Solution2196_CreateBinaryTreeFromDescriptions_Approach2.java) · [`Solution2196_CreateBinaryTreeFromDescriptions_Approach3.java`](./Solution2196_CreateBinaryTreeFromDescriptions_Approach3.java) | [Open Problem](https://leetcode.com/problems/create-binary-tree-from-descriptions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `descriptions` where `descriptions[i] = [parent_i, child_i, isLeft_i]` indicates that `parent_i` is the **parent** of `child_i` in a **binary** tree of **unique** values. Furthermore,

  * If `isLeft_i == 1`, then `child_i` is the left child of `parent_i`.
  * If `isLeft_i == 0`, then `child_i` is the right child of `parent_i`.



Construct the binary tree described by `descriptions` and return _its**root**_.

The test cases will be generated such that the binary tree is **valid**.

**Example 1:**

![](./images/lc_2196_create_binary_tree_from_descriptions_img1.png)
    
    
    **Input:** descriptions = [[20,15,1],[20,17,0],[50,20,1],[50,80,0],[80,19,1]]
    **Output:** [50,20,80,15,17,19]
    **Explanation:** The root node is the node with value 50 since it has no parent.
    The resulting binary tree is shown in the diagram.
    

**Example 2:**

![](./images/lc_2196_create_binary_tree_from_descriptions_img2.png)
    
    
    **Input:** descriptions = [[1,2,1],[2,3,0],[3,4,1]]
    **Output:** [1,2,null,null,3,4]
    **Explanation:** The root node is the node with value 1 since it has no parent.
    The resulting binary tree is shown in the diagram.
    

**Constraints:**

  * `1 <= descriptions.length <= 10^4`
  * `descriptions[i].length == 3`
  * `1 <= parent_i, child_i <= 10^5`
  * `0 <= isLeft_i <= 1`
  * The binary tree described by `descriptions` is valid.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2196_CreateBinaryTreeFromDescriptions_Approach1.java`](./Solution2196_CreateBinaryTreeFromDescriptions_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<blockquote>
        <p>
            <b>
                You just gotta keep going and fighting for everything, and one day you\u2019ll get to where you want.
            </b>
        </p>
        <p>
            --- Naomi Osaka ---
        </p>
</blockquote>

**\uD83D\uDC51Problem Explanation and Understanding**

**\uD83C\uDFAF Problem Description**

You are given an array of arrays `descriptions`, where:
    - `description[0]` is the value of parent node
    - `description[1]` is the value of child node
    - `description[2]` is either 0 or 1 representing whether the child node is left
You must construct binary tree from this descriptions

**\uD83D\uDCE5\u2935\uFE0F Input**

- An array of arrays `descriptions`, where:
    - `description[0]` is the value of parent node
    - `description[1]` is the value of child node
    - `description[2]` is either 0 or 1 representing whether the child node is left

**\uD83D\uDCE4\u2934\uFE0F Output**

The root of the created binary tree

---

**1\uFE0F\u20E3\uD83E\uDDE0 Approach: The Root Defining And Constructing With Recursion**

**\uD83E\uDD14 Intuition**

- Constructing binary tree with recursion is a simple task but we have a problem there - we can\'t start to create tree from random node.
- The easiest way to construct binary tree - from root node to the bottom.
- What we can say about root? How can we know for sure that exactly this node is the root? The answer is - root must appear in the `descriptions` at least once as parent (because if it\'s not, then binary tree is empty, there\'s no nodes at all). This is how we can find root node - it appears as parent but never appears as child.
- After defining root node we can easily create binary tree using recursion and for easy and fast access to children nodes values we\'ll use hashmap where keys are parent nodes and value is the array of two elements - one for left child node value and one for right.

**Dry Run**

Today I\'ll not forget about dry run, so here it is:

| Step | Description | Variable | Value |
|------|-------------|----------|-------|
| 1 | Initialize `children_set` and `children_hashmap` | `children_set` | `{}` |
| 1 | Initialize `children_set` and `children_hashmap` | `children_hashmap` | `{}` |
| 2 | Loop through `descriptions` | `parent=1, child=2, isleft=1` |  |
| 2.1 | Add `child` to `children_set` | `children_set` | `{2}` |
| 2.2 | Update `children_hashmap` | `children_hashmap` | `{1: [2, None]}` |
| 3 | Loop through `descriptions` | `parent=1, child=3, isleft=0` |  |
| 3.1 | Add `child` to `children_set` | `children_set` | `{2, 3}` |
| 3.2 | Update `children_hashmap` | `children_hashmap` | `{1: [2, 3]}` |
| 4 | Loop through `descriptions` | `parent=2, child=4, isleft=1` |  |
| 4.1 | Add `child` to `children_set` | `children_set` | `{2, 3, 4}` |
| 4.2 | Update `children_hashmap` | `children_hashmap` | `{1: [2, 3], 2: [4, None]}` |
| 5 | Loop through `descriptions` | `parent=3, child=5, isleft=0` |  |
| 5.1 | Add `child` to `children_set` | `children_set` | `{2, 3, 4, 5}` |
| 5.2 | Update `children_hashmap` | `children_hashmap` | `{1: [2, 3], 2: [4, None], 3: [None, 5]}` |
| 6 | Find root node | `parent=1` |  |
| 6.1 | Check if `parent` not in `children_set` | `head_node_val` | `1` |
| 7 | Construct tree | `construct_tree(1)` |  |
| 7.1 | Create new node | `new_node` | `TreeNode(1)` |
| 7.2 | Check left child of `1` |  |  |
| 7.3 | Construct left child | `construct_tree(2)` |  |
| 7.3.1 | Create new node | `new_node` | `TreeNode(2)` |
| 7.3.2 | Check left child of `2` |  |  |
| 7.3.3 | Construct left child | `construct_tree(4)` |  |
| 7.3.3.1 | Create new node | `new_node` | `TreeNode(4)` |
| 7.3.3.2 | Return node | `TreeNode(4)` |  |
| 7.3.4 | Set left child of `2` | `TreeNode(2).left` | `TreeNode(4)` |
| 7.3.5 | Check right child of `2` |  |  |
| 7.3.6 | Return node | `TreeNode(2)` |  |
| 7.4 | Set left child of `1` | `TreeNode(1).left` | `TreeNode(2)` |
| 7.5 | Check right child of `1` |  |  |
| 7.6 | Construct right child | `construct_tree(3)` |  |
| 7.6.1 | Create new node | `new_node` | `TreeNode(3)` |
| 7.6.2 | Check left child of `3` |  |  |
| 7.6.3 | Check right child of `3` |  |  |
| 7.6.4 | Construct right child | `construct_tree(5)` |  |
| 7.6.4.1 | Create new node | `new_node` | `TreeNode(5)` |
| 7.6.4.2 | Return node | `TreeNode(5)` |  |
| 7.6.5 | Set right child of `3` | `TreeNode(3).right` | `TreeNode(5)` |
| 7.6.6 | Return node | `TreeNode(3)` |  |
| 7.7 | Set right child of `1` | `TreeNode(1).right` | `TreeNode(3)` |
| 7.8 | Return root node | `TreeNode(1)` |  |

The final binary tree structure is:

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

**Code Explanation**

- **Define the helper function `construct_tree`**: This function recursively constructs the binary tree starting from a given node value.
  - **Create a new TreeNode**: Initialize a new tree node with the current node value.
  - **Check for children**: If the current node value has children in the `children_hashmap`:
    - **Assign left child**: If the left child exists, recursively call `construct_tree` to create the left subtree.
    - **Assign right child**: If the right child exists, recursively call `construct_tree` to create the right subtree.
  - **Return the new node**: Return the newly created node.

- **Initialize `children_set` and `children_hashmap`**:
  - `children_set`: A set to keep track of all child nodes.
  - `children_hashmap`: A dictionary to store the children for each parent node, where the key is the parent node value and the value is a list containing the left and right child node values.

- **Process each description in the input**:
  - **For each description**:
    - **Check and initialize parent in `children_hashmap`**: If the parent node is not already in the hashmap, add it with an initial value of `[None, None]` to represent the left and right children.
    - **Add the child to `children_set`**: Add the child node value to the `children_set`.
    - **Assign the child to the correct position**: Depending on whether the child is a left or right child, update the appropriate position in the parent\'s list in `children_hashmap`.

- **Identify the root node**:
  - **Find the root node**: Iterate over the keys in `children_hashmap` to find a node that is not present in `children_set`. This node is the root node (as described above).

- **Construct the tree**:
  - **Call `construct_tree` with the root node value**: Use the helper function to construct the entire tree starting from the root node.
  - **Return the constructed tree**: Return the root node of the constructed binary tree.

**\uD83D\uDCD2 Complexity Analysis**

- \u23F0 Time complexity: O(n), since we go through each description once and then recursively creating binary tree visiting each node once -> O(n)
- \uD83E\uDDFA Space complexity: O(n), since we use hashmap `children_hashmap` and set `children_set` each size up to n -> O(n)

**\uD83D\uDCBB Code**

**\uD83D\uDCA1\uD83D\uDCA1\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning!\uD83D\uDCDA**

**Please consider *upvote*\u2B06\uFE0F\u2B06\uFE0F\u2B06\uFE0F because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/create-binary-tree-from-descriptions/solutions/5479297/)_

```java
import java.util.*;

public class Solution2196_CreateBinaryTreeFromDescriptions_Approach1 {

    public TreeNode createBinaryTree(int[][] descriptions) {
        // Sets to track unique children and parents
        Set<Integer> children = new HashSet<>(), parents = new HashSet<>();
        // Map to store parent to children relationships
        Map<Integer, List<int[]>> parentToChildren = new HashMap<>();

        // Build graph from parent to child, and add nodes to HashSets
        for (int[] d : descriptions) {
            int parent = d[0], child = d[1], isLeft = d[2];
            parents.add(parent);
            parents.add(child);
            children.add(child);
            parentToChildren
                .computeIfAbsent(parent, l -> new ArrayList<>())
                .add(new int[] { child, isLeft });
        }

        // Find the root node by checking which node is in parents but not in children
        parents.removeAll(children);
        TreeNode root = new TreeNode(parents.iterator().next());

        // Starting from root, use BFS to construct binary tree
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode parent = queue.poll();
            // Iterate over children of current parent
            for (int[] childInfo : parentToChildren.getOrDefault(
                parent.val,
                Collections.emptyList()
            )) {
                int childValue = childInfo[0], isLeft = childInfo[1];
                TreeNode child = new TreeNode(childValue);
                queue.offer(child);
                // Attach child node to its parent based on isLeft flag
                if (isLeft == 1) {
                    parent.left = child;
                } else {
                    parent.right = child;
                }
            }
        }

        return root;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2196_CreateBinaryTreeFromDescriptions_Approach2.java`](./Solution2196_CreateBinaryTreeFromDescriptions_Approach2.java)

```java
import java.util.*;

public class Solution2196_CreateBinaryTreeFromDescriptions_Approach2 {

    public TreeNode createBinaryTree(int[][] descriptions) {
        // Step 1: Organize data
        Map<Integer, List<int[]>> parentToChildren = new HashMap<>();
        Set<Integer> allNodes = new HashSet<>();
        Set<Integer> children = new HashSet<>();

        for (int[] desc : descriptions) {
            int parent = desc[0];
            int child = desc[1];
            int isLeft = desc[2];

            // Store child information under parent node
            if (!parentToChildren.containsKey(parent)) {
                parentToChildren.put(parent, new ArrayList<>());
            }
            parentToChildren.get(parent).add(new int[] { child, isLeft });
            allNodes.add(parent);
            allNodes.add(child);
            children.add(child);
        }

        // Step 2: Find the root
        int rootVal = 0;
        for (int node : allNodes) {
            if (!children.contains(node)) {
                rootVal = node;
                break;
            }
        }

        // Step 3 & 4: Build the tree using DFS
        return dfs(parentToChildren, rootVal);
    }

    // DFS function to recursively build binary tree
    private TreeNode dfs(Map<Integer, List<int[]>> parentToChildren, int val) {
        // Create new TreeNode for current value
        TreeNode node = new TreeNode(val);

        // If current node has children, recursively build them
        if (parentToChildren.containsKey(val)) {
            for (int[] childInfo : parentToChildren.get(val)) {
                int child = childInfo[0];
                int isLeft = childInfo[1];

                // Attach child node based on isLeft flag
                if (isLeft == 1) {
                    node.left = dfs(parentToChildren, child);
                } else {
                    node.right = dfs(parentToChildren, child);
                }
            }
        }

        return node;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2196_CreateBinaryTreeFromDescriptions_Approach3.java`](./Solution2196_CreateBinaryTreeFromDescriptions_Approach3.java)

```java
import java.util.*;

public class Solution2196_CreateBinaryTreeFromDescriptions_Approach3 {

    public TreeNode createBinaryTree(int[][] descriptions) {
        // Maps values to TreeNode pointers
        Map<Integer, TreeNode> nodeMap = new HashMap<>();

        // Stores values which are children in the descriptions
        Set<Integer> children = new HashSet<>();

        // Iterate through descriptions to create nodes and set up tree structure
        for (int[] description : descriptions) {
            // Extract parent value, child value, and whether it is a
            // left child (1) or right child (0)
            int parentValue = description[0];
            int childValue = description[1];
            boolean isLeft = description[2] == 1;

            // Create parent and child nodes if not already created
            if (!nodeMap.containsKey(parentValue)) {
                nodeMap.put(parentValue, new TreeNode(parentValue));
            }
            if (!nodeMap.containsKey(childValue)) {
                nodeMap.put(childValue, new TreeNode(childValue));
            }

            // Attach child node to parent's left or right branch
            if (isLeft) {
                nodeMap.get(parentValue).left = nodeMap.get(childValue);
            } else {
                nodeMap.get(parentValue).right = nodeMap.get(childValue);
            }

            // Mark child as a child in the set
            children.add(childValue);
        }

        // Find and return the root node
        for (TreeNode node : nodeMap.values()) {
            if (!children.contains(node.val)) {
                return node; // Root node found
            }
        }

        return null; // Should not occur according to problem statement
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2196_CreateBinaryTreeFromDescriptions_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2196_create_binary_tree_from_descriptions/java/Solution2196_CreateBinaryTreeFromDescriptions_Approach1Test.java)
- [`Solution2196_CreateBinaryTreeFromDescriptions_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2196_create_binary_tree_from_descriptions/java/Solution2196_CreateBinaryTreeFromDescriptions_Approach2Test.java)
- [`Solution2196_CreateBinaryTreeFromDescriptions_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2196_create_binary_tree_from_descriptions/java/Solution2196_CreateBinaryTreeFromDescriptions_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

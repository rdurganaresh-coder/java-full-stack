<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1110 — Delete Nodes And Return Forest

### *Trees & Tries · Array, Hash Table, Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1110** | 🟡 Medium | Array, Hash Table, Tree, Depth-First Search, Binary Tree | [`Solution1110_DeleteNodesAndReturnForest_Approach1.java`](./Solution1110_DeleteNodesAndReturnForest_Approach1.java) · [`Solution1110_DeleteNodesAndReturnForest_Approach2.java`](./Solution1110_DeleteNodesAndReturnForest_Approach2.java) | [Open Problem](https://leetcode.com/problems/delete-nodes-and-return-forest/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, each node in the tree has a distinct value.

After deleting all nodes with a value in `to_delete`, we are left with a forest (a disjoint union of trees).

Return the roots of the trees in the remaining forest. You may return the result in any order.

**Example 1:**

![](./images/lc_1110_delete_nodes_and_return_forest_img1.png)
    
    
    **Input:** root = [1,2,3,4,5,6,7], to_delete = [3,5]
    **Output:** [[1,2,null,4],[6],[7]]
    

**Example 2:**
    
    
    **Input:** root = [1,2,4,null,3], to_delete = [3]
    **Output:** [[1,2,4]]
    

**Constraints:**

  * The number of nodes in the given tree is at most `1000`.
  * Each node has a distinct value between `1` and `1000`.
  * `to_delete.length <= 1000`
  * `to_delete` contains distinct values between `1` and `1000`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1110_DeleteNodesAndReturnForest_Approach1.java`](./Solution1110_DeleteNodesAndReturnForest_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<blockquote>
        <p>
            <b>
                People tell you the world looks a certain way. Parents tell you how to think. Schools tell you how to think. TV. Religion. And then at a certain point, if you\u2019re lucky, you realize you can make up your own mind. Nobody sets the rules but you. You can design your own life.
            </b>
        </p>
        <p>
            --- Carrie Ann Moss ---
        </p>
</blockquote>

**\uD83D\uDC51Problem Explanation and Understanding**

**\uD83C\uDFAF Problem Description**

You are given a root of a binary tree `root` and an array of integers `to_delete`. You task is to delete every node with value in `to_delete` and then return every root of the forest which was created.

**\uD83D\uDCE5\u2935\uFE0F Input**

- Root of a binary tree `root`.
- Integer array `to_delete`

**\uD83D\uDCE4\u2934\uFE0F Output**

The array with every root in the forest in any order

---

**1\uFE0F\u20E3\uD83E\uDDE0 Approach 1: Recursion**

**\uD83E\uDD14 Intuition**

The first way to solve problem I\'ve came up with - recursion, let\'s look at this approach
- First of all, general for every approach it\'s good to convert `to_delete` into hashset (set) because we are going to check for every node if its value is in `to_delete` and looking for this value in array would be `O(n)` which will be in total `O(n * m)` where n - number of nodes and m - number of nodes to delete, so we convert `to_delete` in the set to have ability to search for element in O(1) time.
- Let\'s imagine that we\'ve hidden every node in tree except current node, its parent and children. Let\'s think about logic we want to apply for every single node - this is a key to solve almost any recursion problem.
- For every node we want to do so:
    - In any case we have to delete this node or not we want to continue our recursion - so we will call recursive function on both our children.
    - In general this is all we want to do in case this node will be saved. Now let\'s think what we need to do in case when we need to delete this node:
        - First of all we want to disconnect this node from its parent (so we\'ll pass as parameters to our function parent node and whether current node is left child of parent)
        - Then, we know that after deleting both our children will be roots for two trees if they exist, but here\'s a problem - what if we already deleted parent node and now looking at child we want to delete too? We just need to delete this node as root from result and add its children - all is simple.
- In fact, this is whole logic for recursion approach, it\'s not hard to come up with, let\'s make a quick dry run and move on to the code.

<details>
    <summary>For Dry Run Click Here</summary>

**Input**

And `to_delete` = [3, 5]

**Dry Run Table**

| Step | Node | Action | Parent | isLeft | Resulting Trees (res) | Notes |
|------|------|--------|--------|--------|-----------------------|-------|
| 1    | 1    | Visit  | None   | False  | {1: Node(1)}          | Start recursion from root |
| 2    | 2    | Visit  | 1      | True   | {1: Node(1)}          | Recurse to left child of 1 |
| 3    | 4    | Visit  | 2      | True   | {1: Node(1)}          | Recurse to left child of 2 |
| 4    | None | Return | 4      | True   | {1: Node(1)}          | Left child of 4 is None |
| 5    | None | Return | 4      | False  | {1: Node(1)}          | Right child of 4 is None |
| 6    | 4    | Done   | 2      | True   | {1: Node(1)}          | 4 is not in to_delete |
| 7    | 5    | Visit  | 2      | False  | {1: Node(1)}          | Recurse to right child of 2 |
| 8    | None | Return | 5      | True   | {1: Node(1)}          | Left child of 5 is None |
| 9    | None | Return | 5      | False  | {1: Node(1)}          | Right child of 5 is None |
| 10   | 5    | Delete | 2      | False  | {1: Node(1)}          | Remove 5 from the tree, 5 is in to_delete |
| 11   | 2    | Done   | 1      | True   | {1: Node(1)}          | 2 is not in to_delete |
| 12   | 3    | Visit  | 1      | False  | {1: Node(1)}          | Recurse to right child of 1 |
| 13   | None | Return | 3      | True   | {1: Node(1)}          | Left child of 3 is None |
| 14   | 6    | Visit  | 3      | False  | {1: Node(1)}          | Recurse to right child of 3 |
| 15   | None | Return | 6      | True   | {1: Node(1)}          | Left child of 6 is None |
| 16   | None | Return | 6      | False  | {1: Node(1)}          | Right child of 6 is None |
| 17   | 6    | Done   | 3      | False  | {1: Node(1)} | 6 is not in to_delete, return to parent |
| 18   | 3    | Delete | 1      | False  | {1: Node(1), 6: Node(6)} | Remove 3 from the tree, 3 is in to_delete and add 6 as new root |
| 19   | 1    | Done   | None   | False  | {1: Node(1), 6: Node(6)} | 1 is not in to_delete, end recursion |

**Final Result**

The resulting forest after deleting the nodes [3, 5] would be:

**Resulting roots:** `[1, 6]`
</details>

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Convert `to_delete` list to a set for `O(1)` lookup time.
- Define a recursive function `recursion` that traverses the tree.
    - If the current node is `None`, return immediately.
    - Recurse on the left and right children of the current node.
    - If the current node\'s value is in `to_delete`:
        - If the current node is in `res`, delete it from `res`.
        - Disconnect the current node from its parent.
        - If the current node has children, add them as new roots to `res`.
- Start the recursion with the root node.
- Return the values of `res` which represent the roots of the resulting forest.

**\uD83D\uDCDA Complexity Analysis**

- \u23F0 Time complexity: O(n), since we go through each node exactly once
- \uD83E\uDDFA Space complexity: O(n), since we use recursion (function call stack) and hashmap `res`

**\uD83D\uDCBB Code**

**2\uFE0F\u20E3\uD83D\uDE0E Approach 2: Iterative BFS**

**\uD83E\uDD14 Intuition**

- This approach is following quite the same logic as previous, but it\'s a little cleaner. Here is a trick - we won\'t add node at res at all if we know we will delete it after.
- If we go from top to bottom then with logic above we can not think about `res` at all - all added nodes will be valid roots.
- Considering the model we want to follow we will use BFS to traverse the tree, other logic is the same as it was in Approach 1, but let\'s make the same dry run but with this approach.

<details>
    <summary>For Dry Run Click Here</summary>

**Input**

And `to_delete` = [3, 5]

**Dry Run Table**

| Step | Node | Action | Queue          | Resulting Trees (res) | Notes |
|------|------|--------|----------------|-----------------------|-------|
| 1    | Init | Init   | [1]            | [1]                   | Initialize `res` with root if not in `to_delete` |
| 2    | 1    | Visit  | []             | [1]                   | Dequeue 1 |
| 3    | 1    | Check  | [2]            | [1]                   | Append left child 2 to queue |
| 4    | 1    | Check  | [2, 3]         | [1]                   | Append right child 3 to queue |
| 5    | 1    | Disconnect | [2, 3]     | [1]                   | 3 is in `to_delete`, disconnect 3 |
| 6    | 2    | Visit  | [3]            | [1]                   | Dequeue 2 |
| 7    | 2    | Check  | [3, 4]         | [1]                   | Append left child 4 to queue |
| 8    | 2    | Check  | [3, 4, 5]      | [1]                   | Append right child 5 to queue |
| 9    | 2    | Disconnect | [3, 4]     | [1]                   | 5 is in `to_delete`, disconnect 5 |
| 10   | 3    | Visit  | [4]            | [1]                   | Dequeue 3 |
| 11   | 3    | Check  | [4, 6]         | [1]                   | Append right child 6 to queue |
| 12   | 3    | Delete | [4, 6]         | [1, 6]                | 3 is in `to_delete`, add 6 as new root |
| 13   | 4    | Visit  | [6]            | [1, 6]                | Dequeue 4 |
| 14   | 4    | Check  | [6]            | [1, 6]                | 4 has no children |
| 15   | 5    | Visit  | []             | [1, 6]                | Dequeue 6 |
| 16   | 6    | Check  | []             | [1, 6]                | 6 has no children |

**Final Result**

The resulting forest after deleting the nodes [3, 5] would be:

**Resulting roots:** `[1, 6]`
</details>

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Convert `to_delete` list to a set for `O(1)` lookup time.
- Initialize `res` with the root if it is not in `to_delete`, otherwise an empty list.
- Use a queue for level-order traversal (BFS).
- While the queue is not empty, process each node:
  - Dequeue the current node.
  - If the current node has a left child:
    - Append it to the queue.
    - Disconnect it if its value is in `to_delete`.
  - If the current node has a right child:
    - Append it to the queue.
    - Disconnect it if its value is in `to_delete`.
  - If the current node\'s value is in `to_delete`:
    - Add its non-deleted children to `res`.
- Return the list of remaining tree roots `res`.

**\uD83D\uDCD7 Complexity Analysis**

- \u23F0 Time complexity: O(n), since we go through each node exactly once
- \uD83E\uDDFA Space complexity: O(n) since we use additional queue `queue`

**\uD83D\uDCBB Code**

**\uD83D\uDCA1\uD83D\uDCA1\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning!\uD83D\uDCDA**

**Please consider *upvote*\u2B06\uFE0F\u2B06\uFE0F\u2B06\uFE0F because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/delete-nodes-and-return-forest/solutions/5489867/)_

```java
import java.util.*;

public class Solution1110_DeleteNodesAndReturnForest_Approach1 {

    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
        Set<Integer> toDeleteSet = new HashSet<>();
        for (int val : to_delete) {
            toDeleteSet.add(val);
        }
        List<TreeNode> forest = new ArrayList<>();

        root = processNode(root, toDeleteSet, forest);

        // If the root is not deleted, add it to the forest
        if (root != null) {
            forest.add(root);
        }

        return forest;
    }

    private TreeNode processNode(
        TreeNode node,
        Set<Integer> toDeleteSet,
        List<TreeNode> forest
    ) {
        if (node == null) {
            return null;
        }

        node.left = processNode(node.left, toDeleteSet, forest);
        node.right = processNode(node.right, toDeleteSet, forest);

        // Node Evaluation: Check if the current node needs to be deleted
        if (toDeleteSet.contains(node.val)) {
            // If the node has left or right children, add them to the forest
            if (node.left != null) {
                forest.add(node.left);
            }
            if (node.right != null) {
                forest.add(node.right);
            }
            // Return null to its parent to delete the current node
            return null;
        }

        return node;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1110_DeleteNodesAndReturnForest_Approach2.java`](./Solution1110_DeleteNodesAndReturnForest_Approach2.java)

```java
import java.util.*;

public class Solution1110_DeleteNodesAndReturnForest_Approach2 {

    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
        if (root == null) {
            return new ArrayList<>();
        }

        Set<Integer> toDeleteSet = new HashSet<>();
        for (int val : to_delete) {
            toDeleteSet.add(val);
        }

        List<TreeNode> forest = new ArrayList<>();

        Queue<TreeNode> nodesQueue = new LinkedList<>();
        nodesQueue.add(root);

        while (!nodesQueue.isEmpty()) {
            TreeNode currentNode = nodesQueue.poll();

            if (currentNode.left != null) {
                nodesQueue.add(currentNode.left);
                // Disconnect the left child if it needs to be deleted
                if (toDeleteSet.contains(currentNode.left.val)) {
                    currentNode.left = null;
                }
            }

            if (currentNode.right != null) {
                nodesQueue.add(currentNode.right);
                // Disconnect the right child if it needs to be deleted
                if (toDeleteSet.contains(currentNode.right.val)) {
                    currentNode.right = null;
                }
            }

            // If the current node needs to be deleted, add its non-null children to the forest
            if (toDeleteSet.contains(currentNode.val)) {
                if (currentNode.left != null) {
                    forest.add(currentNode.left);
                }
                if (currentNode.right != null) {
                    forest.add(currentNode.right);
                }
            }
        }

        // Ensure the root is added to the forest if it is not to be deleted
        if (!toDeleteSet.contains(root.val)) {
            forest.add(root);
        }

        return forest;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1110_DeleteNodesAndReturnForest_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1110_delete_nodes_and_return_forest/java/Solution1110_DeleteNodesAndReturnForest_Approach1Test.java)
- [`Solution1110_DeleteNodesAndReturnForest_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1110_delete_nodes_and_return_forest/java/Solution1110_DeleteNodesAndReturnForest_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

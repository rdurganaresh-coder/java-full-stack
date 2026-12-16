<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1367 — Linked List in Binary Tree

### *Trees & Tries · Linked List, Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1367** | 🟡 Medium | Linked List, Tree, Depth-First Search, Binary Tree | [`Solution1367_LinkedListInBinaryTree_Approach1.java`](./Solution1367_LinkedListInBinaryTree_Approach1.java) · [`Solution1367_LinkedListInBinaryTree_Approach2.java`](./Solution1367_LinkedListInBinaryTree_Approach2.java) · [`Solution1367_LinkedListInBinaryTree_Approach3.java`](./Solution1367_LinkedListInBinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/linked-list-in-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary tree `root` and a linked list with `head` as the first node. 

Return True if all the elements in the linked list starting from the `head` correspond to some _downward path_ connected in the binary tree otherwise return False.

In this context downward path means a path that starts at some node and goes downwards.

**Example 1:**

**![](./images/lc_1367_linked_list_in_binary_tree_img1.png)**
    
    
    **Input:** head = [4,2,8], root = [1,4,4,null,2,2,null,1,null,6,8,null,null,null,null,1,3]
    **Output:** true
    **Explanation:** Nodes in blue form a subpath in the binary Tree.  
    

**Example 2:**

**![](./images/lc_1367_linked_list_in_binary_tree_img2.png)**
    
    
    **Input:** head = [1,4,2,6], root = [1,4,4,null,2,2,null,1,null,6,8,null,null,null,null,1,3]
    **Output:** true
    

**Example 3:**
    
    
    **Input:** head = [1,4,2,6,8], root = [1,4,4,null,2,2,null,1,null,6,8,null,null,null,null,1,3]
    **Output:** false
    **Explanation:** There is no path in the binary tree that contains all the elements of the linked list from head.
    

**Constraints:**

  * The number of nodes in the tree will be in the range `[1, 2500]`.
  * The number of nodes in the list will be in the range `[1, 100]`.
  * `1 <= Node.val <= 100` for each node in the linked list and binary tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1367_LinkedListInBinaryTree_Approach1.java`](./Solution1367_LinkedListInBinaryTree_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**To watch the video please click on "Watch On Youtube" option  available the left bottom corner of the thumbnail.**

<!-- **If you want a video for this question please write in the comments** -->

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to determine if the elements in the linked list correspond to a downward path in a binary tree. We start from any node in the tree and check if we can find the sequence of values from the linked list along a path down the tree. The search must continue along valid paths and stop when we either find the full sequence or determine it doesn\'t exist.

The key is to use Depth-First Search (DFS) to explore possible paths in the binary tree while matching the elements in the linked list. We attempt to match the current node\'s value with the current linked list node\'s value, and then continue the search down both the left and right children of the binary tree.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **DFS Search**: We will perform a DFS on the binary tree, starting from each node, and attempt to match the values of the nodes along the way with the values from the linked list.
2. **Two Pointers (Tree and List)**: Use two pointers:
   - One (`head`) to traverse the linked list starting from the head.
   - Another (`cur`) to track the current position in the list as we attempt to match it with the tree node values.
3. **Matching Process**:
   - If the current tree node value matches the linked list node value, we move to the next linked list node and continue the DFS on the left and right children of the tree.
   - If the values don\u2019t match but the current tree node\'s value matches the head of the list, we start a new matching attempt from that node.
4. **Base Cases**:
   - If we reach the end of the linked list (`cur == null`), this means we successfully matched all elements, so return `true`.
   - If we reach a `null` tree node without having matched the entire list (`cur != null`), return `false`.

**Step By Step Explanation**

**Problem Breakdown**

- We have a **Linked List** and a **Binary Tree**.
- We need to determine if the linked list corresponds to some downward path in the binary tree (starting from any node in the tree and going downward).

**Example**

**Linked List:** `4 -> 2 -> 8`

**Binary Tree:**

**Approach**

- Perform a DFS for each node in the binary tree.
- For each node, check if the current node in the binary tree matches the head of the linked list.
- If the value matches, continue to the next node in the linked list and traverse down the tree.
- If the current tree node doesn\u2019t match the linked list or a mismatch is found, reset the list pointer and continue searching.

| Step | Linked List Node | Binary Tree Node | Action Taken                              |
|------|------------------|------------------|-------------------------------------------|
| 1    | 4                | 1                | No match, move to the left child (DFS).   |
| 2    | 4                | 4                | Match found, move to next linked list node (2), explore subtree. |
| 3    | 2                | 2                | Match found, move to next linked list node (8), explore subtree. |
| 4    | 8                | 6                | No match, backtrack and try right subtree. |
| 5    | 8                | 8                | Match found, complete list traversal. Subpath found! |
| 6    |                  |                  | End of list reached, return True.         |

**Detailed Table Explanation**

1. **Initial DFS at Root (1):**
   - Linked List starts at `4`, Tree Node is `1`.
   - **No match**, so we move to the left child.

2. **Next DFS at Node (4):**
   - Linked List is still at `4`, Tree Node is `4`.
   - **Match found**. Move the linked list pointer to the next node `2` and explore the left subtree of this `4`.

3. **DFS at Node (2):**
   - Linked List is at `2`, Tree Node is `2`.
   - **Match found**. Move to the next linked list node `8`, continue exploring.

4. **DFS at Node (6):**
   - Linked List is at `8`, Tree Node is `6`.
   - **No match**. Backtrack to the right child of `2`.

5. **DFS at Node (8):**
   - Linked List is at `8`, Tree Node is `8`.
   - **Match found**. The linked list is now fully traversed.

6. **End of List:**
   - The linked list has been fully matched along the path from `4 -> 2 -> 8`. Return `True`.

**Another Example with No Match**

**Linked List: `1 -> 4 -> 2 -> 6 -> 8`**

**Binary Tree:**

| Step | Linked List Node | Binary Tree Node | Action Taken                              |
|------|------------------|------------------|-------------------------------------------|
| 1    | 1                | 1                | Match found, move to next node (4).       |
| 2    | 4                | 4                | Match found, move to next node (2).       |
| 3    | 2                | 2                | Match found, move to next node (6).       |
| 4    | 6                | 6                | Match found, move to next node (8).       |
| 5    | 8                | -                | No more nodes in the subtree, fail match. |

In this example, the binary tree does not contain a path corresponding to the entire linked list (`1 -> 4 -> 2 -> 6 -> 8`), so we return `False`.

**Complexity**

1. **Time Complexity**:
   - In the worst case, we need to start a DFS from each node in the tree, and for each DFS, we may traverse up to the entire linked list.
   - If `n` is the number of nodes in the binary tree and `m` is the number of nodes in the linked list:
     - The DFS will be performed on each node in the binary tree.
     - In each DFS call, the maximum number of comparisons is `O(m)` if we traverse the entire linked list.
   - Thus, the overall time complexity is **O(n * m)**.

2. **Space Complexity**:
   - The space complexity depends on the depth of the recursion, which is proportional to the depth of the binary tree.
   - In the worst case, the tree can be fully unbalanced, giving a depth of `O(n)` for the recursion stack.
   - Therefore, the space complexity is **O(n)** for the binary tree recursion. Additionally, no extra space is required for storing values or lists beyond a few pointers.

_Explanation source: [original post](https://leetcode.com/problems/linked-list-in-binary-tree/solutions/5748536/)_

```java
import java.util.*;

public class Solution1367_LinkedListInBinaryTree_Approach1 {

    public boolean isSubPath(ListNode head, TreeNode root) {
        if (root == null) return false;
        return checkPath(root, head);
    }

    private boolean checkPath(TreeNode node, ListNode head) {
        if (node == null) return false;
        if (dfs(node, head)) return true; // If a matching path is found
        // Recursively check left and right subtrees
        return checkPath(node.left, head) || checkPath(node.right, head);
    }

    private boolean dfs(TreeNode node, ListNode head) {
        if (head == null) return true; // All nodes in the list matched
        if (node == null) return false; // Reached end of tree without matching all nodes
        if (node.val != head.val) return false; // Value mismatch
        return dfs(node.left, head.next) || dfs(node.right, head.next);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1367_LinkedListInBinaryTree_Approach2.java`](./Solution1367_LinkedListInBinaryTree_Approach2.java)

```java
import java.util.*;

public class Solution1367_LinkedListInBinaryTree_Approach2 {

    public boolean isSubPath(ListNode head, TreeNode root) {
        if (root == null) return false;

        Stack<TreeNode> nodes = new Stack<>();
        nodes.push(root);

        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();

            if (isMatch(node, head)) {
                return true;
            }

            if (node.left != null) {
                nodes.push(node.left);
            }
            if (node.right != null) {
                nodes.push(node.right);
            }
        }

        return false;
    }

    private boolean isMatch(TreeNode node, ListNode lst) {
        Stack<Map.Entry<TreeNode, ListNode>> s = new Stack<>();
        s.push(new HashMap.SimpleEntry<>(node, lst));

        while (!s.isEmpty()) {
            Map.Entry<TreeNode, ListNode> entry = s.pop();
            TreeNode currentNode = entry.getKey();
            ListNode currentList = entry.getValue();

            while (currentNode != null && currentList != null) {
                if (currentNode.val != currentList.val) {
                    break;
                }
                currentList = currentList.next;

                if (currentList != null) {
                    if (currentNode.left != null) {
                        s.push(
                            new HashMap.SimpleEntry<>(
                                currentNode.left,
                                currentList
                            )
                        );
                    }
                    if (currentNode.right != null) {
                        s.push(
                            new HashMap.SimpleEntry<>(
                                currentNode.right,
                                currentList
                            )
                        );
                    }
                    break;
                }
            }

            if (currentList == null) {
                return true;
            }
        }

        return false;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1367_LinkedListInBinaryTree_Approach3.java`](./Solution1367_LinkedListInBinaryTree_Approach3.java)

```java
import java.util.*;

public class Solution1367_LinkedListInBinaryTree_Approach3 {

    public boolean isSubPath(ListNode head, TreeNode root) {
        // Build the pattern and prefix table from the linked list
        List<Integer> pattern = new ArrayList<>();
        List<Integer> prefixTable = new ArrayList<>();
        pattern.add(head.val);
        prefixTable.add(0);
        int patternIndex = 0;
        head = head.next;

        while (head != null) {
            while (patternIndex > 0 && head.val != pattern.get(patternIndex)) {
                patternIndex = prefixTable.get(patternIndex - 1);
            }
            patternIndex += head.val == pattern.get(patternIndex) ? 1 : 0;
            pattern.add(head.val);
            prefixTable.add(patternIndex);
            head = head.next;
        }

        // Perform DFS to search for the pattern in the tree
        return searchInTree(root, 0, pattern, prefixTable);
    }

    private boolean searchInTree(
        TreeNode node,
        int patternIndex,
        List<Integer> pattern,
        List<Integer> prefixTable
    ) {
        if (node == null) return false;

        while (patternIndex > 0 && node.val != pattern.get(patternIndex)) {
            patternIndex = prefixTable.get(patternIndex - 1);
        }
        patternIndex += node.val == pattern.get(patternIndex) ? 1 : 0;

        // Check if the pattern is fully matched
        if (patternIndex == pattern.size()) return true;

        // Recursively search left and right subtrees
        return (
            searchInTree(node.left, patternIndex, pattern, prefixTable) ||
            searchInTree(node.right, patternIndex, pattern, prefixTable)
        );
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1367_LinkedListInBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1367_linked_list_in_binary_tree/java/Solution1367_LinkedListInBinaryTree_Approach1Test.java)
- [`Solution1367_LinkedListInBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1367_linked_list_in_binary_tree/java/Solution1367_LinkedListInBinaryTree_Approach2Test.java)
- [`Solution1367_LinkedListInBinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1367_linked_list_in_binary_tree/java/Solution1367_LinkedListInBinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

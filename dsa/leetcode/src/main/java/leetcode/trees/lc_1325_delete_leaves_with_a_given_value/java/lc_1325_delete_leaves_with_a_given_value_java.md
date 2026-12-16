<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1325 — Delete Leaves With a Given Value

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1325** | 🟡 Medium | Tree, Depth-First Search, Binary Tree | [`Solution1325_DeleteLeavesWithAGivenValue_Approach1.java`](./Solution1325_DeleteLeavesWithAGivenValue_Approach1.java) · [`Solution1325_DeleteLeavesWithAGivenValue_Approach2.java`](./Solution1325_DeleteLeavesWithAGivenValue_Approach2.java) | [Open Problem](https://leetcode.com/problems/delete-leaves-with-a-given-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary tree `root` and an integer `target`, delete all the **leaf nodes** with value `target`.

Note that once you delete a leaf node with value `target`**,** if its parent node becomes a leaf node and has the value `target`, it should also be deleted (you need to continue doing that until you cannot).

**Example 1:**

**![](./images/lc_1325_delete_leaves_with_a_given_value_img1.png)**
    
    
    **Input:** root = [1,2,3,2,null,2,4], target = 2
    **Output:** [1,null,3,null,4]
    **Explanation:** Leaf nodes in green with value (target = 2) are removed (Picture in left). 
    After removing, new nodes become leaf nodes with value (target = 2) (Picture in center).
    

**Example 2:**

**![](./images/lc_1325_delete_leaves_with_a_given_value_img2.png)**
    
    
    **Input:** root = [1,3,3,3,2], target = 3
    **Output:** [1,3,null,null,2]
    

**Example 3:**

**![](./images/lc_1325_delete_leaves_with_a_given_value_img3.png)**
    
    
    **Input:** root = [1,2,null,2,null,2], target = 2
    **Output:** [1]
    **Explanation:** Leaf nodes in green with value (target = 2) are removed at each step.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 3000]`.
  * `1 <= Node.val, target <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1325_DeleteLeavesWithAGivenValue_Approach1.java`](./Solution1325_DeleteLeavesWithAGivenValue_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**[Github Repo for Leetcode Solution](https://github.com/csiitian/leetcode-solution/tree/main)**

You should star this repo, if you really like this post. Because I have written for various questions.
**[Leetcode Group](https://www.instagram.com/direct/t/7028435050599250/)**

**[Subscribe to Our Channel ( Target 1k )](https://www.youtube.com/channel/UCuxmikkhqbmBOUVxf-61hxw)**

**Interviewer and Interviewee Discussion**

**Interviewer:** Let\'s discuss the problem about deleting leaf nodes in a binary tree. Given a binary tree and an integer `target`, we need to remove all the leaf nodes that have the value equal to `target`. If, after deletion, the parent nodes become leaves and also match the target, they should also be removed. The process continues until no more leaf nodes with the target value exist in the tree. How would you approach this problem?

**Interviewee:** To start with, I would consider a brute-force approach. We can perform a depth-first traversal and, each time, check if a node is a leaf node and whether its value matches the target. If it does, we remove it. We will also need to check the parent nodes and continue this process until no nodes are left that meet the criteria.

**Interviewer:** That sounds like a plan. Can you explain how you will remove a leaf node and also keep track of the parent nodes?

**Interviewee:** In a brute-force approach, during each traversal we can:
1. Check if a node is a leaf and its value is equal to the target.
2. If it is, we set the reference from its parent to `null`.
3. Perform depth-first traversal recursively to cover all nodes.
4. Repeat the above process starting from the root until there are no more deletions needed.

**Brute Force Solution: Time and Space Complexity**

**Interviewer:** That makes sense. What will be the time and space complexity for your approach?

**Interviewee:**
- **Time Complexity:** Each pass of traversal through the tree will take \\(O(n)\\) time, where \\(n\\) is the number of nodes in the tree. In the worst case, we might need to pass through the tree multiple times, close to \\(n\\) times, making the worst-case time complexity \\(O(n^2)\\).
- **Space Complexity:** The recursion stack will potentially go as deep as the height of the tree, which in the worst case (skewed tree) could be \\(n\\). Hence, the worst-case space complexity is \\(O(n)\\).

**Optimizing the Solution**

**Interviewer:** Can we optimize this approach further?

**Interviewee:**
One way to optimize is to handle the deletions in a single pass rather than multiple passes. We can modify our depth-first traversal to handle deletions seamlessly:
1. Traverse the tree using a post-order depth-first search.
2. At each node, first recursively process the left and right children.
3. After processing children, check if the node itself is now a leaf and needs to be deleted.

This way, each node is processed exactly once.

**Optimized Solution: Time and Space Complexity**

**Interviewer:** Great! What about the time and space complexity for this optimized approach?

**Interviewee:**
- **Time Complexity:** Every node is visited exactly once, making the time complexity \\(O(n)\\).
- **Space Complexity:** The space complexity remains \\(O(h)\\), where \\(h\\) is the height of the tree. In the worst case, it\'s \\(O(n)\\), but in balanced trees, it would be \\(O(\\log n)\\).

**Drawing Representation**

Here\'s a visual representation illustrating the deletion process:

Good illustration helps in visualizing the deletions happening step-by-step.

**Interviewer:** Great job! This looks efficient, and your visual explanation clarifies the approach very well.
Let\'s implement the optimized solution in each of the provided languages. We\'ll use a post-order traversal approach to handle deletions in a single pass.

**C++**

**Java**

**Python**

**Python3**

**C**

**C**

**JavaScript**

**TypeScript**

**PHP**

**Swift**

**Kotlin**

**Dart**

**Go**

**Ruby**

**Scala**

**Rust**

**Racket**

**Erlang**

**Elixir**

**Closing Statement**

**Interviewer:** Great job! In our session today, you tackled the problem of removing specific leaf nodes in a binary tree. You started with a brute-force approach and then optimized it using a post-order depth-first traversal to achieve deletions efficiently. You also explained the time and space complexity for each approach clearly. Finally, you implemented the optimized solution in multiple programming languages, demonstrating both the versatility of your solution and your coding proficiency across different environments. Keep practicing similar problems to sharpen your problem-solving skills further.

**Interviewee:** Thank you! This was a great exercise in dealing with tree structures and recursive algorithms. I\'ll definitely keep practicing similar types of problems to improve my understanding and efficiency.

**Similar Questions**

1. **Binary Tree Pruning:**
   - Given the root of a binary tree, where each node contains a `0` or a `1`, prune the tree so that subtrees containing only `0`s are removed.

2. **Delete Node in a BST:**
   - Given a root node reference of a BST and a key, delete the node with the given key in the BST. Return the root node reference of the possibly updated BST.

3. **Lowest Common Ancestor of a Binary Search Tree:**
   - Given a binary search tree (BST), find the lowest common ancestor of two given nodes in the BST.

4. **Inorder Successor in BST:**
   - Given a binary search tree and a node, find the in-order successor of that node in the BST.

5. **Find All the Lonely Nodes:**
   - In a binary tree, a lonely node is a node that is the only child of its parent. Return an array of all the lonely nodes in the tree.

These questions will help you enhance your understanding of tree data structures and the different operations that can be performed on them. Good luck with your continued learning!

_Explanation source: [original post](https://leetcode.com/problems/delete-leaves-with-a-given-value/solutions/5167692/)_

```java
import java.util.*;

public class Solution1325_DeleteLeavesWithAGivenValue_Approach1 {

    public TreeNode removeLeafNodes(TreeNode root, int target) {
        // Base case
        if (root == null) {
            return null;
        }

        // 1. Visit the left children
        root.left = removeLeafNodes(root.left, target);

        // 2. Visit the right children
        root.right = removeLeafNodes(root.right, target);

        // 3. Check if the current node is a leaf node and its value equals target
        if (root.left == null && root.right == null && root.val == target) {
            // Delete the node by returning null to the parent, effectively disconnecting it
            return null;
        }

        // Keep it untouched otherwise
        return root;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1325_DeleteLeavesWithAGivenValue_Approach2.java`](./Solution1325_DeleteLeavesWithAGivenValue_Approach2.java)

```java
import java.util.*;

public class Solution1325_DeleteLeavesWithAGivenValue_Approach2 {

    public TreeNode removeLeafNodes(TreeNode root, int target) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode currentNode = root, lastRightNode = null;

        while (!stack.isEmpty() || currentNode != null) {
            // Push left nodes to the stack until reaching the leftmost node.
            while (currentNode != null) {
                stack.push(currentNode);
                currentNode = currentNode.left;
            }

            // Access the top node on the stack without removing it.
            // This node is the current candidate for processing.
            currentNode = stack.peek();

            // Check if the current node has an unexplored right subtree.
            // If so, shift to the right subtree unless it's the subtree we just visited.
            if (
                currentNode.right != lastRightNode && currentNode.right != null
            ) {
                currentNode = currentNode.right;
                continue; // Continue in the while loop to push this new subtree's leftmost nodes.
            }

            // Remove the node from the stack, since we're about to process it.
            stack.pop();

            // If the node has no right subtree or the right subtree has already been visited,
            // then check if it is a leaf node with the target value.
            if (
                currentNode.right == null &&
                currentNode.left == null &&
                currentNode.val == target
            ) {
                // If the stack is empty after popping, it means the root was a target leaf node.
                if (stack.isEmpty()) {
                    return null; // The tree becomes empty as the root itself is removed.
                }

                // Identify the parent of the current node.
                TreeNode parent = stack.isEmpty() ? null : stack.peek();

                // Disconnect the current node from its parent.
                if (parent != null) {
                    if (parent.left == currentNode) {
                        parent.left = null; // If current is a left child, set the left pointer to null.
                    } else {
                        parent.right = null; // If current is a right child, set the right pointer to null.
                    }
                }
            }

            // Mark this node as visited by setting 'lastRightNode' to 'currentNode' before moving to the next iteration.
            lastRightNode = currentNode;
            // Reset 'currentNode' to null to ensure the next node from the stack is processed.
            currentNode = null;
        }
        return root; // Return the modified tree.
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1325_DeleteLeavesWithAGivenValue_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1325_delete_leaves_with_a_given_value/java/Solution1325_DeleteLeavesWithAGivenValue_Approach1Test.java)
- [`Solution1325_DeleteLeavesWithAGivenValue_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1325_delete_leaves_with_a_given_value/java/Solution1325_DeleteLeavesWithAGivenValue_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

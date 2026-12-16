<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #590 — N-ary Tree Postorder Traversal

### *Trees & Tries · Stack, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#590** | 🟢 Easy | Stack, Tree, Depth-First Search | [`Solution0590_NAryTreePostorderTraversal_Approach1.java`](./Solution0590_NAryTreePostorderTraversal_Approach1.java) · [`Solution0590_NAryTreePostorderTraversal_Approach2.java`](./Solution0590_NAryTreePostorderTraversal_Approach2.java) · [`Solution0590_NAryTreePostorderTraversal_Approach3.java`](./Solution0590_NAryTreePostorderTraversal_Approach3.java) | [Open Problem](https://leetcode.com/problems/n-ary-tree-postorder-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of an n-ary tree, return _the postorder traversal of its nodes' values_.

Nary-Tree input serialization is represented in their level order traversal. Each group of children is separated by the null value (See examples)

**Example 1:**

![](./images/lc_0590_n_ary_tree_postorder_traversal_img1.png)
    
    
    **Input:** root = [1,null,3,2,4,null,5,6]
    **Output:** [5,6,3,2,4,1]
    

**Example 2:**

![](./images/lc_0590_n_ary_tree_postorder_traversal_img2.png)
    
    
    **Input:** root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
    **Output:** [2,6,14,11,7,3,12,8,4,13,9,10,5,1]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `0 <= Node.val <= 10^4`
  * The height of the n-ary tree is less than or equal to `1000`.



**Follow up:** Recursive solution is trivial, could you do it iteratively?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0590_NAryTreePostorderTraversal_Approach1.java`](./Solution0590_NAryTreePostorderTraversal_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

---
***I Tried to explain this question in best possible way.. We Just Simply Try to traverse through every chil node for every node. For every languages other than C there is an advantage for having a for-each loop which directly retrievs the child nodes from every node.. Although in every Node type there is a array of nodes with number of array elements in it which is numChildren in C but in all other languages we can retrieve it via arr.length i.e why in all other languages int numChildren is not shown in Node definition.***

***Also Visit my N-ary PreOrder Tree Traversal helps you to learn better to tackle these types of trees.. Afterwards We can do Level-Order Traversal for N-ary tress***

***Q - 589*** https://leetcode.com/problems/n-ary-tree-preorder-traversal/solutions/5692438/easiest-faster-lesser-c-python3-java-c-python-c-explained-beats-100

***Q - 429*** https://leetcode.com/problems/n-ary-tree-level-order-traversal/solutions/5693741/easiestfaster-lesser-cpython3javacpythoncexplained-beats-100
---

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
     O(n)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
     O(n)

_Explanation source: [original post](https://leetcode.com/problems/n-ary-tree-postorder-traversal/solutions/5691837/)_

```java
import java.util.*;

public class Solution0590_NAryTreePostorderTraversal_Approach1 {

    public List<Integer> postorder(Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        traversePostorder(root, result);
        return result;
    }

    private void traversePostorder(
        Node currentNode,
        List<Integer> postorderList
    ) {
        if (currentNode == null) {
            return;
        }

        // First, visit all children
        for (Node childNode : currentNode.children) {
            traversePostorder(childNode, postorderList);
        }

        // Then, add the current node's value
        postorderList.add(currentNode.val);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0590_NAryTreePostorderTraversal_Approach2.java`](./Solution0590_NAryTreePostorderTraversal_Approach2.java)

```java
import java.util.*;

public class Solution0590_NAryTreePostorderTraversal_Approach2 {

    public List<Integer> postorder(Node root) {
        List<Integer> result = new ArrayList<>();

        // If the root is null, return the empty list
        if (root == null) return result;

        Stack<Node> stack = new Stack<>();
        stack.add(root);

        // Traverse the tree using the stack
        while (!stack.isEmpty()) {
            Node currentNode = stack.pop();

            result.add(currentNode.val);
            // Push all the children of the current node to the stack
            for (Node child : currentNode.children) stack.add(child);
        }

        // Reverse the result list to get the correct postorder traversal
        Collections.reverse(result);
        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0590_NAryTreePostorderTraversal_Approach3.java`](./Solution0590_NAryTreePostorderTraversal_Approach3.java)

```java
import java.util.*;

public class Solution0590_NAryTreePostorderTraversal_Approach3 {

    public List<Integer> postorder(Node root) {
        List<Integer> result = new ArrayList<>();

        // If the root is null, return the empty list
        if (root == null) return result;

        Stack<Node> nodeStack = new Stack<>(); // Stack for traversal
        Stack<Node> reverseStack = new Stack<>(); // Stack to reverse the order

        nodeStack.push(root);

        // Traverse the tree using the nodeStack
        while (!nodeStack.isEmpty()) {
            Node currentNode = nodeStack.pop();
            reverseStack.push(currentNode);

            // Push all the children of the current node to nodeStack
            for (Node child : currentNode.children) {
                nodeStack.push(child);
            }
        }

        // Pop nodes from reverseStack and add their values to the result list
        while (!reverseStack.isEmpty()) {
            Node currentNode = reverseStack.pop();
            result.add(currentNode.val);
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0590_NAryTreePostorderTraversal_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0590_n_ary_tree_postorder_traversal/java/Solution0590_NAryTreePostorderTraversal_Approach1Test.java)
- [`Solution0590_NAryTreePostorderTraversal_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0590_n_ary_tree_postorder_traversal/java/Solution0590_NAryTreePostorderTraversal_Approach2Test.java)
- [`Solution0590_NAryTreePostorderTraversal_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0590_n_ary_tree_postorder_traversal/java/Solution0590_NAryTreePostorderTraversal_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

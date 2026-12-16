<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #105 — Construct Binary Tree from Preorder and Inorder Traversal

### *Trees & Tries · Array, Hash Table, Divide and Conquer, Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#105** | 🟡 Medium | Array, Hash Table, Divide and Conquer, Tree, Binary Tree | [`Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach1.java`](./Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach1.java) · [`Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach2.java`](./Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach2.java) · [`Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach3.java`](./Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach3.java) | [Open Problem](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integer arrays `preorder` and `inorder` where `preorder` is the preorder traversal of a binary tree and `inorder` is the inorder traversal of the same tree, construct and return _the binary tree_.

**Example 1:**

![](./images/lc_0105_construct_binary_tree_from_preorder_and_inorder_traversal_img1.jpg)
    
    
    **Input:** preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
    **Output:** [3,9,20,null,null,15,7]
    

**Example 2:**
    
    
    **Input:** preorder = [-1], inorder = [-1]
    **Output:** [-1]
    

**Constraints:**

  * `1 <= preorder.length <= 3000`
  * `inorder.length == preorder.length`
  * `-3000 <= preorder[i], inorder[i] <= 3000`
  * `preorder` and `inorder` consist of **unique** values.
  * Each value of `inorder` also appears in `preorder`.
  * `preorder` is **guaranteed** to be the preorder traversal of the tree.
  * `inorder` is **guaranteed** to be the inorder traversal of the tree.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】2 solutions with O(n^2) and O(n) time — [`Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach1.java`](./Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach1.java)

#### 📝 Explanation

**Intuition**

Think about how we traverse a tree in preorder and inorder.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

I'll show you 2 ways to solve question.

**Solution 1**

There is a hint in `preorder` array, **because the first number(= 3) is definitely root node.**

---

⭐️ Points

- Where is `3` in `inorder` array?

We can find `3` at index `1` in `inorder` array, **that means left side of `3` in `inorder` array is all left nodes of `3` in the tree, because inorder traversal is like left, root and right.** We ususally find left nodes before we find root node.

I believe now you can guess. **All right numbers of `3` in `inorder` array should be all right nodes.**

Let's see how it works.

Now, let's say we created node `3` from `preorder` and `inorder` array(execute popleft `3` and find index from inorder, then create node `3`) and call the same function recursively.

In the solution code below, everytime we separate left side and right side in `inorder` array.

Execute

The next preorder number is `9`, so create a new node with `9`.

Now Let's create left and right side of `9`. First of all execute

Now inorder array is empty, so nothing will happen. Let's create right side of `9`. Execute

Nothing will happen. We finish creating left side of `3`. Let's create right side of `3`.

Execute

The right side of `3` is `20`, so popleft `20` from `preorder` array then create a new node with `20`.

- Where is `20` in `inorder` array?

We can find `20` at index `1` in `inorder` array, **that means 15 is left node of 20 and 7 is right node of 20, because inorder traversal is like left, root and right. In this case, 20 is root node of subtree(15, 20 and 7).**

Let's create left side of `20`. Execute

Create a new node with popleft `15`.

Let's create left and right of `15`. Execute

But nothing will happen because `inorder` array will be empty. Let me skip the explanation.

Then let's create right side of `20`.

Excecute

Let's create a new node with popleft `7`.

Let's create left and right side of `7`. Execute

But nothing will happen because `inorder` array will be empty. Let me skip the explanation.

Look at the last tree. That should be the tree we should return.
Let's see solution codes!😄

---

---

**Complexity**

- Time complexity: $$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n^2)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. Convert `preorder` List to Deque**

- **Explanation**: The `preorder` list is converted into a deque. A deque (double-ended queue) allows efficient popping of elements from the front, which is crucial because the algorithm needs to pop the next root node from the `preorder` list in each recursive call.

**2. Define the Recursive `build` Function**

- **Explanation**: The `build` function is defined to construct the tree recursively. It takes two parameters:
  - `preorder`: A deque containing the remaining nodes to be processed in preorder.
  - `inorder`: A list representing the current subtree's inorder traversal.

**3. Base Case: Check if `inorder` is Empty**

- **Explanation**: The base case checks if the `inorder` list is not empty. If it is empty, it means there are no more nodes to process, so the function will return `None` (implicitly, by not entering the block).

**4. Find the Root Node in `inorder`**

- **Explanation**: The next root node is obtained by popping the leftmost element from `preorder` (using `popleft()`). The index of this root node is then found in the `inorder` list using the `index()` function.
- The `idx` represents the position of the root node in the `inorder` list, which helps in dividing the list into left and right subtrees.

**5. Create the Root Node**

- **Explanation**: A new `TreeNode` is created with the value `inorder[idx]`. This node will be the root of the current subtree being processed.

**6. Recursively Build the Left Subtree**

- **Explanation**: The left subtree is constructed by recursively calling the `build` function. The left part of the `inorder` list (`inorder[:idx]`) represents the nodes in the left subtree.
- The preorder deque is passed along to the next recursive call, with the left subtree being built first.

**7. Recursively Build the Right Subtree**

- **Explanation**: The right subtree is constructed similarly by recursively calling the `build` function. The right part of the `inorder` list (`inorder[idx+1:]`) represents the nodes in the right subtree.

**8. Return the Constructed Tree**

- **Explanation**: The function returns the root of the current subtree, which has now been fully constructed with its left and right children.

**9. Initial Call to `build`**

- **Explanation**: The `buildTree` function returns the fully constructed binary tree. It starts the recursive construction by calling the `build` function with the full `preorder` deque and `inorder` list.

**Summary**

The algorithm reconstructs the binary tree by repeatedly selecting the root from the `preorder` list (by popping from the deque) and dividing the `inorder` list into left and right subtrees based on the position of that root. It recursively constructs the tree by handling the left subtree first, then the right subtree, eventually returning the fully built tree.

---

**Solution 2**

Solution 1 is $$O(n^2)$$ time. Let me improve it.

Problem of solution 1 is that we iterate through all numbers to find the target index with this code.

That's why we create mapping of key and value in `inorder` array with `HashMap` before we start recursion, so that we can access the target index with $$O(1)$$ time instead of $$O(n)$$ time.

**How can we create left and right of tree?**

Everytime we create a new node with a number from `preorder` array. That should be root node of each subtree, **because in preorder, we traverse the tree like root, left and right**. So let's say `middle`(= root).

To create left and right side of tree, we use two pointers, let's say `start` and `end`.

---

⭐️ Points

`start` and `end` specify the range of the current subtree in the `inorder` list. Within this range, the root node is determined, and its index is used to recursively set the ranges for the left and right subtrees.

---

Let's see how it works.

As I told you, left side of `3` is left nodes in the tree, so when we create left side of the tree, we move `end pointer` to `middle - 1` On the other hand when we create right side of the tree, we move `start pointer` to `middle + 1`.

In the solution code

First of all, create a new node with middle number which is `3`.

After that, let's create left side of `3`. Execute

We stop if we meet this condition `start > end`. Now they are the same, so continue. The next `middle` is `9` in `inorder` array. Create a new node with `9`.

Let's create left side of `9`. Execute

Now, we should stop because we break `start > end`.

Let's create right side of `9` but nothing will happen. Execute this and the pointers should be

Now we finish creating all nodes of `3`.

Let's create right side of `3`, we have to go back to `inorder` array when middle is `3`.

We executed popleft `3` and `9` to create left node, so `preorder` array is now `[20,15,7]`. Then execute

The next middle number is `20`, so create a new node with `20`.

Then try to create left side of `20`. I hope you already understood my strategy. Left side of middle is left side of subtree. In this case, `15` is left side of `20` and `7` is right side of `20`. Let's move on the left side. Execute

We don't meet `start > end`, so we continue. The next middle is `15`, so create a new node with `15`.

After that, we try to create left and right of `15` but nothing will happen. Let me skip the explanation.

Let's create right side of `20`.

Execute

We don't meet `start > end`, so the next middle number should be `7`. Create a new node with `7`.

Then try to create left and right side of `7` but nothing will happen because we break `start > end`. Let me skip the explanation.

Look at the last tree. we successfully created the tree we should return.
Let's see solution codes!😄

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Stey by Step Algorithm**

**1. Initialize the Mapping**

**Explanation:**
- Create a dictionary `mapping` to store the index of each value from the `inorder` list.
- Iterate through the `inorder` list and populate `mapping` such that each key is a node value and the value is its index in the `inorder` list. This helps in quickly finding the root's position in the `inorder` list.

**2. Convert Preorder List to Deque**

**Explanation:**
- Convert the `preorder` list into a `deque` (double-ended queue) for efficient popping of elements from the left. This is important because the `preorder` list is processed in a first-in-first-out manner for the root nodes.

**3. Define the Recursive Build Function**

**Explanation:**
- **Base Case:** `if start > end: return None`
  - If the current range is invalid (i.e., the start index exceeds the end index), return `None`. This indicates no subtree exists for this range.

- **Create Root Node:** `root = TreeNode(preorder.popleft())`
  - Create a new `TreeNode` using the next value from the `preorder` deque, which represents the root of the current subtree.

- **Find Root's Index:** `mid = mapping[root.val]`
  - Use the `mapping` dictionary to find the index of the root value in the `inorder` list. This index helps in dividing the `inorder` list into left and right subtrees.

- **Build Left Subtree:** `root.left = build(start, mid - 1)`
  - Recursively build the left subtree using the range from `start` to `mid - 1` in the `inorder` list.

- **Build Right Subtree:** `root.right = build(mid + 1, end)`
  - Recursively build the right subtree using the range from `mid + 1` to `end` in the `inorder` list.

- **Return Root Node:** `return root`
  - Return the constructed root node of the current subtree.

**4. Initiate the Tree Building Process**

**Explanation:**
- Call the `build` function with the initial range covering the entire `inorder` list (from `0` to `len(preorder) - 1`).
- This call starts the recursive process of constructing the entire binary tree from the given `preorder` and `inorder` lists.

---

Thank you for reading my post.

⭐️ Other tree problem - #98 Validate Binary Search Tree

_Explanation source: [original post](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/solutions/6744135/)_

```java
import java.util.*;

public class Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach1 {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Deque<Integer> preorderQueue = new ArrayDeque<>();
        for (int val : preorder) {
            preorderQueue.offer(val);
        }

        return build(preorderQueue, inorder);        
    }

    private TreeNode build(Deque<Integer> preorder, int[] inorder) {
        if (inorder.length > 0) {
            int idx = indexOf(inorder, preorder.poll());
            TreeNode root = new TreeNode(inorder[idx]);

            root.left = build(preorder, Arrays.copyOfRange(inorder, 0, idx));
            root.right = build(preorder, Arrays.copyOfRange(inorder, idx + 1, inorder.length));

            return root;
        }
        return null;
    }

    private int indexOf(int[] arr, int value) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                return i;
            }
        }
        return -1; // shouldn't happen with valid input
    }    
}
```

### 💡 Approach 2: [Beats 95.89%🔥] | Beginner Friendly Solution🚀| Java, Python, C++, JavaScript — [`Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach2.java`](./Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

To build the binary tree:

* **Preorder** gives the **root first**, so we process elements from `preorder` in order.
* **Inorder** helps us **split the tree** into left and right subtrees based on the root's position.

So, the first element from `preorder` is the root. Find its index in `inorder` to know where left and right subtrees start and end. Recur for both parts.

---

**🧩 Approach**

* Store `inorder` values and their indices in a map for **O(1) lookup**.
* Maintain a global `index` to track the current root in `preorder`.
* Use recursion (`helper`) with `start` and `end` to define the current subtree range.
* At each step:

  * Pick the root from `preorder[index]`.
  * Find its position in `inorder` to divide into left and right.
  * Recurse on left and right subtrees.

---

**📊 Complexity**

* Time complexity: $O(n)$ — Each node is processed once.
* Space complexity: $O(n)$ — For hashmap and recursion stack.

---

---

**✅ Code**

_Explanation source: [original post](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/solutions/7017307/)_

```java
import java.util.*;

// Java implementation
public class Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach2 {
    int index = 0; // tracks position in preorder

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i); // map inorder value to its index
        }
        return helper(preorder, 0, inorder.length - 1, map);
    }

    private TreeNode helper(int[] preorder, int start, int end, HashMap<Integer, Integer> map) {
        if (start > end) return null;

        int rootVal = preorder[index++];
        TreeNode node = new TreeNode(rootVal);

        int inorderIndex = map.get(rootVal);

        node.left = helper(preorder, start, inorderIndex - 1, map);
        node.right = helper(preorder, inorderIndex + 1, end, map);

        return node;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach3.java`](./Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach3.java)

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
public class Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach3 {

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder.length == 0 || inorder.length == 0) return null;

        TreeNode root = new TreeNode(preorder[0]);
        int mid = 0;
        for (int i = 0; i < inorder.length; i++) {
            if (preorder[0] == inorder[i]) mid = i;
        }

        root.left =
            buildTree(
                Arrays.copyOfRange(preorder, 1, mid + 1),
                Arrays.copyOfRange(inorder, 0, mid)
            );
        root.right =
            buildTree(
                Arrays.copyOfRange(preorder, mid + 1, preorder.length),
                Arrays.copyOfRange(inorder, mid + 1, inorder.length)
            );

        return root;
    }
}

// Solution without using Array copies
class Solution {

    Map<Integer, Integer> inorderPositions = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder.length < 1 || inorder.length < 1) return null;

        for (int i = 0; i < inorder.length; i++) {
            inorderPositions.put(inorder[i], i);
        }

        return builder(preorder, 0, 0, inorder.length - 1);
    }

    public TreeNode builder(
        int[] preorder,
        int preorderIndex,
        int inorderLow,
        int inorderHigh
    ) {
        if (
            preorderIndex > preorder.length - 1 || inorderLow > inorderHigh
        ) return null;

        int currentVal = preorder[preorderIndex];
        TreeNode n = new TreeNode(currentVal);
        int mid = inorderPositions.get(currentVal);

        n.left = builder(preorder, preorderIndex + 1, inorderLow, mid - 1);
        n.right =
            builder(
                preorder,
                preorderIndex + (mid - inorderLow) + 1,
                mid + 1,
                inorderHigh
            );

        return n;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0105_construct_binary_tree_from_preorder_and_inorder_traversal/java/Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach1Test.java)
- [`Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0105_construct_binary_tree_from_preorder_and_inorder_traversal/java/Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach2Test.java)
- [`Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0105_construct_binary_tree_from_preorder_and_inorder_traversal/java/Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

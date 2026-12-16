<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #173 — Binary Search Tree Iterator

### *Trees & Tries · Stack, Tree, Design, Binary Search Tree, Binary Tree, Iterator*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#173** | 🟡 Medium | Stack, Tree, Design, Binary Search Tree, Binary Tree, Iterator | [`Solution0173_BinarySearchTreeIterator.java`](./Solution0173_BinarySearchTreeIterator.java) | [Open Problem](https://leetcode.com/problems/binary-search-tree-iterator/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Implement the `BSTIterator` class that represents an iterator over the **[in-order traversal](https://en.wikipedia.org/wiki/Tree_traversal#In-order_\(LNR\))** of a binary search tree (BST):

  * `BSTIterator(TreeNode root)` Initializes an object of the `BSTIterator` class. The `root` of the BST is given as part of the constructor. The pointer should be initialized to a non-existent number smaller than any element in the BST.
  * `boolean hasNext()` Returns `true` if there exists a number in the traversal to the right of the pointer, otherwise returns `false`.
  * `int next()` Moves the pointer to the right, then returns the number at the pointer.



Notice that by initializing the pointer to a non-existent smallest number, the first call to `next()` will return the smallest element in the BST.

You may assume that `next()` calls will always be valid. That is, there will be at least a next number in the in-order traversal when `next()` is called.

**Example 1:**

![](./images/lc_0173_binary_search_tree_iterator_img1.png)
    
    
    **Input**
    ["BSTIterator", "next", "next", "hasNext", "next", "hasNext", "next", "hasNext", "next", "hasNext"]
    [[[7, 3, 15, null, null, 9, 20]], [], [], [], [], [], [], [], [], []]
    **Output**
    [null, 3, 7, true, 9, true, 15, true, 20, false]
    
    **Explanation**
    BSTIterator bSTIterator = new BSTIterator([7, 3, 15, null, null, 9, 20]);
    bSTIterator.next();    // return 3
    bSTIterator.next();    // return 7
    bSTIterator.hasNext(); // return True
    bSTIterator.next();    // return 9
    bSTIterator.hasNext(); // return True
    bSTIterator.next();    // return 15
    bSTIterator.hasNext(); // return True
    bSTIterator.next();    // return 20
    bSTIterator.hasNext(); // return False
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^5]`.
  * `0 <= Node.val <= 10^6`
  * At most `10^5` calls will be made to `hasNext`, and `next`.



**Follow up:**

  * Could you implement `next()` and `hasNext()` to run in average `O(1)` time and use `O(h)` memory, where `h` is the height of the tree?

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0173_BinarySearchTreeIterator.java`](./Solution0173_BinarySearchTreeIterator.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

I use Stack to store directed left children from root.
When next() be called, I just pop one element and process its right child as new root.
The code is pretty straightforward.

So this can satisfy O(h) memory, hasNext() in O(1) time,
But next() is O(h) time.

I can't find a solution that can satisfy both next() in O(1) time, space in O(h).

Java:

    public class BSTIterator {
        private Stack<TreeNode> stack = new Stack<TreeNode>();

        public BSTIterator(TreeNode root) {
            pushAll(root);
        }

        /** @return whether we have a next smallest number */
        public boolean hasNext() {
            return !stack.isEmpty();
        }

        /** @return the next smallest number */
        public int next() {
            TreeNode tmpNode = stack.pop();
            pushAll(tmpNode.right);
            return tmpNode.val;
        }

        private void pushAll(TreeNode node) {
            for (; node != null; stack.push(node), node = node.left);
        }
    }

C++:

    class BSTIterator {
        stack<TreeNode *> myStack;
    public:
        BSTIterator(TreeNode *root) {
            pushAll(root);
        }

        /** @return whether we have a next smallest number */
        bool hasNext() {
            return !myStack.empty();
        }

        /** @return the next smallest number */
        int next() {
            TreeNode *tmpNode = myStack.top();
            myStack.pop();
            pushAll(tmpNode->right);
            return tmpNode->val;
        }

    private:
        void pushAll(TreeNode *node) {
            for (; node != NULL; myStack.push(node), node = node->left);
        }
    };

Python:

    class BSTIterator:
**@param root, a binary search tree's root node**

        def __init__(self, root):
            self.stack = list()
            self.pushAll(root)

**@return a boolean, whether we have a next smallest number**

        def hasNext(self):
            return self.stack

**@return an integer, the next smallest number**

        def next(self):
            tmpNode = self.stack.pop()
            self.pushAll(tmpNode.right)
            return tmpNode.val

        def pushAll(self, node):
            while node is not None:
                self.stack.append(node)
                node = node.left

_Explanation source: [original post](https://leetcode.com/problems/binary-search-tree-iterator/solutions/52525/)_

```java
import java.util.*;

public class Solution0173_BinarySearchTreeIterator {
    class BSTIterator {
    
        TreeNode iterator;
        Queue<Integer> traversal;
    
        public BSTIterator(TreeNode root) {
            iterator = root;
            traversal = new ArrayDeque<>();
            fillStack(iterator);
        }
    
        public void fillStack(TreeNode iterator){
            if (iterator.left != null) {
                fillStack(iterator.left);
            }
            traversal.add(iterator.val);
            if (iterator.right != null) {
                fillStack(iterator.right);
            }
        }
    
        public int next() {
            while (!traversal.isEmpty()) {
                return traversal.poll();
            }
            return -1;
        }
    
        public boolean hasNext() {
            return !traversal.isEmpty();
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0173_BinarySearchTreeIteratorTest.java`](../../../../../../test/java/leetcode/trees/lc_0173_binary_search_tree_iterator/java/Solution0173_BinarySearchTreeIteratorTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

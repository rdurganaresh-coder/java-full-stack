[← Back to topic](../../binary_search_tree_README.md)

# A Program To Check If A Binary Tree Is Bst Or Not (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/a-program-to-check-if-a-binary-tree-is-bst-or-not/](https://www.geeksforgeeks.org/a-program-to-check-if-a-binary-tree-is-bst-or-not/)

---

Given the ****root**** of a binary tree, check whether it is a Binary Search Tree (BST) or not. A binary tree is considered a BST if it satisfies the following properties:

  * All nodes in the left subtree of a node have values less than the node's value.
  * All nodes in the right subtree of a node have values greater than the node's value.
  * Both the left and right subtrees are also Binary Search Trees.

Return true if the given binary tree is a BST; otherwise, return false.

****Examples:****

> ****Input:****
> 
> ![420046837](../java/images/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not_diagram_1.webp)
> 
> ****Output:**** false  
> ****Explanation:**** In the right subtree of node 10, all values must be greater than 10, but 9 < 10\. Hence, the tree is not a BST.
> 
> ![420046836](../java/images/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not_diagram_2.webp)
> 
> ****Output:**** true  
> ****Explanation:**** Every node satisfies the BST property. Hence, the given binary tree is a valid BST.

[Try It Yourself![redirect icon](../java/images/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not_diagram_3.svg)](https://www.geeksforgeeks.org/problems/check-for-bst/1)

Table of Content

  * Using Specified range of Min and Max Values - O(n) Time and O(h) Space
  * Using Inorder Traversal - O(n) Time and O(h) Space
  * Using Morris Traversal - O(n) Time and O(1) Space

### Using Specified range of Min and Max Values - O(n) Time and O(h) Space

> The idea is to maintain a valid range (min, max) for every node. Initially, the root node can have any value within the range (-∞, +∞). 
> 
> While traversing the tree, update the valid range for each subtree. 
> 
>   * For the left subtree, the upper bound becomes the current node's value. 
>   * For the right subtree, the lower bound becomes the current node's value. 
> 

> 
> If any node lies outside its valid range, the tree is not a BST. If all nodes satisfy their respective ranges, the binary tree is a valid BST.

  

  
**Output**

###  Using Inorder Traversal - O(n) Time and O(h) Space

> The idea is based on the property that the[ inorder traversal ](https://www.geeksforgeeks.org/dsa/inorder-traversal-of-binary-tree/)of a Binary Search Tree (BST) always visits nodes in strictly increasing order. 
> 
> Perform an inorder traversal of the given binary tree while keeping track of the previously visited node. If the value of the current node is not greater than the previous node's value at any point, the tree is not a BST. 
> 
> If all the visited values are in strictly increasing order, the binary tree is a valid BST.

  
**Output**

###  Using Morris Traversal - O(n) Time and O(1) Space

> The idea is to perform an inorder traversal without using recursion or a stack. 
> 
> [Morris Traversal ](https://www.geeksforgeeks.org/dsa/inorder-tree-traversal-without-recursion-and-without-stack/)temporarily creates links between nodes so that the tree can be traversed using constant extra space. During the traversal, keep track of the previously visited node. 
> 
> If the value of the current node is not greater than the previous node's value, the tree is not a BST. Otherwise, if all the nodes are visited in strictly increasing order, the binary tree is a valid BST. 
> 
> After visiting a node, all the temporary links are removed, restoring the original tree.

  
**Output**

---

## Python Solutions

### Approach 1 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1.py`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1.py)

```python
# Given the root of a binary tree, check whether it is a Binary Search Tree (BST) or not. A binary
# tree is considered a BST if it satisfies the following properties:
# All nodes in the left subtree of a node have values less than the node's value.
# All nodes in the right subtree of a node have values greater than the node's value.
# Both the left and right subtrees are also Binary Search Trees.
# Return true if the given binary tree is a BST; otherwise, return false.
# Examples:
# Input:
# Output: falseExplanation: In the right subtree of node 10, all values must be greater than 10, but 9
# < 10. Hence, the tree is not a BST.
# Output: trueExplanation: Every node satisfies the BST property. Hence, the given binary tree is a
# valid BST.
# Table of Content
# Using Specified range of Min and Max Values - O(n) Time and O(h) Space
# Using Inorder Traversal - O(n) Time and O(h) Space
# Using Morris Traversal - O(n) Time and O(1) Space

# Node structure
class Node:
    def __init__(self, value):
        self.data = value
        self.left = None
        self.right = None

# Helper function to check if a tree is
# BST within a given range
def isBstUtil(node, min_val, max_val):
    if node is None:
        return True

    # If the current node's data 
    # is not in the valid range, return false
    if node.data < min_val or node.data > max_val:
        return False

    # Recursively check the left and 
    # right subtrees with updated ranges
    return (isBstUtil(node.left, min_val, node.data - 1) and
            isBstUtil(node.right, node.data + 1, max_val))

# Function to check if the entire binary tree is a BST
def isBST(root):
    return isBstUtil(root, float('-inf'), float('inf'))

if __name__ == "__main__":

    # Create a sample binary tree
    #     10
    #    /  \
    #   5    20
    #        / \
    #       9   25

    root = Node(10)
    root.left = Node(5)
    root.right = Node(20)
    root.right.left = Node(9)
    root.right.right = Node(25)

    if isBST(root):
        print("true")
    else:
        print("false")
```

### Approach 2 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach2.py`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach2.py)

```python
# Given the root of a binary tree, check whether it is a Binary Search Tree (BST) or not. A binary
# tree is considered a BST if it satisfies the following properties:
# All nodes in the left subtree of a node have values less than the node's value.
# All nodes in the right subtree of a node have values greater than the node's value.
# Both the left and right subtrees are also Binary Search Trees.
# Return true if the given binary tree is a BST; otherwise, return false.
# Examples:
# Input:
# Output: falseExplanation: In the right subtree of node 10, all values must be greater than 10, but 9
# < 10. Hence, the tree is not a BST.
# Output: trueExplanation: Every node satisfies the BST property. Hence, the given binary tree is a
# valid BST.
# Table of Content
# Using Specified range of Min and Max Values - O(n) Time and O(h) Space
# Using Inorder Traversal - O(n) Time and O(h) Space
# Using Morris Traversal - O(n) Time and O(1) Space

# Node structure
class Node:
    def __init__(self, value):
        self.data = value
        self.left = None
        self.right = None

# Recursive Function for inorder traversal
def inorder(root, prev):
    if root is None:
        return True

    # Recursively check the left subtree
    if not inorder(root.left, prev):
        return False

    # Check the current node value 
    # against the previous value
    if prev[0] >= root.data:
        return False

    prev[0] = root.data

    # Recursively check the right subtree
    return inorder(root.right, prev)

# Function to check if the entire binary tree is a BST
def isBST(root):
    prev = [float('-inf')]
    return inorder(root, prev)

if __name__ == "__main__":

    # Create a sample binary tree
    #     10
    #    /  \
    #   5    20
    #        / \
    #       9   25

    root = Node(10)
    root.left = Node(5)
    root.right = Node(20)
    root.right.left = Node(9)
    root.right.right = Node(25)

    if isBST(root):
        print("true")
    else:
        print("false")
```

### Approach 3 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach3.py`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach3.py)

```python
# Given the root of a binary tree, check whether it is a Binary Search Tree (BST) or not. A binary
# tree is considered a BST if it satisfies the following properties:
# All nodes in the left subtree of a node have values less than the node's value.
# All nodes in the right subtree of a node have values greater than the node's value.
# Both the left and right subtrees are also Binary Search Trees.
# Return true if the given binary tree is a BST; otherwise, return false.
# Examples:
# Input:
# Output: falseExplanation: In the right subtree of node 10, all values must be greater than 10, but 9
# < 10. Hence, the tree is not a BST.
# Output: trueExplanation: Every node satisfies the BST property. Hence, the given binary tree is a
# valid BST.
# Table of Content
# Using Specified range of Min and Max Values - O(n) Time and O(h) Space
# Using Inorder Traversal - O(n) Time and O(h) Space
# Using Morris Traversal - O(n) Time and O(1) Space

# Node structure
class Node:
    def __init__(self, value):
        self.data = value
        self.left = None
        self.right = None

#  Function to check if the binary tree 
#  is a BST using Morris Traversal
def isBST(root):
    curr = root
    prevValue = float('-inf') 

    while curr:
        if curr.left is None:
            if curr.data <= prevValue:

                # Not in ascending order
                return False
            prevValue = curr.data
            curr = curr.right
        else:

            # Find the inorder predecessor of curr
            pre = curr.left
            while pre.right and pre.right != curr:
                pre = pre.right

            if pre.right is None:

                # Create a temporary 
                # thread to the curr node
                pre.right = curr
                curr = curr.left
            else:
                pre.right = None

                if curr.data <= prevValue:

                    # Not in ascending order
                    return False
                prevValue = curr.data
                curr = curr.right

    return True

if __name__ == "__main__":

    # Create a sample binary tree
    #     10
    #    /  \
    #   5    20
    #        / \
    #       9   25

    root = Node(10)
    root.left = Node(5)
    root.right = Node(20)
    root.right.left = Node(9)
    root.right.right = Node(25)

    if isBST(root):
        print("true")
    else:
        print("false")
```

## Tests

- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1_test.py`](../../../../../../test/python/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1_test.py)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach2_test.py`](../../../../../../test/python/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach2_test.py)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach3_test.py`](../../../../../../test/python/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach3_test.py)

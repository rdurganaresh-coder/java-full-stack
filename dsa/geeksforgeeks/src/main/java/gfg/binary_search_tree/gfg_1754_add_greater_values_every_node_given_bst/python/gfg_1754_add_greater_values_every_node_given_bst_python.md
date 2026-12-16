[← Back to topic](../../binary_search_tree_README.md)

# Add Greater Values Every Node Given Bst (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/add-greater-values-every-node-given-bst/](https://www.geeksforgeeks.org/add-greater-values-every-node-given-bst/)

---

Given a Binary Search Tree (BST), the task is to modify it so that all greater and equal values in the given BST are added to every node. 

****Examples:****

> ****Input:****
> 
> ![Add-all-greater-values-to-every-node-in-a-given-BST](../java/images/gfg_1754_add_greater_values_every_node_given_bst_diagram_1.webp)
> 
> ****Output:****
> 
> ![Add-all-greater-values-to-every-node-in-a-given-BST-2](../java/images/gfg_1754_add_greater_values_every_node_given_bst_diagram_2.webp)
> 
>   
> ****Explanation:**** The above tree represents the greater sum tree where each node contains the sum of all nodes greater than or equal to that node in original tree.
> 
>   * The root node 50 becomes 260 (sum of 50 + 60 + 70 + 80).
>   * The left child of 50 becomes 330 (sum of 30 + 40 + 50 + 60 + 70 + 80).
>   * The right child of 50 becomes 150 (70 + 80) and so on.
> 

[Try It Yourself![redirect icon](../java/images/gfg_1754_add_greater_values_every_node_given_bst_diagram_3.svg)](https://www.geeksforgeeks.org/problems/add-all-greater-values-to-every-node-in-a-bst/1)

Table of Content

  * [Naive Approach] Sum for Each Node - O(n^2) Time and O(n) Space
  * [Expected Approach] Using Single Traversal – O(n) Time and O(h) Space

### [Naive Approach] Sum for Each Node - O(n^2) Time and O(n) Space

> The idea is to traverse the binary tree and for each node, find the sum of all greater than or equal to it. As we traverse, we compute these sums and replace the current node’s value with the corresponding sum.

This method doesn’t require the tree to be a BST. Following are the steps:

  * Traverse node by node (in-order, pre-order, etc.).
  * For each node, find all the nodes greater than equal to the current node and sum their values. Store all these sums.
  * Replace each node’s value with its corresponding sum by traversing in the same order as in Step 1.

Below is the implementation of the above approach:

  
**Output**

****Note:**** Since this approach runs in****O(n********2********)**** this will give****TLE,**** so we need to think of a more ****efficient approach.****

### [Expected Approach] Using Single Traversal – O(n) Time and O(h) Space

> The idea is to traverse the tree in reverse in-order (right -> root -> left) while keeping a running sum of all previously visited nodes. 
> 
> The value of each node is updated to this running sum, which ensure that each node contains the sum of all nodes greater than equal to it.

  
**Output**

---

## Python Solutions

### Approach 1 — [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach1.py`](./Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach1.py)

```python
# Given a Binary Search Tree (BST), the task is to modify it so that all greater and equal values in
# the given BST are added to every node.
# Examples:
# Input:
# Output:
# Explanation: The above tree represents the greater sum tree where each node contains the sum of all
# nodes greater than or equal to that node in original tree.
# The root node 50  becomes 260 (sum of 50 + 60 + 70 + 80).
# The left child of 50 becomes 330 (sum of 30 + 40 + 50 + 60 + 70 + 80).
# The right child of 50 becomes 150 (70 + 80) and so on.
# Table of Content
# [Naive Approach] Sum for Each Node - O(n^2) Time and O(n) Space
# [Expected Approach] Using Single Traversal - O(n) Time and O(h) Space

# Python program to transform a BST
# to sum tree

class Node:
    def __init__(self, value):
        self.data = value
        self.left = None
        self.right = None

# Function to find nodes having greater 
# value than current node.
def findGreaterNodes(root, curr, map):
    if root is None:
        return

    # if value is greater than equal to node, 
    # then increment it in the map
    if root.data >= curr.data:
        map[curr] += root.data

    findGreaterNodes(root.left, curr, map)
    findGreaterNodes(root.right, curr, map)

def transformToGreaterSumTree(curr, root, map):
    if curr is None:
        return

    # Find all nodes greater than current node
    map[curr] = 0
    findGreaterNodes(root, curr, map)

    # Recursively check for left and right subtree.
    transformToGreaterSumTree(curr.left, root, map)
    transformToGreaterSumTree(curr.right, root, map)

# Function to update value of each node.
def preOrderTrav(root, map):
    if root is None:
        return

    root.data = map.get(root, root.data)

    preOrderTrav(root.left, map)
    preOrderTrav(root.right, map)

def transformTree(root):

    # map to store greater sum for each node.
    map = {}
    transformToGreaterSumTree(root, root, map)

    # update the value of nodes
    preOrderTrav(root, map)

    return root

def inorder(root):
    if root is None:
        return
    inorder(root.left)
    print(root.data, end=" ")
    inorder(root.right)

if __name__ == "__main__":

    # Representation of input binary tree:
    #           50
    #         /    \
    #        30    70
    #      /  \    / \  
    #     20  40  60  80
    root = Node(50)
    root.left = Node(30)
    root.right = Node(70)
    root.left.left = Node(20)
    root.left.right = Node(40)
    root.right.left = Node(60)
    root.right.right = Node(80)

    root = transformTree(root)
    inorder(root)
```

### Approach 2 — [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach2.py`](./Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach2.py)

```python
# Given a Binary Search Tree (BST), the task is to modify it so that all greater and equal values in
# the given BST are added to every node.
# Examples:
# Input:
# Output:
# Explanation: The above tree represents the greater sum tree where each node contains the sum of all
# nodes greater than or equal to that node in original tree.
# The root node 50  becomes 260 (sum of 50 + 60 + 70 + 80).
# The left child of 50 becomes 330 (sum of 30 + 40 + 50 + 60 + 70 + 80).
# The right child of 50 becomes 150 (70 + 80) and so on.
# Table of Content
# [Naive Approach] Sum for Each Node - O(n^2) Time and O(n) Space
# [Expected Approach] Using Single Traversal - O(n) Time and O(h) Space

# Python program to transform a 
# BST to sum tree
class Node:
    def __init__(self, value):
        self.data = value
        self.left = None
        self.right = None

def transformToGreaterSumTree(root, sum):
    if root is None:
        return

    # Traverse the right subtree first
    # (larger values)
    transformToGreaterSumTree(root.right, sum)

    # Update the sum and the current node's value
    sum[0] += root.data
    root.data = sum[0]

    # Traverse the left subtree (smaller values)
    transformToGreaterSumTree(root.left, sum)

def transformTree(root):

      # Initialize the cumulative sum
    sum = [0]  
    transformToGreaterSumTree(root, sum)
    return root

def inorder(root):
    if root is None:
        return
    inorder(root.left)
    print(root.data, end=" ")
    inorder(root.right)

if __name__ == "__main__":

    # Representation of input binary tree:
    #           50
    #         /    \
    #        30    70
    #      /  \     / \  
    #     20  40  60  80
    root = Node(50)
    root.left = Node(30)
    root.right = Node(70)
    root.left.left = Node(20)
    root.left.right = Node(40)
    root.right.left = Node(60)
    root.right.right = Node(80)

    root = transformTree(root)
    inorder(root)
```

## Tests

- [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach1_test.py`](../../../../../../test/python/binary_search_tree/gfg_1754_add_greater_values_every_node_given_bst/Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach1_test.py)
- [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach2_test.py`](../../../../../../test/python/binary_search_tree/gfg_1754_add_greater_values_every_node_given_bst/Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach2_test.py)

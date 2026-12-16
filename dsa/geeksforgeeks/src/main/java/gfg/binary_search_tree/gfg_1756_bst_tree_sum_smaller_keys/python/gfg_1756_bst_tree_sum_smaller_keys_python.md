[← Back to topic](../../binary_search_tree_README.md)

# Bst Tree Sum Smaller Keys (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/bst-tree-sum-smaller-keys/](https://www.geeksforgeeks.org/bst-tree-sum-smaller-keys/)

---

Given a ****Binary Search Tree****(BST), convert it to a Binary Tree such that every ****key**** of the original BST is changed to a key plus the ****sum**** of all ****smaller keys**** in BST.

****Examples:****

> ****Input**** :
> 
> ![BST-to-a-Tree-with-sum-of-all-smaller-keys](../java/images/gfg_1756_bst_tree_sum_smaller_keys_diagram_1.webp)
> 
> ****Output:****
> 
> ![BST-to-a-Tree-with-sum-of-all-smaller-keys-2](../java/images/gfg_1756_bst_tree_sum_smaller_keys_diagram_2.webp)
> 
>   
> ****Explanation:**** Every key of the original BST is changed to a key plus the sum of all smaller keys in BST.

****Approach:****

> The idea is to use [recursion ](https://www.geeksforgeeks.org/dsa/introduction-to-recursion-2/)to traverse the tree in ****inorder**** manner while keeping a ****running sum**** of all ****previously**** visited nodes. The value of each node is updated to this running sum, which ensure that each node contains the sum of all nodes less than or equal to it.

Below is the implementation of the above approach: 

  
**Output**

****Time Complexity:**** O(n), where****n**** is the number of nodes in given Binary Tree, as it does a simple traversal of the tree.  
****Auxiliary Space**** : ******** O(h), where ****h**** is the height of tree.

---

## Python Solutions

### Approach 1 — [`Solution1756_BstTreeSumSmallerKeys.py`](./Solution1756_BstTreeSumSmallerKeys.py)

```python
# Given a Binary Search Tree(BST), convert it to a Binary Tree such that every key of the original BST
# is changed to a key plus the sum of all smaller keys in BST.
# Examples:
# Input:
# Output:
# Explanation: Every key of the original BST is changed to a key plus the sum of all smaller keys in
# BST.
# Approach:
# The idea is to use recursion to traverse the tree in inorder manner while keeping a running sum of
# all previously visited nodes. The value of each node is updated to this running sum, which ensure
# that each node contains the sum of all nodes less than or equal to it.
# Below is the implementation of the above approach:
# Time Complexity: O(n),  where n is the number of nodes in given Binary Tree, as it does a simple
# traversal of the tree.Auxiliary Space:  O(h), where h is the height of tree.

# Python program to transform a BST 
# to lesser sum tree

class Node:
    def __init__(self, x):
        self.data = x
        self.left = None
        self.right = None

# Recursive function to transform the BST
# to hold the sum of all smaller or equal keys
def transformToSmallerSumTree(root, sum):
    if root is None:
        return

    # Traverse the left subtree first (smaller values)
    transformToSmallerSumTree(root.left, sum)

    # Update the sum and the current node's value
    # Running sum of all smaller keys
    sum[0] += root.data

    # Update the node's value to the sum
    root.data = sum[0]

    # Traverse the right subtree (larger values)
    transformToSmallerSumTree(root.right, sum)

# Function to initiate the transformation
def transformTree(root):

    # Variable to store cumulative sum
    sum = [0]
    transformToSmallerSumTree(root, sum)

# Inorder traversal to print the tree
def inorder(root):
    if root is None:
        return
    inorder(root.left)
    print(root.data, end=" ")
    inorder(root.right)


if __name__ == "__main__":

    # Constructing the BST
    #     11
    #    /  \
    #   2    29
    #  / \   / \
    # 1   7 15  40
    #             \
    #              50
    root = Node(11)
    root.left = Node(2)
    root.right = Node(29)
    root.left.left = Node(1)
    root.left.right = Node(7)
    root.right.left = Node(15)
    root.right.right = Node(40)
    root.right.right.right = Node(50)

    transformTree(root)
    inorder(root)
    print()
```

## Tests

- [`Solution1756_BstTreeSumSmallerKeys_test.py`](../../../../../../test/python/binary_search_tree/gfg_1756_bst_tree_sum_smaller_keys/Solution1756_BstTreeSumSmallerKeys_test.py)

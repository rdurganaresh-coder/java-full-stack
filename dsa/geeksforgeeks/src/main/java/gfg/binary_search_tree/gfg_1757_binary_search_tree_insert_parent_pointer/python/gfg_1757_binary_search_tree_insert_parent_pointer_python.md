[← Back to topic](../../binary_search_tree_README.md)

# Binary Search Tree Insert Parent Pointer (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/binary-search-tree-insert-parent-pointer/](https://www.geeksforgeeks.org/binary-search-tree-insert-parent-pointer/)

---

We have discussed [simple BST insert](https://www.geeksforgeeks.org/dsa/binary-search-tree-set-1-search-and-insertion/). How to insert in a tree where parent pointer needs to be maintained. Parent pointers are helpful to quickly find ancestors of a node, LCA of two nodes, successor of a node, etc.

In recursive calls of simple insertion, we return pointer of root of subtree created in a subtree. So the idea is to store this pointer for left and right subtrees. We set parent pointers of this returned pointers after the recursive calls. This makes sure that all parent pointers are set during insertion. Parent of root is set to NULL. We handle this by assigning parent as NULL by default to all newly allocated nodes. 

**Implementation:**

  
**Output**

Time Complexity: The time complexity of insertion in a binary search tree (BST) depends on the height of the tree. In the worst-case scenario, the height of the tree can be equal to the number of nodes in the tree, which leads to a time complexity of O(n). However, if the tree is balanced, the height is equal to log n, where n is the number of nodes in the tree. Therefore, the time complexity of the insert operation in a balanced BST is O(log n).

Space Complexity: The space complexity of the insert operation in a BST is O(h), where h is the height of the tree. In the worst-case scenario, the height of the tree is equal to the number of nodes in the tree, leading to a space complexity of O(n). However, if the tree is balanced, the height is equal to log n, leading to a space complexity of O(log n).

**Exercise:**   
How to maintain parent pointer during deletion.

---

## Python Solutions

### Approach 1 — [`Solution1757_BinarySearchTreeInsertParentPointer.py`](./Solution1757_BinarySearchTreeInsertParentPointer.py)

```python
# We have discussed simple BST insert. How to insert in a tree where parent pointer needs to be
# maintained. Parent pointers are helpful to quickly find ancestors of a node, LCA of two nodes,
# successor of a node, etc.
# In recursive calls of simple insertion, we return pointer of root of subtree created in a subtree.
# So the idea is to store this pointer for left and right subtrees. We set parent pointers of this
# returned pointers after the recursive calls. This makes sure that all parent pointers are set during
# insertion. Parent of root is set to NULL. We handle this by assigning parent as NULL by default to
# all newly allocated nodes.
# Implementation:
# Time Complexity: The time complexity of insertion in a binary search tree (BST) depends on the
# height of the tree. In the worst-case scenario, the height of the tree can be equal to the number of
# nodes in the tree, which leads to a time complexity of O(n). However, if the tree is balanced, the
# height is equal to log n, where n is the number of nodes in the tree. Therefore, the time complexity
# of the insert operation in a balanced BST is O(log n).
# Space Complexity: The space complexity of the insert operation in a BST is O(h), where h is the
# height of the tree. In the worst-case scenario, the height of the tree is equal to the number of
# nodes in the tree, leading to a space complexity of O(n). However, if the tree is balanced, the
# height is equal to log n, leading to a space complexity of O(log n).
# Exercise: How to maintain parent pointer during deletion.

# Python3 program to demonstrate insert operation 
# in binary search tree with parent pointer 

# A utility function to create a new BST Node 
class newNode:
    def __init__(self, item):
        self.key = item 
        self.left = self.right = None
        self.parent = None

# A utility function to do inorder 
# traversal of BST 
def inorder(root):
    if root != None:
        inorder(root.left)
        print("Node :", root.key, ", ", end = "") 
        if root.parent == None:
            print("Parent : NULL") 
        else:
            print("Parent : ", root.parent.key)
        inorder(root.right)

# A utility function to insert a new 
# Node with given key in BST 
def insert(node, key):

    # If the tree is empty, return a new Node 
    if node == None:
        return newNode(key) 

    # Otherwise, recur down the tree 
    if key < node.key:
        lchild = insert(node.left, key) 
        node.left = lchild 

        # Set parent of root of left subtree 
        lchild.parent = node
    elif key > node.key:
        rchild = insert(node.right, key) 
        node.right = rchild 

        # Set parent of root of right subtree 
        rchild.parent = node

    # return the (unchanged) Node pointer 
    return node

# Driver Code
if __name__ == '__main__':

    # Let us create following BST 
    #         50 
    #     /     \ 
    #     30     70 
    #     / \ / \ 
    # 20 40 60 80 
    root = None
    root = insert(root, 50) 
    insert(root, 30) 
    insert(root, 20) 
    insert(root, 40) 
    insert(root, 70) 
    insert(root, 60) 
    insert(root, 80) 

    # print iNorder traversal of the BST 
    inorder(root)

# This code is contributed by PranchalK
```

## Tests

- [`Solution1757_BinarySearchTreeInsertParentPointer_test.py`](../../../../../../test/python/binary_search_tree/gfg_1757_binary_search_tree_insert_parent_pointer/Solution1757_BinarySearchTreeInsertParentPointer_test.py)

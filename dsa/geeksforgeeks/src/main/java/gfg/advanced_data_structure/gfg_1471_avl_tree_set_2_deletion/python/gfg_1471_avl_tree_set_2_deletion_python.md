[← Back to topic](../../advanced_data_structure_README.md)

# Avl Tree Set 2 Deletion (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/avl-tree-set-2-deletion/](https://www.geeksforgeeks.org/avl-tree-set-2-deletion/)

---

When deleting a node, we need to ensure that the given tree remains [AVL](https://www.geeksforgeeks.org/dsa/introduction-to-avl-tree/), we must augment the standard BST delete operation to perform some re-balancing. 

Following are two basic operations that can be performed to re-balance a BST without violating the BST property (keys(left) < key(root) < keys(right)). 

  1. Left Rotation
  2. Right Rotation

![Deletion-in-an-AVL-Tree_](../java/images/gfg_1471_avl_tree_set_2_deletion_diagram_1.webp)keys(T1) < key(x) < keys(T2) < key(y) < keys(T3)

****Example:****

[Try It Yourself![redirect icon](../java/images/gfg_1471_avl_tree_set_2_deletion_diagram_2.svg)](https://www.geeksforgeeks.org/problems/avl-tree-deletion/1)

  
**Output**

****Time Complexity:**** The rotation operations (left and right rotate) take constant time as only few pointers are being changed there. Updating the height and getting the balance factor also take constant time. So the time complexity of AVL delete remains same as BST delete which is O(h) where h is height of the tree. Since AVL tree is balanced, the height is O(log n). So time complexity of AVL delete is O(log n).   
****Auxiliary Space:**** O(log n) for recursion call stack as we have written a recursive method to delete

Summary of Deletion in AVL Trees:

  * Deletion in AVL trees is similar to deletion in a Binary Search Tree (BST), but followed by rebalancing operations.
  * After deleting a node, the balance factor of ancestor nodes may change.
  * If the balance factor goes outside the range of -1 to +1, rotations (LL, RR, LR, RL) are required to restore balance.
  * The type of rotation depends on the balance factors of the affected node and its children.
  * Time complexity of deletion remains ****O(log n)**** due to the balanced nature of the tree.

---

## Python Solutions

### Approach 1 — [`Solution1471_AvlTreeSet2Deletion.py`](./Solution1471_AvlTreeSet2Deletion.py)

```python
# When deleting a node, we need to ensure that the given tree remains AVL, we must augment the
# standard BST delete operation to perform some re-balancing.
# Following are two basic operations that can be performed to re-balance a BST without violating the
# BST property (keys(left) < key(root) < keys(right)).
# Left Rotation
# Right Rotation
# Example:
# Time Complexity: The rotation operations (left and right rotate) take constant time as only few
# pointers are being changed there. Updating the height and getting the balance factor also take
# constant time. So the time complexity of AVL delete remains same as BST delete which is O(h) where h
# is height of the tree. Since AVL tree is balanced, the height is O(log n). So time complexity of AVL
# delete is O(log n). Auxiliary Space: O(log n) for recursion call stack as we have written a
# recursive method to delete
# Summary of Deletion in AVL Trees:
# Deletion in AVL trees is similar to deletion in a Binary Search Tree (BST), but followed by
# rebalancing operations.
# After deleting a node, the balance factor of ancestor nodes may change.
# If the balance factor goes outside the range of -1 to +1, rotations (LL, RR, LR, RL) are required to
# restore balance.
# The type of rotation depends on the balance factors of the affected node and its children.
# Time complexity of deletion remains O(log n) due to the balanced nature of the tree.

class Node:
    def __init__(self, x):
        self.key = x
        self.left = None
        self.right = None
        self.height = 1


# A utility function to get the height of the tree
def height(node):
    if node is None:
        return 0

    return node.height


# A utility function to right rotate subtree rooted with y
def rightRotate(y):
    x = y.left
    temp = x.right

    # Perform rotation
    x.right = y
    y.left = temp

    # Update heights
    y.height = 1 + max(height(y.left), height(y.right))
    x.height = 1 + max(height(x.left), height(x.right))

    # Return new root
    return x


# A utility function to left rotate subtree rooted with x
def leftRotate(x):
    y = x.right
    temp = y.left

    # Perform rotation
    y.left = x
    x.right = temp

    # Update heights
    x.height = 1 + max(height(x.left), height(x.right))
    y.height = 1 + max(height(y.left), height(y.right))

    # Return new root
    return y


# Get balance factor of node 
def getBalance(node):
    if node is None:
        return 0

    return height(node.left) - height(node.right)


# Insert a key into the AVL tree
def insert(node, key):

    # Perform the normal BST insertion
    if node is None:
        return Node(key)

    if key < node.key:
        node.left = insert(node.left, key)
    elif key > node.key:
        node.right = insert(node.right, key)
    else:
        return node

    # Update height of this ancestor node
    node.height = 1 + max(height(node.left), height(node.right))

    # Get the balance factor
    balance = getBalance(node)

    # Left Left Case
    if balance > 1 and key < node.left.key:
        return rightRotate(node)

    # Right Right Case
    if balance < -1 and key > node.right.key:
        return leftRotate(node)

    # Left Right Case
    if balance > 1 and key > node.left.key:
        node.left = leftRotate(node.left)
        return rightRotate(node)

    # Right Left Case
    if balance < -1 and key < node.right.key:
        node.right = rightRotate(node.right)
        return leftRotate(node)

    return node


# Find the node with the minimum key value
def minValueNode(node):
    current = node

    # Find the leftmost node
    while current.left is not None:
        current = current.left

    return current


# Delete a node from the AVL tree
def deleteNode(root, key):

    # Perform standard BST deletion
    if root is None:
        return root

    if key < root.key:
        root.left = deleteNode(root.left, key)
    elif key > root.key:
        root.right = deleteNode(root.right, key)
    else:
        # Node with no child or one child
        if root.left is None or root.right is None:
            temp = root.left if root.left is not None else root.right

            # No child case
            if temp is None:
                return None

            # One child case
            root = temp
        else:
            # Node with two children: Get the inorder successor
            temp = minValueNode(root.right)

            # Copy the inorder successor's key
            root.key = temp.key

            # Delete the inorder successor
            root.right = deleteNode(root.right, temp.key)

    # Update height of the current node
    root.height = 1 + max(height(root.left), height(root.right))

    # Get the balance factor
    balance = getBalance(root)

    # Left Left Case
    if balance > 1 and getBalance(root.left) >= 0:
        return rightRotate(root)

    # Left Right Case
    if balance > 1 and getBalance(root.left) < 0:
        root.left = leftRotate(root.left)
        return rightRotate(root)

    # Right Right Case
    if balance < -1 and getBalance(root.right) <= 0:
        return leftRotate(root)

    # Right Left Case
    if balance < -1 and getBalance(root.right) > 0:
        root.right = rightRotate(root.right)
        return leftRotate(root)

    return root


# Print preorder traversal of the tree
def preOrder(root):
    if root is None:
        return

    print(root.key, end=" ")
    preOrder(root.left)
    preOrder(root.right)


# Driver Code
if __name__ == "__main__":
    root = None

    root = insert(root, 9)
    root = insert(root, 5)
    root = insert(root, 10)
    root = insert(root, 0)
    root = insert(root, 6)
    root = insert(root, 11)
    root = insert(root, -1)
    root = insert(root, 1)
    root = insert(root, 2)

    print("Preorder traversal of the constructed AVL tree is:")
    preOrder(root)

    root = deleteNode(root, 10)

    print("\nPreorder traversal after deletion of 10:")
    preOrder(root)
    print()
```

## Tests

- [`Solution1471_AvlTreeSet2Deletion_test.py`](../../../../../../test/python/advanced_data_structure/gfg_1471_avl_tree_set_2_deletion/Solution1471_AvlTreeSet2Deletion_test.py)

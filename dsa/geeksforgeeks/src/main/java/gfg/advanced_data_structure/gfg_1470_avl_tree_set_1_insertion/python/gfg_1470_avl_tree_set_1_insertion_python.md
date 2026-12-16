[← Back to topic](../../advanced_data_structure_README.md)

# Avl Tree Set 1 Insertion (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/avl-tree-set-1-insertion/](https://www.geeksforgeeks.org/avl-tree-set-1-insertion/)

---

[AVL tree](https://www.geeksforgeeks.org/dsa/introduction-to-avl-tree/) is a self-balancing Binary Search Tree (****BST****) where the difference between heights of left and right subtrees cannot be more than ****one**** for all nodes.   
Insertion in an AVL Tree follows the same basic rules as in a Binary Search Tree (BST):

  * A new key is placed in its correct position based on BST rules (left < node < right).
  * After the insertion, the balance factor of each node is checked during the path back up to the root. If any node becomes unbalanced (i.e., its balance factor becomes less than -1 or greater than +1), a ****rotation**** is required to restore the AVL property.

Following are two basic rotation operations that can be performed to balance a BST without violating the BST property (keys(left) < key(root) < keys(right)). 

  * Left Rotation 
  * Right Rotation

![Deletion-in-an-AVL-Tree_](../java/images/gfg_1470_avl_tree_set_1_insertion_diagram_1.webp)

****How do we decide which rotation to apply?**** After we insert a new key into an already existing AVL Tree. We first do normal BST insert. After this operation, if AVL tree balanced property is not violated, we are done with the insertion. Otherwise, there are four cases that arise.

  * LL: Insertion in the left subtree of the left child. Fixed using right rotation. 
  * RR: Insertion in the right subtree of the right child. Fixed using left rotation. 
  * LR: Insertion in the right subtree of the left child. Fixed using left rotation followed by right rotation. 
  * RL: Insertion in the left subtree of the right child. Fixed using right rotation followed by left rotation.

****How do quickly know balance factor of a node?**** We augment the standard BST node structure and add a height field that stores height of the current node. We maintain this field during rotations. Using this field's value of left and right subtrees, we quickly know balance factor of the current node.

  

![Deletion-in-an-AVL-Tree_](../java/images/gfg_1470_avl_tree_set_1_insertion_diagram_2.webp)keys(T1) < key(x) < keys(T2) < key(y) < keys(T3)

### ****Illustration of Insertion at AVL Tree:****

****Approach:**** The idea is to use recursive BST insert, after insertion, we get pointers to all ancestors one by one in a bottom-up manner. So we don't need a parent pointer to travel up. The recursive code itself travels up and visits all the ancestors of the newly inserted node. 

Follow the steps mentioned below to implement the idea:

  * Perform the normal********[ BST insertion.](https://www.geeksforgeeks.org/dsa/binary-search-tree-set-1-search-and-insertion/)
  * The current node must be one of the ancestors of the newly inserted node. Update the ****height**** of the current node. 
  * Get the balance factor********(left subtree height - right subtree height) of the current node. 
  * If the balance factor is greater than ****1,**** then the current node is unbalanced and we are either in the****Left Left case**** or****left Right case****. To check whether it is****left left case**** or not, compare the newly inserted key with the key in the****left subtree root****. 
  * If the balance factor is less than****-1**** , then the current node is unbalanced and we are either in the Right Right case or Right-Left case. To check whether it is the Right Right case or not, compare the newly inserted key with the key in the right subtree root. 

Below is the implementation of the above approach:

[Try It Yourself![redirect icon](../java/images/gfg_1470_avl_tree_set_1_insertion_diagram_3.svg)](https://www.geeksforgeeks.org/problems/avl-tree-insertion/1)

  
**Output**

****Time Complexity:**** O(log n), for Insertion  
****Auxiliary Space:**** O(log n), for recursion call stack as we have written a recursive method to insert

The rotation operations (left and right rotate) take constant time as only a few pointers are being changed there. Updating the height and getting the balance factor also takes constant time. So the time complexity of the AVL insert remains the same as the BST insert which is O(h) where h is the height of the tree. Since the AVL tree is balanced, the height is O(logn). So time complexity of AVL insert is O(logn).

---

## Python Solutions

### Approach 1 — [`Solution1470_AvlTreeSet1Insertion.py`](./Solution1470_AvlTreeSet1Insertion.py)

```python
# AVL tree is a self-balancing Binary Search Tree (BST) where the difference between heights of left
# and right subtrees cannot be more than one for all nodes. Insertion in an AVL Tree follows the same
# basic rules as in a Binary Search Tree (BST):
# A new key is placed in its correct position based on BST rules (left < node < right).
# After the insertion, the balance factor of each node is checked during the path back up to the root.
# If any node becomes unbalanced (i.e., its balance factor becomes less than -1 or greater than +1), a
# rotation is required to restore the AVL property.
# Following are two basic rotation operations that can be performed to balance a BST without violating
# the BST property (keys(left) < key(root) < keys(right)).
# Left Rotation
# Right Rotation
# How do we decide which rotation to apply?  After we insert a new key into an already existing AVL
# Tree. We first do normal BST insert. After this operation, if AVL tree balanced property is not
# violated, we are done with the insertion. Otherwise, there are four cases that arise.
# LL: Insertion in the left subtree of the left child. Fixed using right rotation.
# RR: Insertion in the right subtree of the right child. Fixed using left rotation.
# LR: Insertion in the right subtree of the left child. Fixed using left rotation followed by right
# rotation.
# RL: Insertion in the left subtree of the right child. Fixed using right rotation followed by left
# rotation.
# How do quickly know balance factor of a node?  We augment the standard BST node structure and add a
# height field that stores height of the current node. We maintain this field during rotations. Using
# this field's value of left and right subtrees, we quickly know balance factor of the current node.
# Approach: The idea is to use recursive BST insert, after insertion, we get pointers to all ancestors
# one by one in a bottom-up manner. So we don't need a parent pointer to travel up. The recursive code
# itself travels up and visits all the ancestors of the newly inserted node.
# Follow the steps mentioned below to implement the idea:
# Perform the normal BST insertion.
# The current node must be one of the ancestors of the newly inserted node. Update the height of the
# current node.
# Get the balance factor (left subtree height - right subtree height) of the current node.
# If the balance factor is greater than 1, then the current node is unbalanced and we are either in
# the Left Left case or left Right case. To check whether it is left left case or not, compare the
# newly inserted key with the key in the left subtree root.
# If the balance factor is less than -1, then the current node is unbalanced and we are either in the
# Right Right case or Right-Left case. To check whether it is the Right Right case or not, compare the
# newly inserted key with the key in the right subtree root.
# Below is the implementation of the above approach:
# Time Complexity: O(log n), for InsertionAuxiliary Space: O(log n), for recursion call stack as we
# have written a recursive method to insert
# The rotation operations (left and right rotate) take constant time as only a few pointers are being
# changed there. Updating the height and getting the balance factor also takes constant time. So the
# time complexity of the AVL insert remains the same as the BST insert which is O(h) where h is the
# height of the tree. Since the AVL tree is balanced, the height is O(logn). So time complexity of AVL
# insert is O(logn).

# AVL tree node
class Node:
    def __init__(self, x):
        self.key = x
        self.left = None
        self.right = None
        self.height = 1


# Get the height of a node
def height(node):
    if node is None:
        return 0

    return node.height


# Get the balance factor of a node
def getBalance(node):
    if node is None:
        return 0

    return height(node.left) - height(node.right)


# Perform a right rotation
def rightRotate(y):
    x = y.left
    temp = x.right

    x.right = y
    y.left = temp

    # Update heights
    y.height = 1 + max(height(y.left), height(y.right))
    x.height = 1 + max(height(x.left), height(x.right))

    return x


# Perform a left rotation
def leftRotate(x):
    y = x.right
    temp = y.left

    y.left = x
    x.right = temp

    # Update heights
    x.height = 1 + max(height(x.left), height(x.right))
    y.height = 1 + max(height(y.left), height(y.right))

    return y


# Insert a key into the AVL tree
def insertToAVL(node, key):

    # Insert the key as in a normal BST
    if node is None:
        return Node(key)

    if key < node.key:
        node.left = insertToAVL(node.left, key)
    elif key > node.key:
        node.right = insertToAVL(node.right, key)
    else:
        return node

    # Update the height
    node.height = 1 + max(height(node.left), height(node.right))

    # Get the balance factor
    balance = getBalance(node)

    # Left-Left case
    if balance > 1 and key < node.left.key:
        return rightRotate(node)

    # Right-Right case
    if balance < -1 and key > node.right.key:
        return leftRotate(node)

    # Left-Right case
    if balance > 1 and key > node.left.key:
        node.left = leftRotate(node.left)
        return rightRotate(node)

    # Right-Left case
    if balance < -1 and key < node.right.key:
        node.right = rightRotate(node.right)
        return leftRotate(node)

    return node


# Print preorder traversal
def preOrder(root):
    if root is None:
        return

    print(root.key, end=" ")
    preOrder(root.left)
    preOrder(root.right)


if __name__ == "__main__":
    root = None

    root = insertToAVL(root, 10)
    root = insertToAVL(root, 20)
    root = insertToAVL(root, 30)
    root = insertToAVL(root, 40)
    root = insertToAVL(root, 50)
    root = insertToAVL(root, 25)

    # Print the preorder traversal
    preOrder(root)
```

## Tests

- [`Solution1470_AvlTreeSet1Insertion_test.py`](../../../../../../test/python/advanced_data_structure/gfg_1470_avl_tree_set_1_insertion/Solution1470_AvlTreeSet1Insertion_test.py)

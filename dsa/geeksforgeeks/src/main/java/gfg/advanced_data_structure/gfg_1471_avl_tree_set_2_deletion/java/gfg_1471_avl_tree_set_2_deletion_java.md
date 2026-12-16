[← Back to topic](../../advanced_data_structure_README.md)

# Avl Tree Set 2 Deletion (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/avl-tree-set-2-deletion/](https://www.geeksforgeeks.org/avl-tree-set-2-deletion/)

---

When deleting a node, we need to ensure that the given tree remains [AVL](https://www.geeksforgeeks.org/dsa/introduction-to-avl-tree/), we must augment the standard BST delete operation to perform some re-balancing. 

Following are two basic operations that can be performed to re-balance a BST without violating the BST property (keys(left) < key(root) < keys(right)). 

  1. Left Rotation
  2. Right Rotation

![Deletion-in-an-AVL-Tree_](./images/gfg_1471_avl_tree_set_2_deletion_diagram_1.webp)keys(T1) < key(x) < keys(T2) < key(y) < keys(T3)

****Example:****

[Try It Yourself![redirect icon](./images/gfg_1471_avl_tree_set_2_deletion_diagram_2.svg)](https://www.geeksforgeeks.org/problems/avl-tree-deletion/1)

  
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

## Java Solutions

### Approach 1 — [`Solution1471_AvlTreeSet2Deletion_Approach1.java`](./Solution1471_AvlTreeSet2Deletion_Approach1.java)

```java
import java.io.*;
import java.util.*;

public class Solution1471_AvlTreeSet2Deletion_Approach1 {
    int first;
    boolean second;

    Solution1471_AvlTreeSet2Deletion_Approach1(int first, boolean second) {
        this.first = first;
        this.second = second;
    }
}
```

### Approach 2 — [`Solution1471_AvlTreeSet2Deletion_Approach2.java`](./Solution1471_AvlTreeSet2Deletion_Approach2.java)

```java
import java.io.*;
import java.util.*;

public class Solution1471_AvlTreeSet2Deletion_Approach2 {
    int first;
    boolean second;

    Solution1471_AvlTreeSet2Deletion_Approach2(int first, boolean second) {
        this.first = first;
        this.second = second;
    }
}

class Node {
    int key, height;
    Node left, right;

    Node(int x) {
        key = x;
        height = 1;
        left = right = null;
    }
}
```

### Approach 3 — [`Solution1471_AvlTreeSet2Deletion_Approach3.java`](./Solution1471_AvlTreeSet2Deletion_Approach3.java)

```java
import java.util.*;
public class Solution1471_AvlTreeSet2Deletion_Approach3
{
    int key, height;
    Solution1471_AvlTreeSet2Deletion_Approach3 left, right;
    Solution1471_AvlTreeSet2Deletion_Approach3(int x)
    {
        key = x;
        height = 1;
        left = right = null;
    }
}
```

### Approach 4 — [`Solution1471_AvlTreeSet2Deletion_Approach4.java`](./Solution1471_AvlTreeSet2Deletion_Approach4.java)

```java
import java.util.*;
public class Solution1471_AvlTreeSet2Deletion_Approach4 {
    public int key, height;
    public Solution1471_AvlTreeSet2Deletion_Approach4 left, right;

    public Solution1471_AvlTreeSet2Deletion_Approach4(int x) {
        key = x;
        height = 1;
        left = right = null;
    }
}
```

### Approach 5 — [`Solution1471_AvlTreeSet2Deletion_Approach5.java`](./Solution1471_AvlTreeSet2Deletion_Approach5.java)

```java
import java.util.*;
public class Solution1471_AvlTreeSet2Deletion_Approach5 {
  public:
    int key, height;
    Solution1471_AvlTreeSet2Deletion_Approach5 left, right;

    public Solution1471_AvlTreeSet2Deletion_Approach5(int x) {
        key = x;
        height = 1;
        left = right = null;
    }
}
```

### Approach 6 — [`Solution1471_AvlTreeSet2Deletion_Approach6.java`](./Solution1471_AvlTreeSet2Deletion_Approach6.java)

```java
import java.util.*;
class Node {
    int key;
    Node left;
    Node right;
    int height;

    Node(int x) {
        key = x;
        left = null;
        right = null;
        height = 1;
    }
}

public class Solution1471_AvlTreeSet2Deletion_Approach6 {

    // A utility function to get the height of the tree
    static int height(Node node) {
        if (node == null)
            return 0;

        return node.height;
    }

    // A utility function to right rotate subtree rooted with y
    static Node rightRotate(Node y) {
        Node x = y.left;
        Node temp = x.right;

        // Perform rotation
        x.right = y;
        y.left = temp;

        // Update heights
        y.height = 1 + Math.max(height(y.left), height(y.right));
        x.height = 1 + Math.max(height(x.left), height(x.right));

        // Return new root
        return x;
    }

    // A utility function to left rotate subtree rooted with x
    static Node leftRotate(Node x) {
        Node y = x.right;
        Node temp = y.left;

        // Perform rotation
        y.left = x;
        x.right = temp;

        // Update heights
        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));

        // Return new root
        return y;
    }

    // Get balance factor of node 
    static int getBalance(Node node) {
        if (node == null)
            return 0;

        return height(node.left) - height(node.right);
    }

    // Insert a key into the AVL tree
    static Node insert(Node node, int key) {

        // Perform the normal BST insertion
        if (node == null)
            return new Node(key);

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else
            return node;

        // Update height of this ancestor node
        node.height = 1 + Math.max(height(node.left), height(node.right));

        // Get the balance factor
        int balance = getBalance(node);

        // Left Left Case
        if (balance > 1 && key < node.left.key)
            return rightRotate(node);

        // Right Right Case
        if (balance < -1 && key > node.right.key)
            return leftRotate(node);

        // Left Right Case
        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left Case
        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Find the node with the minimum key value
    static Node minValueNode(Node node) {
        Node current = node;

        // Find the leftmost node
        while (current.left != null)
            current = current.left;

        return current;
    }

    // Delete a node from the AVL tree
    static Node deleteNode(Node root, int key) {

        // Perform standard BST deletion
        if (root == null)
            return root;

        if (key < root.key)
            root.left = deleteNode(root.left, key);
        else if (key > root.key)
            root.right = deleteNode(root.right, key);
        else {
            // Node with no child or one child
            if (root.left == null || root.right == null) {
                Node temp = (root.left != null) ? root.left : root.right;

                // No child case
                if (temp == null)
                    return null;

                // One child case
                root = temp;
            } else {
                
                // Node with two children: Get the inorder successor
                Node temp = minValueNode(root.right);

                // Copy the inorder successor's key
                root.key = temp.key;

                // Delete the inorder successor
                root.right = deleteNode(root.right, temp.key);
            }
        }

        // Update height of the current node
        root.height = 1 + Math.max(height(root.left), height(root.right));

        // Get the balance factor
        int balance = getBalance(root);

        // Left Left Case
        if (balance > 1 && getBalance(root.left) >= 0)
            return rightRotate(root);

        // Left Right Case
        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // Right Right Case
        if (balance < -1 && getBalance(root.right) <= 0)
            return leftRotate(root);

        // Right Left Case
        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    // Print preorder traversal of the tree
    static void preOrder(Node root) {
        if (root == null)
            return;

        System.out.print(root.key + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void main(String[] args) {
        Node root = null;

        root = insert(root, 9);
        root = insert(root, 5);
        root = insert(root, 10);
        root = insert(root, 0);
        root = insert(root, 6);
        root = insert(root, 11);
        root = insert(root, -1);
        root = insert(root, 1);
        root = insert(root, 2);

        System.out.println("Preorder traversal of the constructed AVL tree is:");
        preOrder(root);

        root = deleteNode(root, 10);

        System.out.println("\nPreorder traversal after deletion of 10:");
        preOrder(root);
    }
}
```

### Approach 7 — [`Solution1471_AvlTreeSet2Deletion_Approach7.java`](./Solution1471_AvlTreeSet2Deletion_Approach7.java)

```java
import java.util.*;
public class Solution1471_AvlTreeSet2Deletion_Approach7   { 
      int   key ; 
      Solution1471_AvlTreeSet2Deletion_Approach7   left ; 
      Solution1471_AvlTreeSet2Deletion_Approach7   right ; 
      int   height ; 

      Solution1471_AvlTreeSet2Deletion_Approach7 ( int   x )   { 
          key   =   x ; 
          left   =   null ; 
          right   =   null ; 
          height   =   1 ; 
      } 
 }
```

### Approach 8 — [`Solution1471_AvlTreeSet2Deletion_Approach8.java`](./Solution1471_AvlTreeSet2Deletion_Approach8.java)

```java
import java.util.*;
public class Solution1471_AvlTreeSet2Deletion_Approach8 
 { 
      public   int   key ; 
      public   Solution1471_AvlTreeSet2Deletion_Approach8   left ; 
      public   Solution1471_AvlTreeSet2Deletion_Approach8   right ; 
      public   int   height ; 

      public   Solution1471_AvlTreeSet2Deletion_Approach8 ( int   x ) 
      { 
          key   =   x ; 
          left   =   null ; 
          right   =   null ; 
          height   =   1 ; 
      } 
 }
```

## Tests

- [`Solution1471_AvlTreeSet2Deletion_Approach1Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1471_avl_tree_set_2_deletion/java/Solution1471_AvlTreeSet2Deletion_Approach1Test.java)
- [`Solution1471_AvlTreeSet2Deletion_Approach2Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1471_avl_tree_set_2_deletion/java/Solution1471_AvlTreeSet2Deletion_Approach2Test.java)
- [`Solution1471_AvlTreeSet2Deletion_Approach3Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1471_avl_tree_set_2_deletion/java/Solution1471_AvlTreeSet2Deletion_Approach3Test.java)
- [`Solution1471_AvlTreeSet2Deletion_Approach4Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1471_avl_tree_set_2_deletion/java/Solution1471_AvlTreeSet2Deletion_Approach4Test.java)
- [`Solution1471_AvlTreeSet2Deletion_Approach5Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1471_avl_tree_set_2_deletion/java/Solution1471_AvlTreeSet2Deletion_Approach5Test.java)
- [`Solution1471_AvlTreeSet2Deletion_Approach6Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1471_avl_tree_set_2_deletion/java/Solution1471_AvlTreeSet2Deletion_Approach6Test.java)
- [`Solution1471_AvlTreeSet2Deletion_Approach7Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1471_avl_tree_set_2_deletion/java/Solution1471_AvlTreeSet2Deletion_Approach7Test.java)
- [`Solution1471_AvlTreeSet2Deletion_Approach8Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1471_avl_tree_set_2_deletion/java/Solution1471_AvlTreeSet2Deletion_Approach8Test.java)

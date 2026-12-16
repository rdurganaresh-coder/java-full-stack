[← Back to topic](../../advanced_data_structure_README.md)

# Avl Tree Set 1 Insertion (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/avl-tree-set-1-insertion/](https://www.geeksforgeeks.org/avl-tree-set-1-insertion/)

---

[AVL tree](https://www.geeksforgeeks.org/dsa/introduction-to-avl-tree/) is a self-balancing Binary Search Tree (****BST****) where the difference between heights of left and right subtrees cannot be more than ****one**** for all nodes.   
Insertion in an AVL Tree follows the same basic rules as in a Binary Search Tree (BST):

  * A new key is placed in its correct position based on BST rules (left < node < right).
  * After the insertion, the balance factor of each node is checked during the path back up to the root. If any node becomes unbalanced (i.e., its balance factor becomes less than -1 or greater than +1), a ****rotation**** is required to restore the AVL property.

Following are two basic rotation operations that can be performed to balance a BST without violating the BST property (keys(left) < key(root) < keys(right)). 

  * Left Rotation 
  * Right Rotation

![Deletion-in-an-AVL-Tree_](./images/gfg_1470_avl_tree_set_1_insertion_diagram_1.webp)

****How do we decide which rotation to apply?**** After we insert a new key into an already existing AVL Tree. We first do normal BST insert. After this operation, if AVL tree balanced property is not violated, we are done with the insertion. Otherwise, there are four cases that arise.

  * LL: Insertion in the left subtree of the left child. Fixed using right rotation. 
  * RR: Insertion in the right subtree of the right child. Fixed using left rotation. 
  * LR: Insertion in the right subtree of the left child. Fixed using left rotation followed by right rotation. 
  * RL: Insertion in the left subtree of the right child. Fixed using right rotation followed by left rotation.

****How do quickly know balance factor of a node?**** We augment the standard BST node structure and add a height field that stores height of the current node. We maintain this field during rotations. Using this field's value of left and right subtrees, we quickly know balance factor of the current node.

  

![Deletion-in-an-AVL-Tree_](./images/gfg_1470_avl_tree_set_1_insertion_diagram_2.webp)keys(T1) < key(x) < keys(T2) < key(y) < keys(T3)

### ****Illustration of Insertion at AVL Tree:****

****Approach:**** The idea is to use recursive BST insert, after insertion, we get pointers to all ancestors one by one in a bottom-up manner. So we don't need a parent pointer to travel up. The recursive code itself travels up and visits all the ancestors of the newly inserted node. 

Follow the steps mentioned below to implement the idea:

  * Perform the normal********[ BST insertion.](https://www.geeksforgeeks.org/dsa/binary-search-tree-set-1-search-and-insertion/)
  * The current node must be one of the ancestors of the newly inserted node. Update the ****height**** of the current node. 
  * Get the balance factor********(left subtree height - right subtree height) of the current node. 
  * If the balance factor is greater than ****1,**** then the current node is unbalanced and we are either in the****Left Left case**** or****left Right case****. To check whether it is****left left case**** or not, compare the newly inserted key with the key in the****left subtree root****. 
  * If the balance factor is less than****-1**** , then the current node is unbalanced and we are either in the Right Right case or Right-Left case. To check whether it is the Right Right case or not, compare the newly inserted key with the key in the right subtree root. 

Below is the implementation of the above approach:

[Try It Yourself![redirect icon](./images/gfg_1470_avl_tree_set_1_insertion_diagram_3.svg)](https://www.geeksforgeeks.org/problems/avl-tree-insertion/1)

  
**Output**

****Time Complexity:**** O(log n), for Insertion  
****Auxiliary Space:**** O(log n), for recursion call stack as we have written a recursive method to insert

The rotation operations (left and right rotate) take constant time as only a few pointers are being changed there. Updating the height and getting the balance factor also takes constant time. So the time complexity of the AVL insert remains the same as the BST insert which is O(h) where h is the height of the tree. Since the AVL tree is balanced, the height is O(logn). So time complexity of AVL insert is O(logn).

---

## Java Solutions

### Approach 1 — [`Solution1470_AvlTreeSet1Insertion_Approach1.java`](./Solution1470_AvlTreeSet1Insertion_Approach1.java)

```java
import java.util.*;

public class Solution1470_AvlTreeSet1Insertion_Approach1 {
    int key, height;
    Solution1470_AvlTreeSet1Insertion_Approach1 left, right;

    Solution1470_AvlTreeSet1Insertion_Approach1(int x) {
        key = x;
        height = 1;
        left = right = null;
    }
}
```

### Approach 2 — [`Solution1470_AvlTreeSet1Insertion_Approach10.java`](./Solution1470_AvlTreeSet1Insertion_Approach10.java)

```java
import java.util.*;
public class Solution1470_AvlTreeSet1Insertion_Approach10   { 
      // Get the height of a node 
      static   int   height ( Node   node )   { 
          if   ( node   ==   null ) 
              return   0 ; 

          return   node . height ; 
      } 

      // Get the balance factor of a node 
      static   int   getBalance ( Node   node )   { 
          if   ( node   ==   null ) 
              return   0 ; 

          return   height ( node . left )   -   height ( node . right ); 
      } 

      // Perform a right rotation 
      static   Node   rightRotate ( Node   y )   { 
          Node   x   =   y . left ; 
          Node   temp   =   x . right ; 

          x . right   =   y ; 
          y . left   =   temp ; 

          // Update heights 
          y . height   =   1   +   Math . Max ( height ( y . left ),   height ( y . right )); 
          x . height   =   1   +   Math . Max ( height ( x . left ),   height ( x . right )); 

          return   x ; 
      } 

      // Perform a left rotation 
      static   Node   leftRotate ( Node   x )   { 
          Node   y   =   x . right ; 
          Node   temp   =   y . left ; 

          y . left   =   x ; 
          x . right   =   temp ; 

          // Update heights 
          x . height   =   1   +   Math . Max ( height ( x . left ),   height ( x . right )); 
          y . height   =   1   +   Math . Max ( height ( y . left ),   height ( y . right )); 

          return   y ; 
      } 

      // Insert a key into the AVL tree 
      static   Node   insertToAVL ( Node   node ,   int   key )   { 

          // Insert the key as in a normal BST 
          if   ( node   ==   null ) 
              return   new   Node ( key ); 

          if   ( key   <   node . key ) 
              node . left   =   insertToAVL ( node . left ,   key ); 
          else   if   ( key   >   node . key ) 
              node . right   =   insertToAVL ( node . right ,   key ); 
          else 
              return   node ; 

          // Update the height 
          node . height   =   1   +   Math . Max ( height ( node . left ),   height ( node . right )); 

          // Get the balance factor 
          int   balance   =   getBalance ( node ); 

          // Left-Left case 
          if   ( balance   >   1   &&   key   <   node . left . key ) 
              return   rightRotate ( node ); 

          // Right-Right case 
          if   ( balance   <   - 1   &&   key   >   node . right . key ) 
              return   leftRotate ( node ); 

          // Left-Right case 
          if   ( balance   >   1   &&   key   >   node . left . key )   { 
              node . left   =   leftRotate ( node . left ); 
              return   rightRotate ( node ); 
          } 

          // Right-Left case 
          if   ( balance   <   - 1   &&   key   <   node . right . key )   { 
              node . right   =   rightRotate ( node . right ); 
              return   leftRotate ( node ); 
          } 

          return   node ; 
      } 

      // Print preorder traversal 
      static   void   preOrder ( Node   root )   { 
          if   ( root   ==   null ) 
              return ; 

          Console . Write ( root . key   +   " " ); 
          preOrder ( root . left ); 
          preOrder ( root . right ); 
      } 

      static   void   Main ()   { 
          Node   root   =   null ; 

          root   =   insertToAVL ( root ,   10 ); 
          root   =   insertToAVL ( root ,   20 ); 
          root   =   insertToAVL ( root ,   30 ); 
          root   =   insertToAVL ( root ,   40 ); 
          root   =   insertToAVL ( root ,   50 ); 
          root   =   insertToAVL ( root ,   25 ); 

          // Print the preorder traversal 
          preOrder ( root ); 
      } 
 }
```

### Approach 3 — [`Solution1470_AvlTreeSet1Insertion_Approach2.java`](./Solution1470_AvlTreeSet1Insertion_Approach2.java)

```java
import java.util.*;
public class Solution1470_AvlTreeSet1Insertion_Approach2 {
public:
    int key;
    int height;
    Solution1470_AvlTreeSet1Insertion_Approach2 *left, *right;

    Solution1470_AvlTreeSet1Insertion_Approach2(int x) {
        key = x;
        height = 1;
        left = right = null;
    }
}
```

### Approach 4 — [`Solution1470_AvlTreeSet1Insertion_Approach3.java`](./Solution1470_AvlTreeSet1Insertion_Approach3.java)

```java
import java.util.*;
public class Solution1470_AvlTreeSet1Insertion_Approach3 {
    public int key;
    public int height;
    public Solution1470_AvlTreeSet1Insertion_Approach3 left;
    public Solution1470_AvlTreeSet1Insertion_Approach3 right;

    public Solution1470_AvlTreeSet1Insertion_Approach3(int x) {
        key = x;
        height = 1;
        left = right = null;
    }
}
```

### Approach 5 — [`Solution1470_AvlTreeSet1Insertion_Approach4.java`](./Solution1470_AvlTreeSet1Insertion_Approach4.java)

```java
import java.util.*;
public class Solution1470_AvlTreeSet1Insertion_Approach4 {
    int key;
    int height;
    Solution1470_AvlTreeSet1Insertion_Approach4 left, right;

    Solution1470_AvlTreeSet1Insertion_Approach4(int x) {
        key = x;
        height = 1;
        left = right = null;
    }
}
```

### Approach 6 — [`Solution1470_AvlTreeSet1Insertion_Approach5.java`](./Solution1470_AvlTreeSet1Insertion_Approach5.java)

```java
import java.util.*;
public class Solution1470_AvlTreeSet1Insertion_Approach5 {
public:
    int key;
    int height;
    Solution1470_AvlTreeSet1Insertion_Approach5 *left, *right;

    Solution1470_AvlTreeSet1Insertion_Approach5(int x) {
        key = x;
        height = 1;
        left = right = NULL;
    }
}
```

### Approach 7 — [`Solution1470_AvlTreeSet1Insertion_Approach6.java`](./Solution1470_AvlTreeSet1Insertion_Approach6.java)

```java
import java.util.*;
class Node {
    int key;
    Node left, right;
    int height;

    Node(int x) {
        key = x;
        left = null;
        right = null;
        height = 1;
    }
}

// Get the height of a node
public class Solution1470_AvlTreeSet1Insertion_Approach6 {
    static int height(Node node) {
        if (node == null)
            return 0;

        return node.height;
    }

    // Get the balance factor of a node
    static int getBalance(Node node) {
        if (node == null)
            return 0;

        return height(node.left) - height(node.right);
    }

    // Perform a right rotation
    static Node rightRotate(Node y) {
        Node x = y.left;
        Node temp = x.right;

        x.right = y;
        y.left = temp;

        // Update heights
        y.height = 1 + Math.max(height(y.left), height(y.right));
        x.height = 1 + Math.max(height(x.left), height(x.right));

        return x;
    }

    // Perform a left rotation
    static Node leftRotate(Node x) {
        Node y = x.right;
        Node temp = y.left;

        y.left = x;
        x.right = temp;

        // Update heights
        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));

        return y;
    }

    // Insert a key into the AVL tree
    static Node insertToAVL(Node node, int key) {

        // Insert the key as in a normal BST
        if (node == null)
            return new Node(key);

        if (key < node.key)
            node.left = insertToAVL(node.left, key);
        else if (key > node.key)
            node.right = insertToAVL(node.right, key);
        else
            return node;

        // Update the height
        node.height = 1 + Math.max(height(node.left), height(node.right));

        // Get the balance factor
        int balance = getBalance(node);

        // Left-Left case
        if (balance > 1 && key < node.left.key)
            return rightRotate(node);

        // Right-Right case
        if (balance < -1 && key > node.right.key)
            return leftRotate(node);

        // Left-Right case
        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right-Left case
        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Print preorder traversal
    static void preOrder(Node root) {
        if (root == null)
            return;

        System.out.print(root.key + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void main(String[] args) {
        Node root = null;

        root = insertToAVL(root, 10);
        root = insertToAVL(root, 20);
        root = insertToAVL(root, 30);
        root = insertToAVL(root, 40);
        root = insertToAVL(root, 50);
        root = insertToAVL(root, 25);

        // Print the preorder traversal
        preOrder(root);
    }
}
```

### Approach 8 — [`Solution1470_AvlTreeSet1Insertion_Approach7.java`](./Solution1470_AvlTreeSet1Insertion_Approach7.java)

```java
import java.util.*;
public class Solution1470_AvlTreeSet1Insertion_Approach7   { 
      int   key ; 
      Solution1470_AvlTreeSet1Insertion_Approach7   left ,   right ; 
      int   height ; 

      Solution1470_AvlTreeSet1Insertion_Approach7 ( int   x )   { 
          key   =   x ; 
          left   =   null ; 
          right   =   null ; 
          height   =   1 ; 
      } 
 }
```

### Approach 9 — [`Solution1470_AvlTreeSet1Insertion_Approach8.java`](./Solution1470_AvlTreeSet1Insertion_Approach8.java)

```java
import java.util.*;
public class Solution1470_AvlTreeSet1Insertion_Approach8   { 
      static   int   height ( Node   node )   { 
          if   ( node   ==   null ) 
              return   0 ; 

          return   node . height ; 
      } 

      // Get the balance factor of a node 
      static   int   getBalance ( Node   node )   { 
          if   ( node   ==   null ) 
              return   0 ; 

          return   height ( node . left )   -   height ( node . right ); 
      } 

      // Perform a right rotation 
      static   Node   rightRotate ( Node   y )   { 
          Node   x   =   y . left ; 
          Node   temp   =   x . right ; 

          x . right   =   y ; 
          y . left   =   temp ; 

          // Update heights 
          y . height   =   1   +   Math . max ( height ( y . left ),   height ( y . right )); 
          x . height   =   1   +   Math . max ( height ( x . left ),   height ( x . right )); 

          return   x ; 
      } 

      // Perform a left rotation 
      static   Node   leftRotate ( Node   x )   { 
          Node   y   =   x . right ; 
          Node   temp   =   y . left ; 

          y . left   =   x ; 
          x . right   =   temp ; 

          // Update heights 
          x . height   =   1   +   Math . max ( height ( x . left ),   height ( x . right )); 
          y . height   =   1   +   Math . max ( height ( y . left ),   height ( y . right )); 

          return   y ; 
      } 

      // Insert a key into the AVL tree 
      static   Node   insertToAVL ( Node   node ,   int   key )   { 

          // Insert the key as in a normal BST 
          if   ( node   ==   null ) 
              return   new   Node ( key ); 

          if   ( key   <   node . key ) 
              node . left   =   insertToAVL ( node . left ,   key ); 
          else   if   ( key   >   node . key ) 
              node . right   =   insertToAVL ( node . right ,   key ); 
          else 
              return   node ; 

          // Update the height 
          node . height   =   1   +   Math . max ( height ( node . left ),   height ( node . right )); 

          // Get the balance factor 
          int   balance   =   getBalance ( node ); 

          // Left-Left case 
          if   ( balance   >   1   &&   key   <   node . left . key ) 
              return   rightRotate ( node ); 

          // Right-Right case 
          if   ( balance   <   - 1   &&   key   >   node . right . key ) 
              return   leftRotate ( node ); 

          // Left-Right case 
          if   ( balance   >   1   &&   key   >   node . left . key )   { 
              node . left   =   leftRotate ( node . left ); 
              return   rightRotate ( node ); 
          } 

          // Right-Left case 
          if   ( balance   <   - 1   &&   key   <   node . right . key )   { 
              node . right   =   rightRotate ( node . right ); 
              return   leftRotate ( node ); 
          } 

          return   node ; 
      } 

      // Print preorder traversal 
      static   void   preOrder ( Node   root )   { 
          if   ( root   ==   null ) 
              return ; 

          System . out . print ( root . key   +   " " ); 
          preOrder ( root . left ); 
          preOrder ( root . right ); 
      } 

      public   static   void   main ( String []   args )   { 
          Node   root   =   null ; 

          root   =   insertToAVL ( root ,   10 ); 
          root   =   insertToAVL ( root ,   20 ); 
          root   =   insertToAVL ( root ,   30 ); 
          root   =   insertToAVL ( root ,   40 ); 
          root   =   insertToAVL ( root ,   50 ); 
          root   =   insertToAVL ( root ,   25 ); 

          // Print the preorder traversal 
          preOrder ( root ); 
      } 
 }
```

### Approach 10 — [`Solution1470_AvlTreeSet1Insertion_Approach9.java`](./Solution1470_AvlTreeSet1Insertion_Approach9.java)

```java
import java.util.*;
public class Solution1470_AvlTreeSet1Insertion_Approach9   { 
      public   int   key ; 
      public   Solution1470_AvlTreeSet1Insertion_Approach9   left ; 
      public   Solution1470_AvlTreeSet1Insertion_Approach9   right ; 
      public   int   height ; 

      public   Solution1470_AvlTreeSet1Insertion_Approach9 ( int   x )   { 
          key   =   x ; 
          left   =   null ; 
          right   =   null ; 
          height   =   1 ; 
      } 
 }
```

## Tests

- [`Solution1470_AvlTreeSet1Insertion_Approach1Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1470_avl_tree_set_1_insertion/java/Solution1470_AvlTreeSet1Insertion_Approach1Test.java)
- [`Solution1470_AvlTreeSet1Insertion_Approach10Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1470_avl_tree_set_1_insertion/java/Solution1470_AvlTreeSet1Insertion_Approach10Test.java)
- [`Solution1470_AvlTreeSet1Insertion_Approach2Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1470_avl_tree_set_1_insertion/java/Solution1470_AvlTreeSet1Insertion_Approach2Test.java)
- [`Solution1470_AvlTreeSet1Insertion_Approach3Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1470_avl_tree_set_1_insertion/java/Solution1470_AvlTreeSet1Insertion_Approach3Test.java)
- [`Solution1470_AvlTreeSet1Insertion_Approach4Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1470_avl_tree_set_1_insertion/java/Solution1470_AvlTreeSet1Insertion_Approach4Test.java)
- [`Solution1470_AvlTreeSet1Insertion_Approach5Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1470_avl_tree_set_1_insertion/java/Solution1470_AvlTreeSet1Insertion_Approach5Test.java)
- [`Solution1470_AvlTreeSet1Insertion_Approach6Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1470_avl_tree_set_1_insertion/java/Solution1470_AvlTreeSet1Insertion_Approach6Test.java)
- [`Solution1470_AvlTreeSet1Insertion_Approach7Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1470_avl_tree_set_1_insertion/java/Solution1470_AvlTreeSet1Insertion_Approach7Test.java)
- [`Solution1470_AvlTreeSet1Insertion_Approach8Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1470_avl_tree_set_1_insertion/java/Solution1470_AvlTreeSet1Insertion_Approach8Test.java)
- [`Solution1470_AvlTreeSet1Insertion_Approach9Test.java`](../../../../../../test/java/gfg/advanced_data_structure/gfg_1470_avl_tree_set_1_insertion/java/Solution1470_AvlTreeSet1Insertion_Approach9Test.java)

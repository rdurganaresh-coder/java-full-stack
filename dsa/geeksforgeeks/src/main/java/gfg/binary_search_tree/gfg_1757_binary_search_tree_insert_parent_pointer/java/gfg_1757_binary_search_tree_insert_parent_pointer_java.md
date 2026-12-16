[← Back to topic](../../binary_search_tree_README.md)

# Binary Search Tree Insert Parent Pointer (Java)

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

## Java Solutions

### Approach 1 — [`Solution1757_BinarySearchTreeInsertParentPointer_Approach1.java`](./Solution1757_BinarySearchTreeInsertParentPointer_Approach1.java)

```java
import java.util.*;
// Java program to demonstrate insert operation 
// in binary search tree with parent pointer 
public class Solution1757_BinarySearchTreeInsertParentPointer_Approach1 { 

static class Node 
{ 
    int key; 
    Node left, right, parent; 
}

// A utility function to create a new BST Node 
static Node newNode(int item) 
{ 
    Node temp = new Node(); 
    temp.key = item; 
    temp.left = null;
    temp.right = null; 
    temp.parent = null; 
    return temp; 
} 

// A utility function to do inorder traversal of BST 
static void inorder(Node root) 
{ 
    if (root != null) 
    { 
        inorder(root.left); 
        System.out.print("Node : "+ root.key + " , "); 
        if (root.parent == null) 
        System.out.println("Parent : NULL"); 
        else
        System.out.println("Parent : " + root.parent.key); 
        inorder(root.right); 
    } 
} 

/* A utility function to insert a new Node with 
given key in BST */
static Node insert(Node node, int key) 
{ 
    /* If the tree is empty, return a new Node */
    if (node == null) return newNode(key); 

    /* Otherwise, recur down the tree */
    if (key < node.key) 
    { 
        Node lchild = insert(node.left, key); 
        node.left = lchild; 

        // Set parent of root of left subtree 
        lchild.parent = node; 
    } 
    else if (key > node.key) 
    { 
        Node rchild = insert(node.right, key); 
        node.right = rchild; 

        // Set parent of root of right subtree 
        rchild.parent = node; 
    } 

    /* return the (unchanged) Node pointer */
    return node; 
} 

// Driver Program to test above functions 
public static void main(String[] args) 
{ 
    /* Let us create following BST 
            50 
        /     \ 
        30     70 
        / \ / \ 
    20 40 60 80 */
    Node root = null; 
    root = insert(root, 50); 
    insert(root, 30); 
    insert(root, 20); 
    insert(root, 40); 
    insert(root, 70); 
    insert(root, 60); 
    insert(root, 80); 

    // print iNorder traversal of the BST 
    inorder(root); 
}
}
```

### Approach 2 — [`Solution1757_BinarySearchTreeInsertParentPointer_Approach2.java`](./Solution1757_BinarySearchTreeInsertParentPointer_Approach2.java)

```java
import java.util.*;
public class Solution1757_BinarySearchTreeInsertParentPointer_Approach2   
 {   
      class   Node   
      {   
          public   int   key ;   
          public   Node   left ,   right ,   parent ;   
      }   

      // A utility function to create a new BST Node  
      static   Node   newNode ( int   item )   
      {   
          Node   temp   =   new   Node ();   
          temp . key   =   item ;   
          temp . left   =   null ;   
          temp . right   =   null ;   
          temp . parent   =   null ;   
          return   temp ;   
      }   

      // A utility function to do  
      // inorder traversal of BST  
      static   void   inorder ( Node   root )   
      {   
          if   ( root   !=   null )   
          {   
              inorder ( root . left );   
              Console . Write ( "Node : " +   root . key   +   " , " );   
              if   ( root . parent   ==   null )   
              Console . WriteLine ( "Parent : NULL" );   
              else 
              Console . WriteLine ( "Parent : "   + 
                                  root . parent . key );   
              inorder ( root . right );   
          }   
      }   

      /* A utility function to insert a new Node with  
     given key in BST */ 
      static   Node   insert ( Node   node ,   int   key )   
      {   
          /* If the tree is empty, return a new Node */ 
          if   ( node   ==   null )   return   newNode ( key );   

          /* Otherwise, recur down the tree */ 
          if   ( key   <   node . key )   
          {   
              Node   lchild   =   insert ( node . left ,   key );   
              node . left   =   lchild ;   

              // Set parent of root of left subtree  
              lchild . parent   =   node ;   
          }   
          else   if   ( key   >   node . key )   
          {   
              Node   rchild   =   insert ( node . right ,   key );   
              node . right   =   rchild ;   

              // Set parent of root of right subtree  
              rchild . parent   =   node ;   
          }   

          /* return the (unchanged) Node pointer */ 
          return   node ;   
      }   

      // Driver code  
      public   static   void   Main ( String []   args )   
      {   
          /* Let us create following BST  
                 50  
             / \  
             30 70  
             / \ / \  
         20 40 60 80 */ 
          Node   root   =   null ;   
          root   =   insert ( root ,   50 );   
          insert ( root ,   30 );   
          insert ( root ,   20 );   
          insert ( root ,   40 );   
          insert ( root ,   70 );   
          insert ( root ,   60 );   
          insert ( root ,   80 );   

          // print iNorder traversal of the BST  
          inorder ( root );   
      }   
 }
```

## Tests

- [`Solution1757_BinarySearchTreeInsertParentPointer_Approach1Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1757_binary_search_tree_insert_parent_pointer/java/Solution1757_BinarySearchTreeInsertParentPointer_Approach1Test.java)
- [`Solution1757_BinarySearchTreeInsertParentPointer_Approach2Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1757_binary_search_tree_insert_parent_pointer/java/Solution1757_BinarySearchTreeInsertParentPointer_Approach2Test.java)

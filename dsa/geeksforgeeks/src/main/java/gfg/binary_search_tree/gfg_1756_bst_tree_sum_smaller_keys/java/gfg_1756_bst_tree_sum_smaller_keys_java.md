[← Back to topic](../../binary_search_tree_README.md)

# Bst Tree Sum Smaller Keys (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/bst-tree-sum-smaller-keys/](https://www.geeksforgeeks.org/bst-tree-sum-smaller-keys/)

---

Given a ****Binary Search Tree****(BST), convert it to a Binary Tree such that every ****key**** of the original BST is changed to a key plus the ****sum**** of all ****smaller keys**** in BST.

****Examples:****

> ****Input**** :
> 
> ![BST-to-a-Tree-with-sum-of-all-smaller-keys](./images/gfg_1756_bst_tree_sum_smaller_keys_diagram_1.webp)
> 
> ****Output:****
> 
> ![BST-to-a-Tree-with-sum-of-all-smaller-keys-2](./images/gfg_1756_bst_tree_sum_smaller_keys_diagram_2.webp)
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

## Java Solutions

### Approach 1 — [`Solution1756_BstTreeSumSmallerKeys_Approach1.java`](./Solution1756_BstTreeSumSmallerKeys_Approach1.java)

```java
// Java program to transform a BST
// to lesser sum tree

import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int x) {
        data = x;
        left = right = null;
    }
}

public class Solution1756_BstTreeSumSmallerKeys_Approach1 {

    // Recursive function to transform the BST
    // to hold the sum of all smaller or equal keys
    static void transformToSmallerSumTree(Node root, int[] sum) {
        if (root == null) {
            return;
        }

        // Traverse the left subtree first (smaller values)
        transformToSmallerSumTree(root.left, sum);

        // Update the sum and the current node's value
        // Running sum of all smaller keys
        sum[0] += root.data;

        // Update the node's value to the sum
        root.data = sum[0];

        // Traverse the right subtree (larger values)
        transformToSmallerSumTree(root.right, sum);
    }

    // Function to initiate the transformation
    static void transformTree(Node root) {

        // Variable to store cumulative sum
        int[] sum = {0};
        transformToSmallerSumTree(root, sum);
    }

    static void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        // Constructing the BST
        //     11
        //    /  \
        //   2    29
        //  / \   / \
        // 1   7 15  40
        //             \
        //              50

        Node root = new Node(11);
        root.left = new Node(2);
        root.right = new Node(29);
        root.left.left = new Node(1);
        root.left.right = new Node(7);
        root.right.left = new Node(15);
        root.right.right = new Node(40);
        root.right.right.right = new Node(50);

        transformTree(root);
        inorder(root);
        System.out.println();
    }
}
```

### Approach 2 — [`Solution1756_BstTreeSumSmallerKeys_Approach2.java`](./Solution1756_BstTreeSumSmallerKeys_Approach2.java)

```java
import java.util.*;
public class Solution1756_BstTreeSumSmallerKeys_Approach2   { 
      int   data ; 
      Solution1756_BstTreeSumSmallerKeys_Approach2   left ,   right ; 

      Solution1756_BstTreeSumSmallerKeys_Approach2 ( int   x )   { 
          data   =   x ; 
          left   =   right   =   null ; 
      } 
 }
```

### Approach 3 — [`Solution1756_BstTreeSumSmallerKeys_Approach3.java`](./Solution1756_BstTreeSumSmallerKeys_Approach3.java)

```java
import java.util.*;
public class Solution1756_BstTreeSumSmallerKeys_Approach3   { 

      // Recursive function to transform the BST 
      // to hold the sum of all smaller or equal keys 
      static   void   transformToSmallerSumTree ( Node   root ,   int []   sum )   { 
          if   ( root   ==   null )   { 
              return ; 
          } 

          // Traverse the left subtree first (smaller values) 
          transformToSmallerSumTree ( root . left ,   sum ); 

          // Update the sum and the current node's value 
          // Running sum of all smaller keys 
          sum [ 0 ]   +=   root . data ; 

          // Update the node's value to the sum 
          root . data   =   sum [ 0 ] ; 

          // Traverse the right subtree (larger values) 
          transformToSmallerSumTree ( root . right ,   sum ); 
      } 

      // Function to initiate the transformation 
      static   void   transformTree ( Node   root )   { 

          // Variable to store cumulative sum 
          int []   sum   =   { 0 }; 
          transformToSmallerSumTree ( root ,   sum ); 
      } 

      static   void   inorder ( Node   root )   { 
          if   ( root   ==   null )   { 
              return ; 
          } 
          inorder ( root . left ); 
          System . out . print ( root . data   +   " " ); 
          inorder ( root . right ); 
      } 

      public   static   void   main ( String []   args )   { 

          // Constructing the BST 
          //     11 
          //    /  \ 
          //   2    29 
          //  / \   / \ 
          // 1   7 15  40 
          //             \ 
          //              50 

          Node   root   =   new   Node ( 11 ); 
          root . left   =   new   Node ( 2 ); 
          root . right   =   new   Node ( 29 ); 
          root . left . left   =   new   Node ( 1 ); 
          root . left . right   =   new   Node ( 7 ); 
          root . right . left   =   new   Node ( 15 ); 
          root . right . right   =   new   Node ( 40 ); 
          root . right . right . right   =   new   Node ( 50 ); 

          transformTree ( root ); 
          inorder ( root ); 
          System . out . println (); 
      } 
 }
```

### Approach 4 — [`Solution1756_BstTreeSumSmallerKeys_Approach4.java`](./Solution1756_BstTreeSumSmallerKeys_Approach4.java)

```java
import java.util.*;
public class Solution1756_BstTreeSumSmallerKeys_Approach4   { 
      public   int   data ; 
      public   Solution1756_BstTreeSumSmallerKeys_Approach4   left ,   right ; 

      public   Solution1756_BstTreeSumSmallerKeys_Approach4 ( int   x )   { 
          data   =   x ; 
          left   =   right   =   null ; 
      } 
 }
```

### Approach 5 — [`Solution1756_BstTreeSumSmallerKeys_Approach5.java`](./Solution1756_BstTreeSumSmallerKeys_Approach5.java)

```java
import java.util.*;
public class Solution1756_BstTreeSumSmallerKeys_Approach5   { 

      // Recursive function to transform the BST 
      // to hold the sum of all smaller or equal keys 
      static   void   transformToSmallerSumTree ( Node   root ,   ref   int   sum )   { 
          if   ( root   ==   null )   { 
              return ; 
          } 

          // Traverse the left subtree first (smaller values) 
          transformToSmallerSumTree ( root . left ,   ref   sum ); 

          // Update the sum and the current node's value 
          // Running sum of all smaller keys 
          sum   +=   root . data ; 

          // Update the node's value to the sum 
          root . data   =   sum ; 

          // Traverse the right subtree (larger values) 
          transformToSmallerSumTree ( root . right ,   ref   sum ); 
      } 

      // Function to initiate the transformation 
      static   void   transformTree ( Node   root )   { 

          // Variable to store cumulative sum 
          int   sum   =   0 ; 
          transformToSmallerSumTree ( root ,   ref   sum ); 
      } 

      static   void   inorder ( Node   root )   { 
          if   ( root   ==   null )   { 
              return ; 
          } 
          inorder ( root . left ); 
          Console . Write ( root . data   +   " " ); 
          inorder ( root . right ); 
      } 

      static   void   Main ( string []   args )   { 

          // Constructing the BST 
          //     11 
          //    /  \ 
          //   2    29 
          //  / \   / \ 
          // 1   7 15  40 
          //             \ 
          //              50 

          Node   root   =   new   Node ( 11 ); 
          root . left   =   new   Node ( 2 ); 
          root . right   =   new   Node ( 29 ); 
          root . left . left   =   new   Node ( 1 ); 
          root . left . right   =   new   Node ( 7 ); 
          root . right . left   =   new   Node ( 15 ); 
          root . right . right   =   new   Node ( 40 ); 
          root . right . right . right   =   new   Node ( 50 ); 

          transformTree ( root ); 
          inorder ( root ); 
          Console . WriteLine (); 
      } 
 }
```

## Tests

- [`Solution1756_BstTreeSumSmallerKeys_Approach1Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1756_bst_tree_sum_smaller_keys/java/Solution1756_BstTreeSumSmallerKeys_Approach1Test.java)
- [`Solution1756_BstTreeSumSmallerKeys_Approach2Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1756_bst_tree_sum_smaller_keys/java/Solution1756_BstTreeSumSmallerKeys_Approach2Test.java)
- [`Solution1756_BstTreeSumSmallerKeys_Approach3Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1756_bst_tree_sum_smaller_keys/java/Solution1756_BstTreeSumSmallerKeys_Approach3Test.java)
- [`Solution1756_BstTreeSumSmallerKeys_Approach4Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1756_bst_tree_sum_smaller_keys/java/Solution1756_BstTreeSumSmallerKeys_Approach4Test.java)
- [`Solution1756_BstTreeSumSmallerKeys_Approach5Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1756_bst_tree_sum_smaller_keys/java/Solution1756_BstTreeSumSmallerKeys_Approach5Test.java)

[← Back to topic](../../binary_search_tree_README.md)

# Add Greater Values Every Node Given Bst (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/add-greater-values-every-node-given-bst/](https://www.geeksforgeeks.org/add-greater-values-every-node-given-bst/)

---

Given a Binary Search Tree (BST), the task is to modify it so that all greater and equal values in the given BST are added to every node. 

****Examples:****

> ****Input:****
> 
> ![Add-all-greater-values-to-every-node-in-a-given-BST](./images/gfg_1754_add_greater_values_every_node_given_bst_diagram_1.webp)
> 
> ****Output:****
> 
> ![Add-all-greater-values-to-every-node-in-a-given-BST-2](./images/gfg_1754_add_greater_values_every_node_given_bst_diagram_2.webp)
> 
>   
> ****Explanation:**** The above tree represents the greater sum tree where each node contains the sum of all nodes greater than or equal to that node in original tree.
> 
>   * The root node 50 becomes 260 (sum of 50 + 60 + 70 + 80).
>   * The left child of 50 becomes 330 (sum of 30 + 40 + 50 + 60 + 70 + 80).
>   * The right child of 50 becomes 150 (70 + 80) and so on.
> 

[Try It Yourself![redirect icon](./images/gfg_1754_add_greater_values_every_node_given_bst_diagram_3.svg)](https://www.geeksforgeeks.org/problems/add-all-greater-values-to-every-node-in-a-bst/1)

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

## Java Solutions

### Approach 1 — [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach1.java`](./Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach1.java)

```java
import java.io.*;
import java.math.*;
import java.util.*;

public class Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach1 {
    int data;
    Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach1 left, right;

    public Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach1(int d) {
        data = d;
        left = right = null;
    }
}
```

### Approach 2 — [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach10.java`](./Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach10.java)

```java
import java.util.*;
public class Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach10   { 
      public   int   data ; 
      public   Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach10   left ,   right ; 

      public   Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach10 ( int   value )   { 
          data   =   value ; 
          left   =   right   =   null ; 
      } 
 }
```

### Approach 3 — [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach2.java`](./Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach2.java)

```java
import java.util.*;
public class Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach2 {
    public int data;
    public Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach2 left, right;

    public Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach2(int val) {
        data = val;
        left = right = null;
    }
}
```

### Approach 4 — [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach3.java`](./Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach3.java)

```java
import java.util.*;
// Java program to transform a BST to
// sum tree
import java.util.HashMap;

class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = null;
        right = null;
    }
}

public class Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach3 {
    
    // Function to find nodes having greater value than
   // current node.
    static void findGreaterNodes(Node root, Node curr, 
                                 HashMap<Node, Integer> mp) {
        if (root == null) return;

        // if value is greater than equal to node, 
        // then increment it in the map
        if (root.data >= curr.data)
            mp.put(curr, mp.getOrDefault(curr, 0) + root.data);

        findGreaterNodes(root.left, curr, mp);
        findGreaterNodes(root.right, curr, mp);
    }

    static void transformToGreaterSumTree(Node curr, Node root,
                                          HashMap<Node, Integer> mp) {
        if (curr == null) {
            return;
        }

        // Find all nodes greater than current node
        findGreaterNodes(root, curr, mp);

        // Recursively check for left and right subtree.
        transformToGreaterSumTree(curr.left, root, mp);
        transformToGreaterSumTree(curr.right, root, mp);
    }

    // Function to update value of each node.
    static void preOrderTrav(Node root, HashMap<Node, Integer> mp) {
        if (root == null) return;

        root.data = mp.getOrDefault(root, 0);

        preOrderTrav(root.left, mp);
        preOrderTrav(root.right, mp);
    }
  
    static Node transformTree(Node root) {
        
        // map to store greater sum for each node.
        HashMap<Node, Integer> mp = new HashMap<>();
        transformToGreaterSumTree(root, root, mp);

        // update the value of nodes
        preOrderTrav(root, mp);
        
        return root;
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
        
        // Representation of input binary tree:
        //           50
        //         /    \
        //        30    70
        //      /  \    / \  
        //     20  40  60  80
        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);
        root.left.left = new Node(20);
        root.left.right = new Node(40);
        root.right.left = new Node(60);
        root.right.right = new Node(80);

        root = transformTree(root);
        inorder(root);
    }
}
```

### Approach 5 — [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach4.java`](./Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach4.java)

```java
import java.util.*;
// Java program to transform a 
// BST to sum tree
class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;
    }
}

public class Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach4 {

    static void transformToGreaterSumTree(Node root, int[] sum) {
        if (root == null) {
            return;
        }

        // Traverse the right subtree first (larger values)
        transformToGreaterSumTree(root.right, sum);

        // Update the sum and the current node's value
        sum[0] += root.data;
        root.data = sum[0];

        // Traverse the left subtree (smaller values)
        transformToGreaterSumTree(root.left, sum);
    }

    static Node transformTree(Node root) {
      
          // Initialize the cumulative sum
        int[] sum = {0}; 
        transformToGreaterSumTree(root, sum);
        return root;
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
      
        // Representation of input binary tree:
        //           50
        //         /    \
        //        30    70
        //      /  \     / \  
        //     20  40  60  80
        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);
        root.left.left = new Node(20);
        root.left.right = new Node(40);
        root.right.left = new Node(60);
        root.right.right = new Node(80);

        root = transformTree(root);
        inorder(root);
    }
}
```

### Approach 6 — [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach5.java`](./Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach5.java)

```java
import java.util.*;
public class Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach5   { 
      int   data ; 
      Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach5   left ,   right ; 

      Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach5 ( int   value )   { 
          data   =   value ; 
          left   =   null ; 
          right   =   null ; 
      } 
 }
```

### Approach 7 — [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach6.java`](./Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach6.java)

```java
import java.util.*;
public class Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach6   { 
      
      // Function to find nodes having greater value than 
     // current node. 
      static   void   findGreaterNodes ( Node   root ,   Node   curr ,   
                                   HashMap < Node ,   Integer >   mp )   { 
          if   ( root   ==   null )   return ; 

          // if value is greater than equal to node,  
          // then increment it in the map 
          if   ( root . data   >=   curr . data ) 
              mp . put ( curr ,   mp . getOrDefault ( curr ,   0 )   +   root . data ); 

          findGreaterNodes ( root . left ,   curr ,   mp ); 
          findGreaterNodes ( root . right ,   curr ,   mp ); 
      } 

      static   void   transformToGreaterSumTree ( Node   curr ,   Node   root , 
                                            HashMap < Node ,   Integer >   mp )   { 
          if   ( curr   ==   null )   { 
              return ; 
          } 

          // Find all nodes greater than current node 
          findGreaterNodes ( root ,   curr ,   mp ); 

          // Recursively check for left and right subtree. 
          transformToGreaterSumTree ( curr . left ,   root ,   mp ); 
          transformToGreaterSumTree ( curr . right ,   root ,   mp ); 
      } 

      // Function to update value of each node. 
      static   void   preOrderTrav ( Node   root ,   HashMap < Node ,   Integer >   mp )   { 
          if   ( root   ==   null )   return ; 

          root . data   =   mp . getOrDefault ( root ,   0 ); 

          preOrderTrav ( root . left ,   mp ); 
          preOrderTrav ( root . right ,   mp ); 
      } 
    
      static   Node   transformTree ( Node   root )   { 
          
          // map to store greater sum for each node. 
          HashMap < Node ,   Integer >   mp   =   new   HashMap <> (); 
          transformToGreaterSumTree ( root ,   root ,   mp ); 

          // update the value of nodes 
          preOrderTrav ( root ,   mp ); 
          
          return   root ; 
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
          
          // Representation of input binary tree: 
          //           50 
          //         /    \ 
          //        30    70 
          //      /  \    / \   
          //     20  40  60  80 
          Node   root   =   new   Node ( 50 ); 
          root . left   =   new   Node ( 30 ); 
          root . right   =   new   Node ( 70 ); 
          root . left . left   =   new   Node ( 20 ); 
          root . left . right   =   new   Node ( 40 ); 
          root . right . left   =   new   Node ( 60 ); 
          root . right . right   =   new   Node ( 80 ); 

          root   =   transformTree ( root ); 
          inorder ( root ); 
      } 
 }
```

### Approach 8 — [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach7.java`](./Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach7.java)

```java
import java.util.*;
public class Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach7   { 
      public   int   data ; 
      public   Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach7   left ,   right ; 

      public   Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach7 ( int   value )   { 
          data   =   value ; 
          left   =   null ; 
          right   =   null ; 
      } 
 }
```

### Approach 9 — [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach8.java`](./Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach8.java)

```java
import java.util.*;
public class Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach8   { 
      
      // Function to find nodes having greater value 
        // than current node. 
      static   void   FindGreaterNodes ( Node   root ,   Node   curr ,   
                                   Dictionary < Node ,   int >   map )   { 
          if   ( root   ==   null )   return ; 

          // if value is greater than equal to node,  
          // then increment it in the map 
          if   ( root . data   >=   curr . data ) 
              map [ curr ]   +=   root . data ; 

          FindGreaterNodes ( root . left ,   curr ,   map ); 
          FindGreaterNodes ( root . right ,   curr ,   map ); 
      } 

      static   void   TransformToGreaterSumTree ( Node   curr ,   Node   root ,   
                                            Dictionary < Node ,   int >   map )   { 
          if   ( curr   ==   null )   { 
              return ; 
          } 

          // Find all nodes greater than 
            // current node 
          map [ curr ]   =   0 ; 
          FindGreaterNodes ( root ,   curr ,   map ); 

          // Recursively check for left and right subtree. 
          TransformToGreaterSumTree ( curr . left ,   root ,   map ); 
          TransformToGreaterSumTree ( curr . right ,   root ,   map ); 
      } 

      // Function to update value of each node. 
      static   void   PreOrderTrav ( Node   root ,   Dictionary < Node ,   int >   map )   { 
          if   ( root   ==   null )   return ; 

          root . data   =   map . ContainsKey ( root )   ?   map [ root ]   :   root . data ; 

          PreOrderTrav ( root . left ,   map ); 
          PreOrderTrav ( root . right ,   map ); 
      } 
    
      static   Node   transformTree ( Node   root )   { 
          
          // map to store greater sum for each node. 
          Dictionary < Node ,   int >   map   =   new   Dictionary < Node ,   int > (); 
          TransformToGreaterSumTree ( root ,   root ,   map ); 

          // update the value of nodes 
          PreOrderTrav ( root ,   map ); 
          
          return   root ; 
      } 

      static   void   Inorder ( Node   root )   { 
          if   ( root   ==   null )   { 
              return ; 
          } 
          Inorder ( root . left ); 
          Console . Write ( root . data   +   " " ); 
          Inorder ( root . right ); 
      } 

      static   void   Main ( string []   args )   { 
          
          // Representation of input binary tree: 
          //           50 
          //         /    \ 
          //        30    70 
          //      /  \    / \   
          //     20  40  60  80 
          Node   root   =   new   Node ( 50 ); 
          root . left   =   new   Node ( 30 ); 
          root . right   =   new   Node ( 70 ); 
          root . left . left   =   new   Node ( 20 ); 
          root . left . right   =   new   Node ( 40 ); 
          root . right . left   =   new   Node ( 60 ); 
          root . right . right   =   new   Node ( 80 ); 

          root   =   transformTree ( root ); 
          Inorder ( root ); 
      } 
 }
```

### Approach 10 — [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach9.java`](./Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach9.java)

```java
import java.util.*;
public class Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach9   { 
      int   data ; 
      Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach9   left ,   right ; 

      Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach9 ( int   value )   { 
          data   =   value ; 
          left   =   right   =   null ; 
      } 
 }
```

## Tests

- [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach1Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1754_add_greater_values_every_node_given_bst/java/Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach1Test.java)
- [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach10Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1754_add_greater_values_every_node_given_bst/java/Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach10Test.java)
- [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach2Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1754_add_greater_values_every_node_given_bst/java/Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach2Test.java)
- [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach3Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1754_add_greater_values_every_node_given_bst/java/Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach3Test.java)
- [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach4Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1754_add_greater_values_every_node_given_bst/java/Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach4Test.java)
- [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach5Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1754_add_greater_values_every_node_given_bst/java/Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach5Test.java)
- [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach6Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1754_add_greater_values_every_node_given_bst/java/Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach6Test.java)
- [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach7Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1754_add_greater_values_every_node_given_bst/java/Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach7Test.java)
- [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach8Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1754_add_greater_values_every_node_given_bst/java/Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach8Test.java)
- [`Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach9Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1754_add_greater_values_every_node_given_bst/java/Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach9Test.java)

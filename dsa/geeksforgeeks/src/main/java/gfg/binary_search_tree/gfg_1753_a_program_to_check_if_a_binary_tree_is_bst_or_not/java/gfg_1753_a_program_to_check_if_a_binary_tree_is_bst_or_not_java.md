[← Back to topic](../../binary_search_tree_README.md)

# A Program To Check If A Binary Tree Is Bst Or Not (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/a-program-to-check-if-a-binary-tree-is-bst-or-not/](https://www.geeksforgeeks.org/a-program-to-check-if-a-binary-tree-is-bst-or-not/)

---

Given the ****root**** of a binary tree, check whether it is a Binary Search Tree (BST) or not. A binary tree is considered a BST if it satisfies the following properties:

  * All nodes in the left subtree of a node have values less than the node's value.
  * All nodes in the right subtree of a node have values greater than the node's value.
  * Both the left and right subtrees are also Binary Search Trees.

Return true if the given binary tree is a BST; otherwise, return false.

****Examples:****

> ****Input:****
> 
> ![420046837](./images/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not_diagram_1.webp)
> 
> ****Output:**** false  
> ****Explanation:**** In the right subtree of node 10, all values must be greater than 10, but 9 < 10\. Hence, the tree is not a BST.
> 
> ![420046836](./images/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not_diagram_2.webp)
> 
> ****Output:**** true  
> ****Explanation:**** Every node satisfies the BST property. Hence, the given binary tree is a valid BST.

[Try It Yourself![redirect icon](./images/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not_diagram_3.svg)](https://www.geeksforgeeks.org/problems/check-for-bst/1)

Table of Content

  * Using Specified range of Min and Max Values - O(n) Time and O(h) Space
  * Using Inorder Traversal - O(n) Time and O(h) Space
  * Using Morris Traversal - O(n) Time and O(1) Space

### Using Specified range of Min and Max Values - O(n) Time and O(h) Space

> The idea is to maintain a valid range (min, max) for every node. Initially, the root node can have any value within the range (-∞, +∞). 
> 
> While traversing the tree, update the valid range for each subtree. 
> 
>   * For the left subtree, the upper bound becomes the current node's value. 
>   * For the right subtree, the lower bound becomes the current node's value. 
> 

> 
> If any node lies outside its valid range, the tree is not a BST. If all nodes satisfy their respective ranges, the binary tree is a valid BST.

  

  
**Output**

###  Using Inorder Traversal - O(n) Time and O(h) Space

> The idea is based on the property that the[ inorder traversal ](https://www.geeksforgeeks.org/dsa/inorder-traversal-of-binary-tree/)of a Binary Search Tree (BST) always visits nodes in strictly increasing order. 
> 
> Perform an inorder traversal of the given binary tree while keeping track of the previously visited node. If the value of the current node is not greater than the previous node's value at any point, the tree is not a BST. 
> 
> If all the visited values are in strictly increasing order, the binary tree is a valid BST.

  
**Output**

###  Using Morris Traversal - O(n) Time and O(1) Space

> The idea is to perform an inorder traversal without using recursion or a stack. 
> 
> [Morris Traversal ](https://www.geeksforgeeks.org/dsa/inorder-tree-traversal-without-recursion-and-without-stack/)temporarily creates links between nodes so that the tree can be traversed using constant extra space. During the traversal, keep track of the previously visited node. 
> 
> If the value of the current node is not greater than the previous node's value, the tree is not a BST. Otherwise, if all the nodes are visited in strictly increasing order, the binary tree is a valid BST. 
> 
> After visiting a node, all the temporary links are removed, restoring the original tree.

  
**Output**

---

## Java Solutions

### Approach 1 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1.java`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1.java)

```java
import java.io.*;
import java.util.*;
import java.util.LinkedList;
import java.util.Queue;

public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1 {
    int data;
    Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1 left;
    Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1 right;

    Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}
```

### Approach 2 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach10.java`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach10.java)

```java
import java.util.*;
public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach10   { 
    
      // Recursive Function for inorder traversal 
      static   boolean   inorder ( Node   root ,   int []   prev )   { 
          if   ( root   ==   null ) 
              return   true ; 

          // Recursively check the left subtree 
          if   ( ! inorder ( root . left ,   prev )) 
              return   false ; 

          // Check the current node value  
          // against the previous value 
          if   ( prev [ 0 ]   >=   root . data ) 
              return   false ; 

          prev [ 0 ]   =   root . data ; 

          // Recursively check the right subtree 
          return   inorder ( root . right ,   prev ); 
      } 
      
      // Function to check if the entire binary tree is a BST 
      static   boolean   isBST ( Node   root )   { 
          int []   prev   =   { Integer . MIN_VALUE }; 
          return   inorder ( root ,   prev ); 
      } 

      public   static   void   main ( String []   args )   { 
        
          // Create a sample binary tree 
          //     10 
          //    /  \ 
          //   5    20 
          //        / \ 
          //       9   25 
          Node   root   =   new   Node ( 10 ); 
          root . left   =   new   Node ( 5 ); 
          root . right   =   new   Node ( 20 ); 
          root . right . left   =   new   Node ( 9 ); 
          root . right . right   =   new   Node ( 25 ); 
        
       	 if   ( isBST ( root ))   { 
              System . out . println ( "true" ); 
          } 
          else   { 
              System . out . println ( "false" ); 
          } 
      } 
 }
```

### Approach 3 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach11.java`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach11.java)

```java
import java.util.*;
public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach11   { 
    
      // Recursive Function for inorder traversal 
      static   bool   inorder ( Node   root ,   ref   int   prev )   { 
          if   ( root   ==   null ) 
              return   true ; 

          // Recursively check the left subtree 
          if   ( ! inorder ( root . left ,   ref   prev )) 
              return   false ; 

          // Check the current node value  
          // against the previous value 
          if   ( prev   >=   root . data ) 
              return   false ; 

          prev   =   root . data ; 

          // Recursively check the right subtree 
          return   inorder ( root . right ,   ref   prev ); 
      } 
      
      // Function to check if the entire binary tree is a BST 
      static   bool   isBST ( Node   root )   { 
          int   prev   =   int . MinValue ; 
          return   inorder ( root ,   ref   prev ); 
      } 

      static   void   Main ()   { 
        
          // Create a sample binary tree 
          //     10 
          //    /  \ 
          //   5    20 
          //        / \ 
          //       9   25 

          Node   root   =   new   Node ( 10 ); 
          root . left   =   new   Node ( 5 ); 
          root . right   =   new   Node ( 20 ); 
          root . right . left   =   new   Node ( 9 ); 
          root . right . right   =   new   Node ( 25 ); 

          if   ( isBST ( root ))   { 
              Console . WriteLine ( "true" ); 
          } 
          else   { 
              Console . WriteLine ( "false" ); 
          } 
      } 
 }
```

### Approach 4 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach12.java`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach12.java)

```java
import java.util.*;
public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach12   { 

      // Function to check if the binary tree  
   	 // is a BST using Morris Traversal 
      static   boolean   isBST ( Node   root )   { 
          Node   curr   =   root ; 
          Node   pre ; 
          int   prevValue   =   Integer . MIN_VALUE ; 

          while   ( curr   !=   null )   { 
              if   ( curr . left   ==   null )   { 
                  if   ( curr . data   <=   prevValue )   { 
                    
                      // Not in ascending order 
                      return   false ; 
                  } 
                  prevValue   =   curr . data ; 
                  curr   =   curr . right ; 
              }   else   { 
                
                  // Find the inorder predecessor of curr 
                  pre   =   curr . left ; 
                  while   ( pre . right   !=   null   &&   pre . right   !=   curr )   { 
                      pre   =   pre . right ; 
                  } 

                  if   ( pre . right   ==   null )   { 
                    
                      // Create a temporary thread  
                      // to the curr node 
                      pre . right   =   curr ; 
                      curr   =   curr . left ; 
                  }   else   { 
                      pre . right   =   null ; 
                      if   ( curr . data   <=   prevValue )   { 
                        
                          // Not in ascending order 
                          return   false ; 
                      } 
                      prevValue   =   curr . data ; 
                      curr   =   curr . right ; 
                  } 
              } 
          } 

          return   true ; 
      } 

      public   static   void   main ( String []   args )   { 
        
          // Create a sample binary tree 
          //     10 
          //    /  \ 
          //   5    20 
          //        / \ 
          //       9   25 
          Node   root   =   new   Node ( 10 ); 
          root . left   =   new   Node ( 5 ); 
          root . right   =   new   Node ( 20 ); 
          root . right . left   =   new   Node ( 9 ); 
          root . right . right   =   new   Node ( 25 ); 
        
       	 if   ( isBST ( root ))   { 
              System . out . println ( "true" ); 
          } 
          else   { 
              System . out . println ( "false" ); 
          } 
      } 
 }
```

### Approach 5 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach13.java`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach13.java)

```java
import java.util.*;
public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach13   { 

      // Function to check if the binary tree  
      // is a BST using Morris Traversal 
      static   bool   isBST ( Node   root )   { 
          Node   curr   =   root ; 
          Node   pre ; 
          int   prevValue   =   int . MinValue ; 

          while   ( curr   !=   null )   { 
              if   ( curr . left   ==   null )   { 
                  if   ( curr . data   <=   prevValue )   { 
                    
                      // Not in ascending order 
                      return   false ; 
                  } 
                  prevValue   =   curr . data ; 
                  curr   =   curr . right ; 
              }   else   { 
                
                  // Find the inorder predecessor of curr 
                  pre   =   curr . left ; 
                  while   ( pre . right   !=   null   &&   pre . right   !=   curr )   { 
                      pre   =   pre . right ; 
                  } 

                  if   ( pre . right   ==   null )   { 
                    
                      // Create a temporary  
                      // thread to the curr node 
                      pre . right   =   curr ; 
                      curr   =   curr . left ; 
                  }   else   { 
                      pre . right   =   null ; 

                      if   ( curr . data   <=   prevValue )   { 
                        
                          // Not in ascending order 
                          return   false ; 
                      } 
                      prevValue   =   curr . data ; 
                      curr   =   curr . right ; 
                  } 
              } 
          } 

          return   true ; 
      } 

      static   void   Main ()   { 
        
          // Create a sample binary tree 
          //     10 
          //    /  \ 
          //   5    20 
          //        / \ 
          //       9   25 

          Node   root   =   new   Node ( 10 ); 
          root . left   =   new   Node ( 5 ); 
          root . right   =   new   Node ( 20 ); 
          root . right . left   =   new   Node ( 9 ); 
          root . right . right   =   new   Node ( 25 ); 

          if   ( isBST ( root ))   { 
              Console . WriteLine ( "true" ); 
          } 
          else   { 
              Console . WriteLine ( "false" ); 
          } 
      } 
 }
```

### Approach 6 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach2.java`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach2.java)

```java
import java.util.*;
public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach2 {
    int data;
    Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach2 left;
    Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach2 right;

    Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach2(int val) {
        data = val;
        left = right = null;
    }
}
```

### Approach 7 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach3.java`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach3.java)

```java
import java.util.*;
public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach3 {
    public int data;
    public Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach3 left, right;

    public Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach3(int x) {
        data = x;
        left = null;
        right = null;
    }
}
```

### Approach 8 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach4.java`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach4.java)

```java
import java.util.*;
public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach4 {
    public int data;
    public Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach4 left, right;

    public Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach4(int x) {
        data = x;
        left = null;
        right = null;
    }
}
```

### Approach 9 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach5.java`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach5.java)

```java
import java.util.*;
// Node structure
class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;
    }
}

public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach5 {
  
    // Helper function to check if a tree is BST within a given range
    static boolean isBSTUtil(Node node, int min, int max) {
        if (node == null) return true;

        // If the current node's data 
        // is not in the valid range, 
        // return false
        if (node.data < min || node.data > max) return false;

        // Recursively check the left and 
        // right subtrees with updated ranges
        return isBSTUtil(node.left, min, node.data - 1) &&
               isBSTUtil(node.right, node.data + 1, max);
    }
    
    // Function to check if the entire binary tree is a BST
    static boolean isBST(Node root) {
        return isBSTUtil(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public static void main(String[] args) {
      
        // Create a sample binary tree
        //     10
        //    /  \
        //   5    20
        //        / \
        //       9   25
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(20);
        root.right.left = new Node(9);
        root.right.right = new Node(25);
      
      	if (isBST(root)) {
            System.out.println("true");
        }
        else {
            System.out.println("false");
        }
    }
}
```

### Approach 10 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach6.java`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach6.java)

```java
import java.util.*;
// Node structure
class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;
    }
}

public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach6 {
  
    // Recursive Function for inorder traversal
    static boolean inorder(Node root, int[] prev) {
        if (root == null)
            return true;

        // Recursively check the left subtree
        if (!inorder(root.left, prev))
            return false;

        // Check the current node value 
        // against the previous value
        if (prev[0] >= root.data)
            return false;

        prev[0] = root.data;

        // Recursively check the right subtree
        return inorder(root.right, prev);
    }
    
    // Function to check if the entire binary tree is a BST
    static boolean isBST(Node root) {
        int[] prev = {Integer.MIN_VALUE};
        return inorder(root, prev);
    }

    public static void main(String[] args) {
      
        // Create a sample binary tree
        //     10
        //    /  \
        //   5    20
        //        / \
        //       9   25
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(20);
        root.right.left = new Node(9);
        root.right.right = new Node(25);
      
      	if (isBST(root)) {
            System.out.println("true");
        }
        else {
            System.out.println("false");
        }
    }
}
```

### Approach 11 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach7.java`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach7.java)

```java
import java.util.*;
// Node structure
class Node {
	int data;
	Node left, right;

	Node(int value) {
        data = value;
        left = right = null;
	}
}

public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach7 {

    // Function to check if the binary tree 
  	// is a BST using Morris Traversal
    static boolean isBST(Node root) {
        Node curr = root;
        Node pre;
        int prevValue = Integer.MIN_VALUE;

        while (curr != null) {
            if (curr.left == null) {
                if (curr.data <= prevValue) {
                  
                    // Not in ascending order
                    return false;
                }
                prevValue = curr.data;
                curr = curr.right;
            } else {
              
                // Find the inorder predecessor of curr
                pre = curr.left;
                while (pre.right != null && pre.right != curr) {
                    pre = pre.right;
                }

                if (pre.right == null) {
                  
                    // Create a temporary thread 
                    // to the curr node
                    pre.right = curr;
                    curr = curr.left;
                } else {
                    pre.right = null;
                    if (curr.data <= prevValue) {
                      
                        // Not in ascending order
                        return false;
                    }
                    prevValue = curr.data;
                    curr = curr.right;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
      
        // Create a sample binary tree
        //     10
        //    /  \
        //   5    20
        //        / \
        //       9   25
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(20);
        root.right.left = new Node(9);
        root.right.right = new Node(25);
      
      	if (isBST(root)) {
            System.out.println("true");
        }
        else {
            System.out.println("false");
        }
    }
}
```

### Approach 12 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach8.java`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach8.java)

```java
import java.util.*;
public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach8   { 
      int   data ; 
      Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach8   left ,   right ; 

      Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach8 ( int   value )   { 
          data   =   value ; 
          left   =   right   =   null ; 
      } 
 }
```

### Approach 13 — [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach9.java`](./Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach9.java)

```java
import java.util.*;
public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach9   { 
      public   int   data ; 
      public   Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach9   left ,   right ; 

      public   Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach9 ( int   value )   { 
          data   =   value ; 
          left   =   right   =   null ; 
      } 
 }
```

## Tests

- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/java/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1Test.java)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach10Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/java/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach10Test.java)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach11Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/java/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach11Test.java)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach12Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/java/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach12Test.java)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach13Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/java/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach13Test.java)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach2Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/java/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach2Test.java)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach3Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/java/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach3Test.java)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach4Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/java/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach4Test.java)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach5Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/java/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach5Test.java)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach6Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/java/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach6Test.java)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach7Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/java/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach7Test.java)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach8Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/java/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach8Test.java)
- [`Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach9Test.java`](../../../../../../test/java/gfg/binary_search_tree/gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not/java/Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach9Test.java)

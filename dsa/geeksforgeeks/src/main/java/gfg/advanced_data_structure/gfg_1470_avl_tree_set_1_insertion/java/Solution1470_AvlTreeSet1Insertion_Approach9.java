package gfg.advanced_data_structure.gfg_1470_avl_tree_set_1_insertion.java;

// Problem: Avl Tree Set 1 Insertion
// Source: https://www.geeksforgeeks.org/avl-tree-set-1-insertion/

import java.util.*;
/**
 * AVL tree is a self-balancing Binary Search Tree (BST) where the difference between heights of left
 * and right subtrees cannot be more than one for all nodes. Insertion in an AVL Tree follows the same
 * basic rules as in a Binary Search Tree (BST):
 * A new key is placed in its correct position based on BST rules (left < node < right).
 * After the insertion, the balance factor of each node is checked during the path back up to the root.
 * If any node becomes unbalanced (i.e., its balance factor becomes less than -1 or greater than +1), a
 * rotation is required to restore the AVL property.
 * Following are two basic rotation operations that can be performed to balance a BST without violating
 * the BST property (keys(left) < key(root) < keys(right)).
 * Left Rotation
 * Right Rotation
 * How do we decide which rotation to apply?  After we insert a new key into an already existing AVL
 * Tree. We first do normal BST insert. After this operation, if AVL tree balanced property is not
 * violated, we are done with the insertion. Otherwise, there are four cases that arise.
 * LL: Insertion in the left subtree of the left child. Fixed using right rotation.
 * RR: Insertion in the right subtree of the right child. Fixed using left rotation.
 * LR: Insertion in the right subtree of the left child. Fixed using left rotation followed by right
 * rotation.
 * RL: Insertion in the left subtree of the right child. Fixed using right rotation followed by left
 * rotation.
 * How do quickly know balance factor of a node?  We augment the standard BST node structure and add a
 * height field that stores height of the current node. We maintain this field during rotations. Using
 * this field's value of left and right subtrees, we quickly know balance factor of the current node.
 * Approach: The idea is to use recursive BST insert, after insertion, we get pointers to all ancestors
 * one by one in a bottom-up manner. So we don't need a parent pointer to travel up. The recursive code
 * itself travels up and visits all the ancestors of the newly inserted node.
 * Follow the steps mentioned below to implement the idea:
 * Perform the normal BST insertion.
 * The current node must be one of the ancestors of the newly inserted node. Update the height of the
 * current node.
 * Get the balance factor (left subtree height - right subtree height) of the current node.
 * If the balance factor is greater than 1, then the current node is unbalanced and we are either in
 * the Left Left case or left Right case. To check whether it is left left case or not, compare the
 * newly inserted key with the key in the left subtree root.
 * If the balance factor is less than -1, then the current node is unbalanced and we are either in the
 * Right Right case or Right-Left case. To check whether it is the Right Right case or not, compare the
 * newly inserted key with the key in the right subtree root.
 * Below is the implementation of the above approach:
 * Time Complexity: O(log n), for InsertionAuxiliary Space: O(log n), for recursion call stack as we
 * have written a recursive method to insert
 * The rotation operations (left and right rotate) take constant time as only a few pointers are being
 * changed there. Updating the height and getting the balance factor also takes constant time. So the
 * time complexity of the AVL insert remains the same as the BST insert which is O(h) where h is the
 * height of the tree. Since the AVL tree is balanced, the height is O(logn). So time complexity of AVL
 * insert is O(logn).
 */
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

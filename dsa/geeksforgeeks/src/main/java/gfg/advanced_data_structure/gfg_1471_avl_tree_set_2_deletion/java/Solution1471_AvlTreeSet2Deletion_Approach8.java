package gfg.advanced_data_structure.gfg_1471_avl_tree_set_2_deletion.java;

// Problem: Avl Tree Set 2 Deletion
// Source: https://www.geeksforgeeks.org/avl-tree-set-2-deletion/

import java.util.*;
/**
 * When deleting a node, we need to ensure that the given tree remains AVL, we must augment the
 * standard BST delete operation to perform some re-balancing.
 * Following are two basic operations that can be performed to re-balance a BST without violating the
 * BST property (keys(left) < key(root) < keys(right)).
 * Left Rotation
 * Right Rotation
 * Example:
 * Time Complexity: The rotation operations (left and right rotate) take constant time as only few
 * pointers are being changed there. Updating the height and getting the balance factor also take
 * constant time. So the time complexity of AVL delete remains same as BST delete which is O(h) where h
 * is height of the tree. Since AVL tree is balanced, the height is O(log n). So time complexity of AVL
 * delete is O(log n). Auxiliary Space: O(log n) for recursion call stack as we have written a
 * recursive method to delete
 * Summary of Deletion in AVL Trees:
 * Deletion in AVL trees is similar to deletion in a Binary Search Tree (BST), but followed by
 * rebalancing operations.
 * After deleting a node, the balance factor of ancestor nodes may change.
 * If the balance factor goes outside the range of -1 to +1, rotations (LL, RR, LR, RL) are required to
 * restore balance.
 * The type of rotation depends on the balance factors of the affected node and its children.
 * Time complexity of deletion remains O(log n) due to the balanced nature of the tree.
 */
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

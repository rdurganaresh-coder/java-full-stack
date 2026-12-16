package gfg.binary_search_tree.gfg_1756_bst_tree_sum_smaller_keys.java;

// Problem: Bst Tree Sum Smaller Keys
// Source: https://www.geeksforgeeks.org/bst-tree-sum-smaller-keys/

import java.util.*;
/**
 * Given a Binary Search Tree(BST), convert it to a Binary Tree such that every key of the original BST
 * is changed to a key plus the sum of all smaller keys in BST.
 * Examples:
 * Input:
 * Output:
 * Explanation: Every key of the original BST is changed to a key plus the sum of all smaller keys in
 * BST.
 * Approach:
 * The idea is to use recursion to traverse the tree in inorder manner while keeping a running sum of
 * all previously visited nodes. The value of each node is updated to this running sum, which ensure
 * that each node contains the sum of all nodes less than or equal to it.
 * Below is the implementation of the above approach:
 * Time Complexity: O(n),  where n is the number of nodes in given Binary Tree, as it does a simple
 * traversal of the tree.Auxiliary Space:  O(h), where h is the height of tree.
 */
public class Solution1756_BstTreeSumSmallerKeys_Approach4   { 
      public   int   data ; 
      public   Solution1756_BstTreeSumSmallerKeys_Approach4   left ,   right ; 

      public   Solution1756_BstTreeSumSmallerKeys_Approach4 ( int   x )   { 
          data   =   x ; 
          left   =   right   =   null ; 
      } 
 }

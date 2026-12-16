package gfg.binary_search_tree.gfg_1754_add_greater_values_every_node_given_bst.java;

// Problem: Add Greater Values Every Node Given Bst
// Source: https://www.geeksforgeeks.org/add-greater-values-every-node-given-bst/

import java.util.*;
/**
 * Given a Binary Search Tree (BST), the task is to modify it so that all greater and equal values in
 * the given BST are added to every node.
 * Examples:
 * Input:
 * Output:
 * Explanation: The above tree represents the greater sum tree where each node contains the sum of all
 * nodes greater than or equal to that node in original tree.
 * The root node 50  becomes 260 (sum of 50 + 60 + 70 + 80).
 * The left child of 50 becomes 330 (sum of 30 + 40 + 50 + 60 + 70 + 80).
 * The right child of 50 becomes 150 (70 + 80) and so on.
 * Table of Content
 * [Naive Approach] Sum for Each Node - O(n^2) Time and O(n) Space
 * [Expected Approach] Using Single Traversal - O(n) Time and O(h) Space
 */
public class Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach7   { 
      public   int   data ; 
      public   Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach7   left ,   right ; 

      public   Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach7 ( int   value )   { 
          data   =   value ; 
          left   =   null ; 
          right   =   null ; 
      } 
 }

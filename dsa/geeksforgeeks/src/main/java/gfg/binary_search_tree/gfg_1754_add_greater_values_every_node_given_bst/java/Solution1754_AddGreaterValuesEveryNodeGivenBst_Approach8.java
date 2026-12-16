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

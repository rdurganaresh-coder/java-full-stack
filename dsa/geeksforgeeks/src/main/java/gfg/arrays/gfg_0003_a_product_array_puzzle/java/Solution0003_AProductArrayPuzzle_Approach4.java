package gfg.arrays.gfg_0003_a_product_array_puzzle.java;

// Problem: A Product Array Puzzle
// Source: https://www.geeksforgeeks.org/a-product-array-puzzle/

import java.util.*;
/**
 * Given an array arr[] of n integers, construct a product array res[] (of the same size) such that
 * res[i] is equal to the product of all the elements of arr[] except arr[i].
 * Example:
 * Input: arr = [10, 3, 5, 6, 2]Output: [180, 600, 360, 300, 900]Explanation: For i=0, res[i] = 3 * 5 *
 * 6 * 2 is 180.For i = 1, res[i] = 10 * 5 * 6 * 2 is 600.For i = 2, res[i] = 10 * 3 * 6 * 2 is 360.For
 * i = 3, res[i] = 10 * 3 * 5 * 2 is 300.For i = 4, res[i] = 10 * 3 * 5 * 6 is 900.
 * Input: arr = [12, 0]Output: [0, 12]Explanation: For i = 0, res[i] = 0.For i = 1, res[i] = 12.
 * Table of Content
 * [Naive Approach] Using Nested Loops - O(n^2) Time and O(1) Space
 * [Better approach] Using Prefix and Suffix Array - O(n) Time and O(n) Space
 * [Efficient Approach] Using Product Array - O(n) Time and O(1) Space
 */
public class Solution0003_AProductArrayPuzzle_Approach4   { 
      
      static   int []   productExceptSelf ( int []   arr )   { 
          int   n   =   arr . Length ; 
          int []   res   =   new   int [ n ]; 
          Array . Fill ( res ,   1 ); 

          // Compute product of all elements except arr[i] 
          for   ( int   i   =   0 ;   i   <   n ;   i ++ )   { 
              for   ( int   j   =   0 ;   j   <   n ;   j ++ )   { 
                  if   ( i   !=   j )   { 
                      res [ i ]   *=   arr [ j ]; 
                  } 
              } 
          } 

          return   res ; 
      } 

      static   void   Main ( string []   args )   { 
          int []   arr   =   { 10 ,   3 ,   5 ,   6 ,   2 }; 
          int []   res   =   productExceptSelf ( arr ); 
          
          foreach   ( int   val   in   res )   { 
              Console . Write ( val   +   " " ); 
          } 
      } 
 }

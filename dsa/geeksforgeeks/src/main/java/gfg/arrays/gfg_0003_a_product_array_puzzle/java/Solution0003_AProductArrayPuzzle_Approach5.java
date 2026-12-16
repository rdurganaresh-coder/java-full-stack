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
public class Solution0003_AProductArrayPuzzle_Approach5   { 

      static   int []   productExceptSelf ( int []   arr )   { 
          int   n   =   arr . Length ; 
          int []   prefProduct   =   new   int [ n ]; 
          int []   suffProduct   =   new   int [ n ]; 
          int []   res   =   new   int [ n ]; 

          // Construct the prefProduct array 
          prefProduct [ 0 ]   =   1 ; 
          for   ( int   i   =   1 ;   i   <   n ;   i ++ ) 
              prefProduct [ i ]   =   arr [ i   -   1 ]   *   prefProduct [ i   -   1 ]; 

          // Construct the suffProduct array 
          suffProduct [ n   -   1 ]   =   1 ; 
          for   ( int   j   =   n   -   2 ;   j   >=   0 ;   j -- ) 
              suffProduct [ j ]   =   arr [ j   +   1 ]   *   suffProduct [ j   +   1 ]; 

          // Construct the result array using 
          // prefProduct[] and suffProduct[] 
          for   ( int   i   =   0 ;   i   <   n ;   i ++ ) 
              res [ i ]   =   prefProduct [ i ]   *   suffProduct [ i ]; 

          return   res ; 
      } 

      static   void   Main ()   { 
          int []   arr   =   { 10 ,   3 ,   5 ,   6 ,   2 }; 
          int []   res   =   productExceptSelf ( arr ); 

          Console . WriteLine ( string . Join ( " " ,   res )); 
      } 
 }

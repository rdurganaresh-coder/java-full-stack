package gfg.combinatorial.gfg_2155_alexander_bogomolnys_unordered_permutation_algorithm.java;

// Problem: Alexander Bogomolnys Unordered Permutation Algorithm
// Source: https://www.geeksforgeeks.org/alexander-bogomolnys-unordered-permutation-algorithm/

import java.util.*;
/**
 * Alexander Bogomolny's algorithm is used to permute first N natural numbers. Given the value of N, we
 * have to output all the permutations of numbers from 1 to N.Examples:
 * Input : 2
 * Output : 1 2
 *          2 1
 *
 * Input : 3
 * Output : 1 2 3
 *          1 3 2
 *          2 1 3
 *          3 1 2
 *          2 3 1
 *          3 2 1
 * The idea is to maintain an array to store the current permutation. A static integer level variable
 * is used to define these permutations.
 * It initializes the value of the current level and permutes the remaining values to higher levels.
 * As the assigning action of the values reaches the highest level, it prints the permutation obtained.
 * This approach is recursively implemented to obtain all possible permutations.
 * Time Complexity: O(N*N!), where N is the given integer. Auxiliary Space: O(N*N!), for storing all
 * the permutations of the first N natural numbers.
 */
public class Solution2155_AlexanderBogomolnysUnorderedPermutationAlgorithm_Approach2 
 { 
 static   int   level   =   - 1 ; 

 // A function to print 
 // the permutation. 
 static   void   print ( int   [] perm ,   
                    int   N ) 
 { 
      for   ( int   i   =   0 ;   i   <   N ;   i ++ ) 
          Console . Write ( " "   +   perm [ i ]); 
      Console . WriteLine (); 
 } 

 // A function implementing  
 // Alexander Bogomolny algorithm. 
 static   void   AlexanderBogomolyn ( int   [] perm ,   
                                 int   N ,   int   k ) 
 { 

      // Assign level to  
      // zero at start. 
      level   =   level   +   1 ; 
      perm [ k ]   =   level ; 

      if   ( level   ==   N ) 
          print ( perm ,   N ); 
      else 
          for   ( int   i   =   0 ;   i   <   N ;   i ++ ) 

              // Assign values  
              // to the array  
              // if it is zero. 
              if   ( perm [ i ]   ==   0 ) 
                  AlexanderBogomolyn ( perm ,   N ,   i ); 

      // Decrement the level  
      // after all possible  
      // permutation after  
      // that level. 
      level   =   level   -   1 ; 
      
      perm [ k ]   =   0 ; 
 } 

 // Driver Code 
 public   static   void   Main   () 
 { 
      int   N   =   3 ; 
      int   [] perm   =   new   int [ N ]; 
      AlexanderBogomolyn ( perm ,   N ,   0 ); 
 } 
 }

package gfg.backtracking.gfg_1716_n_queen_problem_backtracking_3.java;

// Problem: N Queen Problem Backtracking 3
// Source: https://www.geeksforgeeks.org/n-queen-problem-backtracking-3/

import java.util.*;
/**
 * Given a number n, place n queens on an nxn chessboard so that no two attack each other (same row,
 * column, or diagonal). Return all valid arrangements, where each solution shows the column position
 * of the queen in each row.
 * Examples:
 * Input:  n = 4Output: [[2, 4, 1, 3], [3, 1, 4, 2]]Explanation:  We mainly print column numbers (from
 * first to last row) of every possible configuration.
 * Input: n = 3Output: Explanation: There are no possible solutions for n = 3
 * Table of Content
 * [Naive Approach] - Using Backtracking
 * [Expected Approach 1] Backtracking with Hashing
 * [Expected Approach 2] Backtracking with Bit-masking - O(n!) Time and O(n) Space
 */
public class Solution1716_NQueenProblemBacktracking3_Approach4   { 
      
      // Function to check if it is safe to place 
      static   int   isSafe ( int [,]   mat ,   int   row ,   int   col )   { 
          int   n   =   mat . GetLength ( 0 ); 
          int   i ,   j ; 

          // Check this col on upper side 
          for   ( i   =   0 ;   i   <   row ;   i ++ ) 
              if   ( mat [ i ,   col ]   ==   1 ) 
                  return   0 ; 

          // Check upper diagonal on left side 
          for   ( i   =   row   -   1 ,   j   =   col   -   1 ;   i   >=   0   &&   j   >=   0 ;   i -- ,   j -- ) 
              if   ( mat [ i ,   j ]   ==   1 ) 
                  return   0 ; 

          // Check upper diagonal on right side 
          for   ( i   =   row   -   1 ,   j   =   col   +   1 ;   j   <   n   &&   i   >=   0 ;   i -- ,   j ++ ) 
              if   ( mat [ i ,   j ]   ==   1 ) 
                  return   0 ; 

          return   1 ; 
      } 

      // Recursive function to place queens 
      static   void   placeQueens ( int   row ,   int [,]   mat ,   List < List < int >>   result )   { 
          int   n   =   mat . GetLength ( 0 ); 

          // base case: If all queens are placed 
          if   ( row   ==   n ) 
          { 
              // store current solution 
              List < int >   ans   =   new   List < int > (); 
              for   ( int   i   =   0 ;   i   <   n ;   i ++ ) 
              { 
                  for   ( int   j   =   0 ;   j   <   n ;   j ++ ) 
                  { 
                      if   ( mat [ i ,   j ]   ==   1 ) 
                      { 
                          ans . Add ( j   +   1 ); 
                      } 
                  } 
              } 
              result . Add ( ans ); 
              return ; 
          } 

          // Consider the row and try placing 
          // queen in all columns one by one 
          for   ( int   i   =   0 ;   i   <   n ;   i ++ ) 
          { 
              // Check if the queen can be placed 
              if   ( isSafe ( mat ,   row ,   i )   ==   1 ) 
              { 
                  mat [ row ,   i ]   =   1 ; 
                  placeQueens ( row   +   1 ,   mat ,   result ); 

                  // backtrack 
                  mat [ row ,   i ]   =   0 ; 
              } 
          } 
      } 

      // Function to find all solutions 
      static   List < List < int >>   nQueen ( int   n )   { 
        
          // Initialize the board 
          int [,]   mat   =   new   int [ n ,   n ]; 
          List < List < int >>   result   =   new   List < List < int >> (); 

          // Place queens 
          placeQueens ( 0 ,   mat ,   result ); 

          return   result ; 
      } 

      public   static   void   Main () 
      { 
          int   n   =   4 ; 
          List < List < int >>   result   =   nQueen ( n ); 
          foreach   ( var   ans   in   result ) 
          { 
              foreach   ( var   i   in   ans ) 
              { 
                  Console . Write ( i   +   " " ); 
              } 
              Console . WriteLine (); 
          } 
      } 
 }

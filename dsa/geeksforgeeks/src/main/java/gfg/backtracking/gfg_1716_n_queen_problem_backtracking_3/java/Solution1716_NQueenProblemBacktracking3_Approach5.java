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
public class Solution1716_NQueenProblemBacktracking3_Approach5   { 

      // Recursive function to place queens 
      static   void   placeQueens ( int   i ,   int []   cols ,   int []   leftDiagonal ,   int []   rightDiagonal ,   
                              List < int >   cur ,   List < List < int >>   result )   { 
          int   n   =   cols . Length ; 

          // base case: If all queens are placed 
          if   ( i   ==   n )   { 
              result . Add ( new   List < int > ( cur )); 
              return ; 
          } 

          // Consider the row and try placing 
          // queen in all columns one by one 
          for   ( int   j   =   0 ;   j   <   n ;   j ++ )   { 

              // Check if the queen can be placed 
              if   ( cols [ j ]   ==   1   ||   rightDiagonal [ i   +   j ]   ==   1   ||   
                  leftDiagonal [ i   -   j   +   n   -   1 ]   ==   1 ) 
                  continue ; 

              // mark the cell occupied 
              cols [ j ]   =   1 ; 
              rightDiagonal [ i   +   j ]   =   1 ; 
              leftDiagonal [ i   -   j   +   n   -   1 ]   =   1 ; 
              cur . Add ( j   +   1 ); 

              placeQueens ( i   +   1 ,   cols ,   leftDiagonal ,   rightDiagonal ,   cur ,   result ); 

              // remove the queen from current cell 
              cur . RemoveAt ( cur . Count   -   1 ); 
              cols [ j ]   =   0 ; 
              rightDiagonal [ i   +   j ]   =   0 ; 
              leftDiagonal [ i   -   j   +   n   -   1 ]   =   0 ; 
          } 
      } 

      // Function to find the solution 
      // to the N-Queens problem 
      static   List < List < int >>   nQueen ( int   n )   { 

          // array to mark the occupied cells 
          int []   cols   =   new   int [ n ]; 
          int []   leftDiagonal   =   new   int [ 2   *   n ]; 
          int []   rightDiagonal   =   new   int [ 2   *   n ]; 
          List < int >   cur   =   new   List < int > (); 
          List < List < int >>   result   =   new   List < List < int >> (); 

          // Place queens 
          placeQueens ( 0 ,   cols ,   leftDiagonal ,   rightDiagonal ,   cur ,   result ); 

          return   result ; 
      } 

      static   void   Main ()   { 
          int   n   =   4 ; 
          List < List < int >>   ans   =   nQueen ( n ); 
          foreach   ( var   a   in   ans )   { 
              Console . WriteLine ( string . Join ( " " ,   a )); 
          } 
      } 
 }

package gfg.arrays.gfg_0002_a_boolean_matrix_question.java;

// Problem: A Boolean Matrix Question
// Source: https://www.geeksforgeeks.org/a-boolean-matrix-question/

import java.util.*;
/**
 * Given a boolean matrix mat[][] where each cell contains either 0 or 1, modify the matrix such that
 * if a matrix cell mat[i][j] is 1 then all the cells in its ith row and jth column will become 1.
 * Examples:
 * Input: mat= [[1, 0],                            [0, 0]]Output: [[1, 1],              [1, 0]]
 * Input: mat= [[1, 0, 0, 1],                            [0, 0, 1, 0],                           [0, 0,
 * 0, 0]]Output: [[1, 1, 1, 1],               [1, 1, 1, 1],              [1, 0, 1, 1]]
 * Table of Content
 * [Naive Approach] - Marking the Matrix - O((n x m) x (n+m)) Time and O(1) Space
 * [Better Approach] - Extra Space - O(n x m) Time and O(n + m) Space
 * [Expected Approach] - Without  Extra Space - O(n x m) Time and O(1) Space
 */
public class Solution0002_ABooleanMatrixQuestion_Approach5 
 { 
      static   void   booleanMatrix ( List < List < int >>   mat ) 
      { 
          int   col0   =   0 ; 
          int   rows   =   mat . Count ; 
          int   cols   =   mat [ 0 ]. Count ; 

          // Step 1: Mark the first row and column 
          for   ( int   i   =   0 ;   i   <   rows ;   i ++ ) 
          { 
              if   ( mat [ i ][ 0 ]   ==   1 ) 
                  col0   =   1 ; 

              for   ( int   j   =   1 ;   j   <   cols ;   j ++ ) 
              { 
                  if   ( mat [ i ][ j ]   ==   1 ) 
                  { 
                      mat [ i ][ 0 ]   =   1 ; 
                      mat [ 0 ][ j ]   =   1 ; 
                  } 
              } 
          } 

          // Step 2: Traverse in reverse direction 
          for   ( int   i   =   rows   -   1 ;   i   >=   0 ;   i -- ) 
          { 
              for   ( int   j   =   cols   -   1 ;   j   >=   1 ;   j -- ) 
              { 
                  if   ( mat [ i ][ 0 ]   ==   1   ||   mat [ 0 ][ j ]   ==   1 ) 
                      mat [ i ][ j ]   =   1 ; 
              } 

              if   ( col0   ==   1 ) 
                  mat [ i ][ 0 ]   =   1 ; 
          } 
      } 

      static   void   Main () 
      { 
          List < List < int >>   mat   =   new   List < List < int >> 
          { 
              new   List < int >   {   1 ,   0 ,   0 ,   1   }, 
              new   List < int >   {   0 ,   0 ,   1 ,   0   }, 
              new   List < int >   {   0 ,   0 ,   0 ,   0   } 
          }; 

          booleanMatrix ( mat ); 

          foreach   ( List < int >   row   in   mat ) 
          { 
              foreach   ( int   val   in   row ) 
              { 
                  Console . Write ( val   +   " " ); 
              } 
              Console . WriteLine (); 
          } 
      } 
 }

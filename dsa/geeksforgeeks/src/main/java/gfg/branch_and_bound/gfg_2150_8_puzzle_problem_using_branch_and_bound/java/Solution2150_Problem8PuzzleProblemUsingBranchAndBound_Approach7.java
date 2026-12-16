package gfg.branch_and_bound.gfg_2150_8_puzzle_problem_using_branch_and_bound.java;

// Problem: 8 Puzzle Problem Using Branch And Bound
// Source: https://www.geeksforgeeks.org/8-puzzle-problem-using-branch-and-bound/

import java.util.*;
/**
 * Given a 3x3 board with 8 tiles (each numbered from 1 to 8) and one empty space, the objective is to
 * place the numbers to match the final configuration using the empty space. We can slide four adjacent
 * tiles (left, right, above, and below) into the empty space.
 * Table of Content
 * [Naive Approach] Using DFS - O(n!) Time and O(n!) Space
 * [Naive Approach] Using BFS - O(n!) Time and O(n!) Space
 * [Expected Approach] Using Branch and Bound -  O(n^2 * n!) Time and O(n^2) Space
 */
public class Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach7   { 
          Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach7   parent ; 
          int [][]   mat ; 
          int   x ,   y ; 
          int   cost ; 
          int   level ; 

          Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach7 ( int [][]   mat ,   int   x ,   int   y ,   int   level ,   Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach7   parent )   { 
              this . mat   =   new   int [ 3 ][ 3 ] ; 
              for   ( int   i   =   0 ;   i   <   3 ;   i ++ ) 
                  System . arraycopy ( mat [ i ] ,   0 ,   this . mat [ i ] ,   0 ,   3 ); 

              this . x   =   x ; 
              this . y   =   y ; 
              this . level   =   level ; 
              this . parent   =   parent ; 
              this . cost   =   Integer . MAX_VALUE ; 
          } 
      }

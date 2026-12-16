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
public class Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach4   { 
          int [][]   board ; 
          int   x ,   y ; 
          int   depth ; 
          int   hash ;   

          Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach4 ( int [][]   b ,   int   i ,   int   j ,   int   d )   { 
              board   =   new   int [ N ][ N ] ; 
              for   ( int   k   =   0 ;   k   <   N ;   k ++ ) 
                  board [ k ]   =   Arrays . copyOf ( b [ k ] ,   N ); 
              x   =   i ; 
              y   =   j ; 
              depth   =   d ; 
              hash   =   Arrays . deepHashCode ( board );   
          } 

          @Override 
          public   boolean   equals ( Object   obj )   { 
              if   ( this   ==   obj )   return   true ; 
              if   ( obj   ==   null   ||   getClass ()   !=   obj . getClass ())   return   false ; 
              Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach4   that   =   ( Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach4 )   obj ; 
              return   hash   ==   that . hash ;   
          } 


          @Override 
          public   int   hashCode ()   { 
              return   hash ;   
          } 
      }

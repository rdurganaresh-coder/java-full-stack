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
public class Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach6 
 { 
      public   string   Board ;    // Board stored as a string (e.g., "123456780") 
      public   int   X ,   Y ;    // Position of '0' 
      public   int   Depth ;   // BFS depth level 

      public   Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach6 ( string   board ,   int   x ,   int   y ,   int   depth ) 
      { 
          Board   =   board ; 
          X   =   x ; 
          Y   =   y ; 
          Depth   =   depth ; 
      } 
 }

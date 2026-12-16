package gfg.backtracking.gfg_1715_warnsdorffs_algorithm_knights_tour_problem.java;

// Problem: Warnsdorffs Algorithm Knights Tour Problem
// Source: https://www.geeksforgeeks.org/warnsdorffs-algorithm-knights-tour-problem/

import java.util.*;
/**
 * Problem : A knight is placed on the first block of an empty board and, moving according to the rules
 * of chess, must visit each square exactly once.
 * Following is an example path followed by Knight to cover all the cells. The below grid represents a
 * chessboard with 8 x 8 cells. Numbers in cells indicate move number of Knight.
 * We have discussed Backtracking Algorithm for solution of Knight's tour. In this post Warnsdorff's
 * heuristic is discussed. Warnsdorff's Rule:
 * We can start from any initial position of the knight on the board.
 * We always move to an adjacent, unvisited square with minimal degree (minimum number of unvisited
 * adjacent).
 * This algorithm may also more generally be applied to any graph.
 * Some definitions:
 * A position Q is accessible from a position P if P can move to Q by a single Knight's move, and Q has
 * not yet been visited.
 * The accessibility of a position P is the number of positions accessible from P.
 * Algorithm:
 * Set P to be a random initial position on the board
 * Mark the board at P with the move number "1"
 * Do following for each move number from 2 to the number of squares on the board: let S be the set of
 * positions accessible from P.Set P to be the position in S with minimum accessibilityMark the board
 * at P with the current move number
 * Return the marked board - each square will be marked with the move number on which it is visited.
 * Below is implementation of above algorithm.
 * Output:
 * Time complexity: O(N^2)Space complexity: O(N^2)
 * The Hamiltonian path problem is NP-hard in general. In practice, Warnsdorff's heuristic successfully
 * finds a solution in linear time.
 * Do you know? "On an 8 x 8 board, there are exactly 26,534,728,821,064 directed closed tours (i.e.
 * two tours along the same path that travel in opposite directions are counted separately, as are
 * rotations and reflections). The number of undirected closed tours is half this number, since every
 * tour can be traced in reverse!"
 * If you like GeeksforGeeks and would like to contribute, you can also write an article using
 * write.geeksforgeeks.org or mail your article to review-team@geeksforgeeks.org. See your article
 * appearing on the GeeksforGeeks main page and help other Geeks.
 */
public class Solution1715_WarnsdorffsAlgorithmKnightsTourProblem_Approach3 
 { 
      public   int   x ; 
      public   int   y ; 
   
      public   Solution1715_WarnsdorffsAlgorithmKnightsTourProblem_Approach3 ( int   x ,   int   y ) 
      { 
          this . x   =   x ; 
          this . y   =   y ; 
      } 
 }

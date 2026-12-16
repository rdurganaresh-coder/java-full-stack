package gfg.branch_and_bound.gfg_2149_0_1_knapsack_using_branch_and_bound.java;

// Problem: 0 1 Knapsack Using Branch And Bound
// Source: https://www.geeksforgeeks.org/0-1-knapsack-using-branch-and-bound/

import java.util.*;
/**
 * Given two arrays v[] and w[] that represent values and weights associated with n items respectively.
 * Find out the maximum value subset(Maximum Profit) of v[] such that the sum of the weights of this
 * subset is smaller than or equal to Knapsack capacity W.
 * Note: The constraint here is we can either put an item completely into the bag or cannot put it at
 * all [It is not possible to put a part of an item into the bag.
 * Input: N = 3, W = 4, v = [1, 2, 3], w = [4, 5, 1]Output: 3Explanation: There are two items which
 * have weight less than or equal to 4. If we select the item with weight 4, the possible profit is 1.
 * And if we select the item with weight 1, the possible profit is 3. So the maximum possible profit is
 * 3. Note that we cannot put both the items with weight 4 and 1 together as the capacity of the bag is
 * 4.
 * Input: N = 5, W = 10, v = [40, 50, 100, 95, 30], w = [2, 3.14, 1.98, 5, 3]Output: 235
 * Branch and bound is an algorithm design paradigm which is generally used for solving combinatorial
 * optimization problems. These problems typically exponential in terms of time complexity and may
 * require exploring all possible permutations in worst case. Branch and Bound solve these problems
 * relatively quickly.
 * Firstly let us explore all approaches for this problem.
 */
public class Solution2149_Problem01KnapsackUsingBranchAndBound_Approach6 
 { 
      public   int   Level   {   get ;   } 
      public   int   Profit   {   get ;   set ;   } 
      public   float   Weight   {   get ;   set ;   } 
      public   int   Bound   {   get ;   set ;   } 

      public   Solution2149_Problem01KnapsackUsingBranchAndBound_Approach6 ( int   level ,   int   profit ,   float   weight ) 
      { 
          Level   =   level ; 
          Profit   =   profit ; 
          Weight   =   weight ; 
      } 
 }

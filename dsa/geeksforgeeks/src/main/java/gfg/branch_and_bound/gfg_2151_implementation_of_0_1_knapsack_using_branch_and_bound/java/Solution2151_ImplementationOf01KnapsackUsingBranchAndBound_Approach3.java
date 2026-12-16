package gfg.branch_and_bound.gfg_2151_implementation_of_0_1_knapsack_using_branch_and_bound.java;

// Problem: Implementation Of 0 1 Knapsack Using Branch And Bound
// Source: https://www.geeksforgeeks.org/implementation-of-0-1-knapsack-using-branch-and-bound/

import java.util.*;
/**
 * Given two arrays v[] and w[] that represent values and weights associated with n items respectively.
 * Find out the maximum value subset(Maximum Profit) of v[] such that the sum of the weights of this
 * subset is smaller than or equal to Knapsack capacity Cap(W).
 * Note: The constraint here is we can either put an item completely into the bag or cannot put it at
 * all. It is not possible to put a part of an item into the bag.
 * Example:
 * Input: N = 3, W = 4, v = [1, 2, 3], w = [4, 5, 1]Output: 3Explanation: There are two items which
 * have weight less than or equal to 4. If we select the item with weight 4, the possible profit is 1.
 * And if we select the item with weight 1, the possible profit is 3. So the maximum possible profit is
 * 3. Note that we cannot put both the items with weight 4 and 1 together as the capacity of the bag is
 * 4.
 * Input: N = 3, W = 4, v = [2, 3.14, 1.98, 5, 3], w = [40, 50, 100, 95, 30]Output: 235
 */
public class Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach3   { 
      int   level ,   profit ,   bound ; 
      float   weight ; 

      Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach3 ( int   level ,   int   profit ,   float   weight )   { 
          this . level   =   level ; 
          this . profit   =   profit ; 
          this . weight   =   weight ; 
      } 
 }

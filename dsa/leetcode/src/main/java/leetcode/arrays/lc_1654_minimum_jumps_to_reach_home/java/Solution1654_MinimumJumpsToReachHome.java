package leetcode.arrays.lc_1654_minimum_jumps_to_reach_home.java;

// Problem: Minimum Jumps to Reach Home
// Approach 1/1: From Start to Home: Minimum Jumps Problem Explained | DFS + Memoization (State DP)
// Source: https://leetcode.com/problems/minimum-jumps-to-reach-home/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1654 - Minimum Jumps to Reach Home (Medium)
 *
 * A certain bug's home is on the x-axis at position x. Help them get there from position 0.
 *
 * The bug jumps according to the following rules:
 *
 * - It can jump exactly a positions forward (to the right).
 *
 * - It can jump exactly b positions backward (to the left).
 *
 * - It cannot jump backward twice in a row.
 *
 * - It cannot jump to any forbidden positions.
 *
 * The bug may jump forward beyond its home, but it cannot jump to positions numbered with negative integers.
 *
 * Given an array of integers forbidden, where forbidden[i] means that the bug cannot jump to the position
 * forbidden[i], and integers a, b, and x, return the minimum number of jumps needed for the bug to reach
 * its home. If there is no possible sequence of jumps that lands the bug on position x, return -1.
 *
 * Example 1:
 *
 * Input: forbidden = [14,4,18,1,15], a = 3, b = 15, x = 9
 * Output: 3
 * Explanation: 3 jumps forward (0 -> 3 -> 6 -> 9) will get the bug home.
 *
 * Example 2:
 *
 * Input: forbidden = [8,3,16,6,12,20], a = 15, b = 13, x = 11
 * Output: -1
 *
 * Example 3:
 *
 * Input: forbidden = [1,6,2,14,5,17,4], a = 16, b = 9, x = 7
 * Output: 2
 * Explanation: One jump forward (0 -> 16) then one jump backward (16 -> 7) will get the bug home.
 *
 * Constraints:
 *
 * - 1 <= forbidden.length <= 1000
 *
 * - 1 <= a, b, forbidden[i] <= 2000
 *
 * - 0 <= x <= 2000
 *
 * - All the elements in forbidden are distinct.
 *
 * - Position x is not forbidden.
 */
public class Solution1654_MinimumJumpsToReachHome {
    HashSet<Integer> set=new HashSet<>();
    HashMap<String, Long> dp=new HashMap<>();
    int limit;
    public int minimumJumps(int[] forbidden, int a, int b, int x) {
        limit=2000+2*b; //upper bound to prevent infinite recursion
        for(int i:forbidden)  set.add(i);
        long ans=min_jumps(a,b,x,0,0);
        return ans>=Integer.MAX_VALUE?-1:(int)ans;
    }
    public long min_jumps(int a, int b, int x, int curr, int c){
        //if c==0 --> jump in any direction:- forward: 1+solve(curr + a, 0)
                                        // Jump backward: 1 + solve(curr - b, 1) 
        // if c==1 --> only only jump forward:-  1+solve(curr + a, 0)

        if(curr==x) return 0; //target reached
        if(curr>limit||curr<0)  return Integer.MAX_VALUE; //out of bound
        if(set.contains(curr)) return Integer.MAX_VALUE; //forbidden positions

        String key=curr+"@"+c; //position & previous jump state (FW/BW)
        if(dp.containsKey(key))  return dp.get(key);
        set.add(curr);

        long ans=Integer.MAX_VALUE;

        //can always go forward (+1 in count)
        ans=Math.min(ans,1+min_jumps(a,b,x,curr+a,0));

        //can jump backward only if--> last jump was (❌) backward && curr-b>=0
        if(c!=1 && curr-b>=0)
            ans=Math.min(ans,1+min_jumps(a,b,x,curr-b,1));
        
        set.remove(curr); //backtracking
        dp.put(key,ans);

        return ans;
    }
}

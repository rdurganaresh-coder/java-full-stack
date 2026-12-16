package leetcode.dp.lc_1223_dice_roll_simulation.java;

// Problem: Dice Roll Simulation
// Approach 1/3: Recursion -> Memo -> Tabulation -> Space Optimal
// Source: https://leetcode.com/problems/dice-roll-simulation/

import java.util.*;

//Space Optimal
/**
 * [PROBLEM STATEMENT]
 * #1223 - Dice Roll Simulation (Hard)
 *
 * A die simulator generates a random number from 1 to 6 for each roll. You introduced a constraint to the
 * generator such that it cannot roll the number i more than rollMax[i] (1-indexed) consecutive times.
 *
 * Given an array of integers rollMax and an integer n, return the number of distinct sequences that can be
 * obtained with exact n rolls. Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * Two sequences are considered different if at least one element differs from each other.
 *
 * Example 1:
 *
 * Input: n = 2, rollMax = [1,1,2,2,2,3]
 * Output: 34
 * Explanation: There will be 2 rolls of die, if there are no constraints on the die, there are 6 * 6 = 36
 * possible combinations. In this case, looking at rollMax array, the numbers 1 and 2 appear at most once
 * consecutively, therefore sequences (1,1) and (2,2) cannot occur, so the final answer is 36-2 = 34.
 *
 * Example 2:
 *
 * Input: n = 2, rollMax = [1,1,1,1,1,1]
 * Output: 30
 *
 * Example 3:
 *
 * Input: n = 3, rollMax = [1,1,1,2,2,3]
 * Output: 181
 *
 * Constraints:
 *
 * - 1 <= n <= 5000
 *
 * - rollMax.length == 6
 *
 * - 1 <= rollMax[i] <= 15
 */
public class Solution1223_DiceRollSimulation_Approach1 {
    int mod = (int)(1e9 + 7);
    int solve(int n,int[] max){
        int[][] next  =new int[7][16];
        int[][] curr  =new int[7][16];
        for(int last = 0;last <=6;last++)
            Arrays.fill(next[last],1);
        for(int ind = n-1;ind>=0;ind--){
            for(int last = 6;last>=0;last--){
                for(int f = 0;f<=15;f++){
                    int ans = 0;
                    for(int i = 1;i<=6;i++){
                        if(last == i && max[last-1]>f)
                            ans = (ans + next[i][f+1])%mod;
                        else if(last != i) 
                            ans = (ans + next[i][1])%mod;
                    }
                    curr[last][f] = ans;
                }
            }
            int[][] temp = next;
            next = curr;
            curr = temp;
        }
        return next[0][0];
    }
    public int dieSimulator(int n, int[] rollMax) {
        return solve(n,rollMax);
    }
}

package leetcode.two_pointers.lc_3206_alternating_groups_i.java;

// Problem: Alternating Groups I
// Approach 2/3: Clean and easy java solution !!!
// Source: https://leetcode.com/problems/alternating-groups-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3206 - Alternating Groups I (Easy)
 *
 * There is a circle of red and blue tiles. You are given an array of integers colors. The color of tile i
 * is represented by colors[i]:
 *
 * - colors[i] == 0 means that tile i is red.
 *
 * - colors[i] == 1 means that tile i is blue.
 *
 * Every 3 contiguous tiles in the circle with alternating colors (the middle tile has a different color
 * from its left and right tiles) is called an alternating group.
 *
 * Return the number of alternating groups.
 *
 * Note that since colors represents a circle, the first and the last tiles are considered to be next to
 * each other.
 *
 * Example 1:
 *
 * Input: colors = [1,1,1]
 *
 * Output: 0
 *
 * Explanation:
 *
 * Example 2:
 *
 * Input: colors = [0,1,0,0,1]
 *
 * Output: 3
 *
 * Explanation:
 *
 * Alternating groups:
 *
 * Constraints:
 *
 * - 3 <= colors.length <= 100
 *
 * - 0 <= colors[i] <= 1
 */
public class Solution3206_AlternatingGroupsI_Approach2 {
    public int numberOfAlternatingGroups(int[] colors) {
        int ans=0,i=1;
        boolean is0=(colors[0]==0);
int temp=0;
if(colors[1]==colors[colors.length-1] && colors[0]!=colors[1]) ans++;
        while(i<colors.length){
           
            if(colors[i]==1 && is0 && colors[(i+1)%colors.length]==0){
                is0=false;
                
                ans++;
                
            }
            if(colors[i]==0 && !is0 && colors[(i+1)%colors.length]==1){
                is0=true;
               
                ans++;
                
            }
        is0=(colors[i]==0);
            i++;
        }
        
        return ans;
    }
}

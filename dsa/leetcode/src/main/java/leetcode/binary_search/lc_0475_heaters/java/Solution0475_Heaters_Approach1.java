package leetcode.binary_search.lc_0475_heaters.java;

// Problem: Heaters
// Approach 1/3: 89% Beats || Easy & Simple JAVA Solution
// Source: https://leetcode.com/problems/heaters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #475 - Heaters (Medium)
 *
 * Winter is coming! During the contest, your first job is to design a standard heater with a fixed warm
 * radius to warm all the houses.
 *
 * Every house can be warmed, as long as the house is within the heater's warm radius range.
 *
 * Given the positions of houses and heaters on a horizontal line, return the minimum radius standard of
 * heaters so that those heaters could cover all houses.
 *
 * Notice that all the heaters follow your radius standard, and the warm radius will be the same.
 *
 * Example 1:
 *
 * Input: houses = [1,2,3], heaters = [2]
 * Output: 1
 * Explanation: The only heater was placed in the position 2, and if we use the radius 1 standard, then all
 * the houses can be warmed.
 *
 * Example 2:
 *
 * Input: houses = [1,2,3,4], heaters = [1,4]
 * Output: 1
 * Explanation: The two heaters were placed at positions 1 and 4. We need to use a radius 1 standard, then
 * all the houses can be warmed.
 *
 * Example 3:
 *
 * Input: houses = [1,5], heaters = [2]
 * Output: 3
 *
 * Constraints:
 *
 * - 1 <= houses.length, heaters.length <= 3 * 10^4
 *
 * - 1 <= houses[i], heaters[i] <= 10^9
 */
public class Solution0475_Heaters_Approach1 {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(houses);
        Arrays.sort(heaters);
        int low =0;
        int high = Math.max(houses[houses.length-1],heaters[heaters.length-1]);
        int ans = high;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(isPossible(houses,heaters,mid)){
                ans = mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }

    public boolean isPossible(int house[], int heater[], int rad){
        int i=0;//house
        int j=0;//heater
        while(i<house.length && j<heater.length){
            if(house[i]>=heater[j]-rad && house[i]<=heater[j]+rad){
                i++;
            }
            else if(house[i]<heater[j]-rad){ // means radius is short
                return false;
            }
            else if(house[i]>heater[j]+rad){
                j++;
            }
        }

        if(i==house.length){
            return true;
        }
        return false;
    }
}

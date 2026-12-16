package leetcode.arrays.lc_0765_couples_holding_hands.java;

// Problem: Couples Holding Hands
// Approach 3/3: Minimum Swaps to Seat Couples Together (Greedy + HashMap)
// Source: https://leetcode.com/problems/couples-holding-hands/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #765 - Couples Holding Hands (Hard)
 *
 * There are n couples sitting in 2n seats arranged in a row and want to hold hands.
 *
 * The people and seats are represented by an integer array row where row[i] is the ID of the person sitting
 * in the i^th seat. The couples are numbered in order, the first couple being (0, 1), the second couple
 * being (2, 3), and so on with the last couple being (2n - 2, 2n - 1).
 *
 * Return the minimum number of swaps so that every couple is sitting side by side. A swap consists of
 * choosing any two people, then they stand up and switch seats.
 *
 * Example 1:
 *
 * Input: row = [0,2,1,3]
 * Output: 1
 * Explanation: We only need to swap the second (row[1]) and third (row[2]) person.
 *
 * Example 2:
 *
 * Input: row = [3,2,0,1]
 * Output: 0
 * Explanation: All couples are already seated side by side.
 *
 * Constraints:
 *
 * - 2n == row.length
 *
 * - 2 <= n <= 30
 *
 * - 0 <= row[i] < 2n
 *
 * - All the elements of row are unique.
 */
public class Solution0765_CouplesHoldingHands_Approach3 {
    public int minSwapsCouples(int[] row) {
        return answer(row);
    }

    public int answer(int[] row){
        int n = row.length;
        Map<Integer, Integer> map = new HashMap<>();
        //key : person , value : position(index) 

        for(int i=0 ;i<n ;i++){
            map.put(row[i], i);
        }

        int swap =0;

        for(int i=0 ;i<n-1 ;i+=2){
            int person = row[i];
            int partner = row[i] ^ 1;

            if(row[i+1] == partner){
                continue;
            }

            int partner_idx = map.get(partner);

            //update position in map

            map.put(partner, i+1);
            map.put(row[i+1], partner_idx);

            //swap persons
            int temp = row[partner_idx];
            row[partner_idx] = row[i+1];
            row[i+1] = temp;
            swap++;
        }

        return swap;
    }
}

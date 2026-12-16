package leetcode.math_bits.lc_1386_cinema_seat_allocation.java;

// Problem: Cinema Seat Allocation
// Approach 3/3: Easy Solution for Beginner's✅| JAVA/C++/Python/JS | O(m) Time & O(m) Space
// Source: https://leetcode.com/problems/cinema-seat-allocation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1386 - Cinema Seat Allocation (Medium)
 *
 * A cinema has n rows of seats, numbered from 1 to n. Each row has 10 seats, numbered from 1 to 10.
 *
 * You are given a 2D integer array reservedSeats, where reservedSeats[i] = [row_i, seat_i] means that seat
 * seat_i in row row_i is already reserved.
 *
 * A four-person group must be assigned to four seats in the same row. The group can be seated in one of the
 * following seat blocks:
 *
 * - seats 2, 3, 4, 5
 *
 * - seats 4, 5, 6, 7
 *
 * - seats 6, 7, 8, 9
 *
 * A block can be used only if none of its seats are reserved. Each seat can be assigned to at most one group.
 *
 * Return an integer denoting the maximum number of four-person groups that can be assigned.
 *
 * Example 1:
 *
 * Input: n = 3, reservedSeats = [[1,2],[1,3],[1,8],[2,6],[3,1],[3,10]]
 * Output: 4
 * Explanation: The figure above shows an optimal allocation of four groups. Seats marked in blue are
 * already reserved, and each set of four contiguous seats marked in orange is assigned to one group.
 *
 * Example 2:
 *
 * Input: n = 2, reservedSeats = [[2,1],[1,8],[2,6]]
 * Output: 2
 *
 * Example 3:
 *
 * Input: n = 4, reservedSeats = [[4,3],[1,4],[4,6],[1,7]]
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= n <= 10^9
 *
 * - 1 <= reservedSeats.length <= min(10 * n, 10^4)
 *
 * - reservedSeats[i] == [row_i, seat_i]
 *
 * - 1 <= row_i <= n
 *
 * - 1 <= seat_i <= 10
 *
 * - All reservedSeats[i] are distinct.
 */
public class Solution1386_CinemaSeatAllocation_Approach3 {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        int group = 0;
        int count = 0;
        boolean groupA = true;
        boolean groupB = true;
        boolean groupC = true;

        for(int[] seat : reservedSeats){
            if(!map.containsKey(seat[0])){
                map.put(seat[0], new ArrayList<>());
            }

            map.get(seat[0]).add(seat[1]);
        }

        for(int k : map.keySet()){
            groupA = true;
            groupB = true;
            groupC = true;
            count++;
            for(int v : map.get(k)){
                if(v == 2 || v == 3 || v == 4 || v == 5){
                    groupA = false;
                }
                if(v == 4 || v == 5 || v == 6 || v == 7){
                    groupB = false;
                }
                if(v == 6 || v == 7 || v == 8 || v == 9){
                    groupC = false;
                }
            }
            if(groupA && groupC){
                group += 2;
            } 
            else if(groupA || groupB || groupC){
                group++;
            }
        }

        group += (n - count) * 2;
        return group;
    }
}

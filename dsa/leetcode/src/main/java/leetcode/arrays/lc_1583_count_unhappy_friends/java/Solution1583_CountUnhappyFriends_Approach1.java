package leetcode.arrays.lc_1583_count_unhappy_friends.java;

// Problem: Count Unhappy Friends
// Approach 1/2: Logic Decoded || Intuition Explained || Java
// Source: https://leetcode.com/problems/count-unhappy-friends/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1583 - Count Unhappy Friends (Medium)
 *
 * You are given a list of preferences for n friends, where n is always even.
 *
 * For each person i, preferences[i] contains a list of friends sorted in the order of preference. In other
 * words, a friend earlier in the list is more preferred than a friend later in the list. Friends in each
 * list are denoted by integers from 0 to n-1.
 *
 * All the friends are divided into pairs. The pairings are given in a list pairs, where pairs[i] = [x_i,
 * y_i] denotes x_i is paired with y_i and y_i is paired with x_i.
 *
 * However, this pairing may cause some of the friends to be unhappy. A friend x is unhappy if x is paired
 * with y and there exists a friend u who is paired with v but:
 *
 * - x prefers u over y, and
 *
 * - u prefers x over v.
 *
 * Return the number of unhappy friends.
 *
 * Example 1:
 *
 * Input: n = 4, preferences = [[1, 2, 3], [3, 2, 0], [3, 1, 0], [1, 2, 0]], pairs = [[0, 1], [2, 3]]
 * Output: 2
 * Explanation:
 * Friend 1 is unhappy because:
 * - 1 is paired with 0 but prefers 3 over 0, and
 * - 3 prefers 1 over 2.
 * Friend 3 is unhappy because:
 * - 3 is paired with 2 but prefers 1 over 2, and
 * - 1 prefers 3 over 0.
 * Friends 0 and 2 are happy.
 *
 * Example 2:
 *
 * Input: n = 2, preferences = [[1], [0]], pairs = [[1, 0]]
 * Output: 0
 * Explanation: Both friends 0 and 1 are happy.
 *
 * Example 3:
 *
 * Input: n = 4, preferences = [[1, 3, 2], [2, 3, 0], [1, 3, 0], [0, 2, 1]], pairs = [[1, 3], [0, 2]]
 * Output: 4
 *
 * Constraints:
 *
 * - 2 <= n <= 500
 *
 * - n is even.
 *
 * - preferences.length == n
 *
 * - preferences[i].length == n - 1
 *
 * - 0 <= preferences[i][j] <= n - 1
 *
 * - preferences[i] does not contain i.
 *
 * - All values in preferences[i] are unique.
 *
 * - pairs.length == n/2
 *
 * - pairs[i].length == 2
 *
 * - x_i != y_i
 *
 * - 0 <= x_i, y_i <= n - 1
 *
 * - Each person is contained in exactly one pair.
 */
public class Solution1583_CountUnhappyFriends_Approach1 {
    public int unhappyFriends(int n, int[][] preferences, int[][] pairs) {
        //store rank of friends in hashmap 
        HashMap<Integer,HashMap<Integer,Integer>> hm = new HashMap<>();
        for(int i=0;i<n;i++){
            hm.put(i,new HashMap<>());
            for(int j=0;j<preferences[i].length;j++){
                hm.get(i).put(preferences[i][j],j);
            }
        }
        HashMap<Integer,Integer> partner = new HashMap<>();
        for(int i[] :pairs){
            partner.put(i[0],i[1]);
            partner.put(i[1],i[0]);
        }
        int count=0;
        for(int x=0;x<n;x++){//iterate all the persons
            int pair = partner.get(x);//get the pair of present person
            for(int u:preferences[x]){//iterate  preferences of current person
                if(u==pair)break;//if found the pair at starting break since he is happy
                int v= partner.get(u);//else get the current partner of current person
                if(hm.get(u).get(x)<hm.get(u).get(v)){//if pref prefer current person over his partner 
                    count++;
                    break;
                }
            }
        }
        return count;
    }
}

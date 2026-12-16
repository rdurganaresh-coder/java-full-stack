package leetcode.dp.lc_2827_number_of_beautiful_integers_in_the_range.java;

// Problem: Number of Beautiful Integers in the Range
// Approach 1/2: Digit DP Approach Explained!
// Source: https://leetcode.com/problems/number-of-beautiful-integers-in-the-range/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2827 - Number of Beautiful Integers in the Range (Hard)
 *
 * You are given positive integers low, high, and k.
 *
 * A number is beautiful if it meets both of the following conditions:
 *
 * - The count of even digits in the number is equal to the count of odd digits.
 *
 * - The number is divisible by k.
 *
 * Return the number of beautiful integers in the range [low, high].
 *
 * Example 1:
 *
 * Input: low = 10, high = 20, k = 3
 * Output: 2
 * Explanation: There are 2 beautiful integers in the given range: [12,18].
 * - 12 is beautiful because it contains 1 odd digit and 1 even digit, and is divisible by k = 3.
 * - 18 is beautiful because it contains 1 odd digit and 1 even digit, and is divisible by k = 3.
 * Additionally we can see that:
 * - 16 is not beautiful because it is not divisible by k = 3.
 * - 15 is not beautiful because it does not contain equal counts even and odd digits.
 * It can be shown that there are only 2 beautiful integers in the given range.
 *
 * Example 2:
 *
 * Input: low = 1, high = 10, k = 1
 * Output: 1
 * Explanation: There is 1 beautiful integer in the given range: [10].
 * - 10 is beautiful because it contains 1 odd digit and 1 even digit, and is divisible by k = 1.
 * It can be shown that there is only 1 beautiful integer in the given range.
 *
 * Example 3:
 *
 * Input: low = 5, high = 5, k = 2
 * Output: 0
 * Explanation: There are 0 beautiful integers in the given range.
 * - 5 is not beautiful because it is not divisible by k = 2 and it does not contain equal even and odd digits.
 *
 * Constraints:
 *
 * - 0 < low <= high <= 10^9
 *
 * - 0 < k <= 20
 */
public class Solution2827_NumberOfBeautifulIntegersInTheRange_Approach1 {
    int count;
    // HashSet<String> dp;
    public void solve(int n, int k, int num, int odd, int even){ // will give TLE
        if(num>n) return;

        if(num<=n && odd==even && num%k==0){
            count++;
        }

        String key = num+" "+odd+" "+even;
        // if(dp.contains(key)) return;
        // dp.add(key);

        for(int i=0; i<=9; i++){
            if(num==0 && i==0) continue;
            if(i%2==0){
                solve(n, k, num*10+i, odd, even+1);
            }else{
                solve(n, k, num*10+i, odd+1, even);
            }
        }
    }

    Integer[][][][][][] dp;
    public int solve2(String s, int k, int i, int tight, int rem, int odd, int even, int started){
        if(i>=s.length()){
            if(started==1 && odd==even && rem==0) return 1;
            return 0;
        }

        if(dp[i][tight][rem][odd][even][started]!=null) return dp[i][tight][rem][odd][even][started];

        int res = 0;
        int ub = Integer.parseInt(s.charAt(i)+"");
        for(int d=0; (tight==1? d<=ub : d<=9); d++){
            if(started==0 && d==0){ // if not started yet
                res += solve2(s, k, i+1, 0, 0, 0, 0, 0); // neither even, nor odd
                continue;
            }
            if(tight==1){ // restricted
                if(d==ub){
                    if(d%2==0){ // even
                        res += solve2(s, k, i+1, 1, (rem*10+d)%k, odd, even+1, 1);
                    }else{ // odd
                        res += solve2(s, k, i+1, 1, (rem*10+d)%k, odd+1, even, 1);
                    }
                }else{
                    if(d%2==0){ // even
                        res += solve2(s, k, i+1, 0, (rem*10+d)%k, odd, even+1, 1);
                    }else{ // odd
                        res += solve2(s, k, i+1, 0, (rem*10+d)%k, odd+1, even, 1);
                    }
                }
            }else{ // not restricted
                if(d%2==0){ // even
                    res += solve2(s, k, i+1, 0, (rem*10+d)%k, odd, even+1, 1);
                }else{ // odd
                    res += solve2(s, k, i+1, 0, (rem*10+d)%k, odd+1, even, 1);
                }
            }
        }
        return dp[i][tight][rem][odd][even][started] = res;
    }
    public int numberOfBeautifulIntegers(int low, int high, int k) {
        // dp = new HashSet<>();

        // count = 0;
        // solve(high, k, 0, 0, 0);
        // int c1 = count;


        // count = 0;
        // solve(low-1, k, 0, 0, 0);
        // int c2 = count;


        // Approach-2 (Optimal)
        String h = high+"";
        dp = new Integer[h.length()][2][k][h.length()+1][h.length()+1][2];
        int c2 = solve2(h, k, 0, 1, 0, 0, 0, 0);

        if(low==0) return c2; // range [0, high]


        String l = (low-1)+"";
        dp = new Integer[l.length()][2][k][l.length()+1][l.length()+1][2];
        int c1 = solve2(l, k, 0, 1, 0, 0, 0, 0);
        return c2-c1;
    }
}

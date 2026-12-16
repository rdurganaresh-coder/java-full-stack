package leetcode.binary_search.lc_0374_guess_number_higher_or_lower.java;

// Problem: Guess Number Higher or Lower
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/guess-number-higher-or-lower/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #374 - Guess Number Higher or Lower (Easy)
 *
 * We are playing the Guess Game. The game is as follows:
 *
 * I pick a number from 1 to n. You have to guess which number I picked (the number I picked stays the same
 * throughout the game).
 *
 * Every time you guess wrong, I will tell you whether the number I picked is higher or lower than your guess.
 *
 * You call a pre-defined API int guess(int num), which returns three possible results:
 *
 * - -1: Your guess is higher than the number I picked (i.e. num > pick).
 *
 * - 1: Your guess is lower than the number I picked (i.e. num < pick).
 *
 * - 0: your guess is equal to the number I picked (i.e. num == pick).
 *
 * Return the number that I picked.
 *
 * Example 1:
 *
 * Input: n = 10, pick = 6
 * Output: 6
 *
 * Example 2:
 *
 * Input: n = 1, pick = 1
 * Output: 1
 *
 * Example 3:
 *
 * Input: n = 2, pick = 1
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= n <= 2^31 - 1
 *
 * - 1 <= pick <= n
 */
public class Solution0374_GuessNumberHigherOrLower_Approach3 extends GuessGame {
    public int guessNumber(int n) {
        //return a num between 1,...,n
        int low = 1;
        int high = n;
        
        while(true) {
            int mid = low + (high - low)/2;
            int myGuess = guess(mid);
            if(myGuess == 1)
                low = mid + 1;
            else if(myGuess == -1)
                high = mid - 1;
            else
                return mid;
        }
    }
}

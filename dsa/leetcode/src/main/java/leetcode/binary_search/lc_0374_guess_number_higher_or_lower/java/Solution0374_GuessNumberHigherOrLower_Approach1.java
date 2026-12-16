package leetcode.binary_search.lc_0374_guess_number_higher_or_lower.java;

// Problem: Guess Number Higher or Lower
// Approach 1/3: Beats 100%✅| Binary Search | JAVA/C++/Python/JS| log (n) Time & O(1) Time|Easy & Beginner's Friendly
// Source: https://leetcode.com/problems/guess-number-higher-or-lower/

import java.util.*;

/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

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
public class Solution0374_GuessNumberHigherOrLower_Approach1 extends GuessGame {
    public int guessNumber(int n) {
        int beg = 1, end = n;
        while(beg <= end){
            int mid = beg + (end - beg) / 2;
            if(guess(mid) == 0) return mid;
            else if(guess(mid) == 1) beg = mid + 1;
            else end = mid - 1;
        }
        return 0;
    }
}

package leetcode.dp.lc_1278_palindrome_partitioning_iii.java;

// Problem: Palindrome Partitioning III
// Approach 1/2: 7/10/26 - DP + Memoization
// Source: https://leetcode.com/problems/palindrome-partitioning-iii/

import java.util.*;

// INTUITION:
//
// We need to do two things:
// 1. Split the string into exactly k non-empty parts.
// 2. Make every part a palindrome with minimum character changes.
//
// The important observation is:
//
// For any substring s[l...r], we can calculate how many characters
// need to be changed to make it a palindrome.
//
// Example:
// "abc"
// Compare a with c -> different -> 1 change.
// The middle character does not matter.
// So cost("abc") = 1.
//
//
//
// DP STATE:
//
// dp[i][s][k]
//
// means:
//
// We are currently at index i.
// The current palindrome/subarray started at index s.
// We still need to create k partitions.
//
// The state stores the minimum number of changes needed
// from this situation onward.
//
//
// WHY DO WE NEED BOTH i AND s?
//
// i = where we are currently considering making a split.
// s = where the current substring started.
//
// So the current substring is:
//
// s ... i
//
// When we decide to split at i:
//
// The substring s...i becomes one partition.
// Then the next partition starts at i + 1.
//
//
//
// AT EVERY INDEX, WE HAVE TWO CHOICES:
//
// Choice 1: DON'T SPLIT
//
// Move i forward:
//
// i -> i + 1
//
// The current partition becomes:
//
// s ... i+1
//
// We haven't created a new partition yet,
// so k stays the same.
//
//
//
// Choice 2: SPLIT
//
// Make the current substring:
//
// s ... i
//
// into one partition.
//
// Its cost is:
//
// minPalindrome(s, i)
//
// Then start the next partition at:
//
// i + 1
//
// Since we have created one partition,
// the number of partitions still needed decreases:
//
// k -> k - 1
//
// So:
//
// split cost
// = cost of making s...i a palindrome
//   + cost of solving the remaining suffix
//
//
//
// WHY DOES minPalindrome WORK?
//
// A palindrome compares characters from both ends:
//
// s[l] with s[r]
// s[l+1] with s[r-1]
// ...
//
// Whenever the two characters are different,
// one of them must be changed.
//
// Therefore:
//
// number of mismatched pairs
// = minimum number of changes needed
//
// Example:
//
// "abcda"
//
// a == a       -> 0 changes
// b != d       -> 1 change
// c             -> middle, ignore
//
// cost = 1
//
//
//
// BASE CASE 1:
//
// if k < 1
//
// We cannot create a valid partition anymore.
//
// So return MAX.
//
// This represents an impossible state.
//
//
//
// BASE CASE 2:
//
// When i reaches the last character:
//
// i == n - 1
//
// There is no room to continue splitting.
//
// The only possibility is that the remaining substring
// s...i becomes the final partition.
//
// Therefore:
//
// If k == 1:
//
//     make s...i a palindrome
//
// Otherwise:
//
//     impossible
//
//
//
// WHY k == 1 AT THE END?
//
// Suppose we are at the last character and:
//
// k = 1
//
// Perfect.
// The remaining substring can become the final partition.
//
// But if:
//
// k > 1
//
// We still need more partitions,
// but there are no characters left to create them.
//
// So the state is impossible.
//
//
//
// THE MAIN RECURRENCE:
//
// We calculate two possibilities:
//
// 1. Don't split here:
//
//    helper(i + 1, s, k)
//
//
//
// 2. Split here:
//
//    minPalindrome(s, i)
//    + helper(i + 1, i + 1, k - 1)
//
//
//
// Then take:
//
// min(don't split, split)
//
//
//
// WHY MEMOIZATION?
//
// The same (i, s, k) state can be reached through many
// different sequences of previous split decisions.
//
// Without memoization, we would repeatedly solve the same state.
//
// dp[i][s][k] stores the answer once we calculate it.
//
// So the next time we encounter the same state,
// we immediately return the stored answer.
//
//
//
// SIMPLE WAY TO VISUALIZE:
//
// Suppose:
//
// s = "abcba"
// k = 2
//
// We start with:
//
// i = 0
// s = 0
// k = 2
//
// We keep extending the first partition:
//
// "a"
// "ab"
// "abc"
// "abcb"
// "abcba"
//
// At every position we ask:
//
// "Should I end the first partition here?"
//
// If YES:
//
// The current substring becomes partition 1.
//
// Then:
//
// Start = i + 1
// k = k - 1
//
// And recursively solve the rest.
//
//
//
// THE WHOLE DP IS BASICALLY:
//
// "At every position, decide whether to put a partition
// boundary here or continue the current partition."
//
// For every possible boundary,
// calculate the cost of making the resulting substring
// a palindrome.
//
// Finally choose the set of boundaries with minimum total cost.
//
//
//
// ONE IMPORTANT DETAIL:
//
// The substring cost is calculated only when we choose to split.
//
// So:
//
// minPalindrome(s, i)
//
// means:
//
// "If I end my current partition at i,
// how many changes are required to make this partition a palindrome?"
//
//
//
// COMPLEXITY:
//
// Number of states:
//
// O(n² * k)
//
// because we have:
//
// i -> O(n)
// s -> O(n)
// k -> O(k)
//
// For each state, minPalindrome() can take O(n)
// in the worst case.
//
// Therefore this implementation is:
//
// Time: O(n³ * k)
// Space: O(n² * k)
//
// The DP itself has O(n² * k) states,
// but calculating the palindrome cost inside each state
// adds the extra O(n) factor.
//
//
//
// CORE IDEA TO REMEMBER:
//
// This is a "partition DP".
//
// At every index:
//
//     DON'T SPLIT
//         OR
//     SPLIT HERE
//
// If we split:
//
//     cost of current substring becoming palindrome
//     +
//     answer for the remaining substring
//
// Then take the minimum.
//
// That is the entire logic behind the solution.
/**
 * [PROBLEM STATEMENT]
 * #1278 - Palindrome Partitioning III (Hard)
 *
 * You are given a string s containing lowercase letters and an integer k. You need to :
 *
 * - First, change some characters of s to other lowercase English letters.
 *
 * - Then divide s into k non-empty disjoint substrings such that each substring is a palindrome.
 *
 * Return the minimal number of characters that you need to change to divide the string.
 *
 * Example 1:
 *
 * Input: s = "abc", k = 2
 * Output: 1
 * Explanation: You can split the string into "ab" and "c", and change 1 character in "ab" to make it palindrome.
 *
 * Example 2:
 *
 * Input: s = "aabbc", k = 3
 * Output: 0
 * Explanation: You can split the string into "aa", "bb" and "c", all of them are palindrome.
 *
 * Example 3:
 *
 * Input: s = "leetcode", k = 8
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= k <= s.length <= 100.
 *
 * - s only contains lowercase English letters.
 */
public class Solution1278_PalindromePartitioningIii_Approach1 {
    int MAX = 1_000_000_000;
    Integer dp[][][];
    public int palindromePartition(String s, int k) {
        char ch[] = s.toCharArray();
        int n = ch.length;

        dp = new Integer[n][n][k+1];

        return helper(ch,n,0,0,k);
    }

    private int helper(char ch[],int n,int i,int s,int k){
        if(k < 1)
            return MAX;
        
        if(dp[i][s][k] != null)
            return dp[i][s][k];

        int t = 0 , nT = 0;

        if(i == n-1){
            dp[i][s][k] = MAX;
            if(k == 1)
                dp[i][s][k] = minPalindrome(ch,i,s);
            return dp[i][s][k];
        }

        t = helper(ch,n,i+1,s,k);
        nT = minPalindrome(ch,i,s) + helper(ch,n,i+1,i+1,k-1);

        return dp[i][s][k] = Math.min(t,nT);
    }

    private int minPalindrome(char ch[],int r,int l){
        int res = 0;

        while(l <= r){
            if(ch[l] != ch[r])
                res++;
            l++;
            r--;
        }

        return res;
    }
}

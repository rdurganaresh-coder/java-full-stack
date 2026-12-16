package leetcode.stacks_queues.lc_0936_stamping_the_sequence.java;

// Problem: Stamping The Sequence
// Approach 2/2: 14/10/26 - Greedy , Strings
// Source: https://leetcode.com/problems/stamping-the-sequence/

import java.util.*;

// Intuition:
// We are given a stamp S and a target string T.
// Our task is to find the positions where we must stamp S
// so that we can convert a string of '*' characters into T.
//
// Instead of constructing T from left to right, we work backwards.
//
// Think of T as the final result.
// We repeatedly find portions of T that could have been produced
// by stamping S, replace those portions with '*', and record
// the starting index of each stamp.
//
// If we can turn the entire T into '*', we have found a solution.
//
// Approach:
//
// 1. Convert S and T into character arrays so that we can modify T.
//
// 2. Calculate the number of valid starting positions for S in T.
//    If S has length m and T has length n, there are n - m + 1
//    possible starting positions.
//
// 3. Iterate through every possible starting position in T.
//
// 4. For each position, compare S with the corresponding window
//    in T character by character.
//
//    - If a character in T is '*', skip it because that character
//      has already been erased by a previous reverse stamping operation.
//
//    - If a non-'*' character in T does not match the corresponding
//      character in S, this window cannot be stamped yet.
//
//    - If all non-'*' characters match S, and the window contains
//      at least one character that has not already been erased,
//      this window is valid.
//
// 5. For a valid window:
//    - Replace every character in that window with '*'.
//    - Record its starting index at the beginning of the answer list.
//    - Mark that progress has been made during this iteration.
//
//    We insert each index at the beginning because we are processing
//    the target backwards, while the answer must describe the
//    forward stamping order.
//
// 6. Repeat scanning all possible windows while at least one valid
//    window is found. Each successful pass erases more characters.
//
// 7. After no more progress is possible:
//    - If every character in T is '*', return the recorded indices.
//    - Otherwise, return an empty array because the target cannot
//      be completely erased using this process.
//
// Why do we work backwards?
//
// Forward stamping overwrites existing characters, making it difficult
// to determine which stamp should be applied first.
//
// Backwards, we can identify a window whose remaining characters
// already match S. We erase those characters because they could have
// been written by that stamp in the forward process.
//
// Reversing the order of these erasing operations gives us a valid
// sequence of forward stamping operations.
//
// Example:
//
// S = "abc"
// T = "ababc"
//
// Initially:  ababc
//
// Erase the window starting at index 2:
//              ab***
//
// Erase the window starting at index 0:
//              *****
//
// The reverse erasing order is [2, 0].
// Therefore, the forward stamping order is [0, 2].
//
// Time Complexity:
// O((n - m + 1) * m * n)
//
// In the worst case, each successful iteration erases at least one
// character, so there can be at most n successful iterations.
// Each iteration checks every possible window, comparing up to m
// characters.
//
// Space Complexity:
// O(n + k)
//
// O(n) for the mutable target character array and O(k) for the
// answer list, where k is the number of stamping operations.
//
// Important implementation detail:
// A window must erase at least one non-'*' character. Otherwise,
// the algorithm would repeatedly select an already-erased window
// and could get stuck in an infinite loop.
//
// Also, the sdiff flag in your implementation needs to be reset
// for every window and should indicate that at least one character
// was actually erased. Otherwise, a previous window's value can
// incorrectly affect the current window.

/**
 * [PROBLEM STATEMENT]
 * #936 - Stamping The Sequence (Hard)
 *
 * You are given two strings stamp and target. Initially, there is a string s of length target.length with
 * all s[i] == '?'.
 *
 * In one turn, you can place stamp over s and replace every letter in the s with the corresponding letter
 * from stamp.
 *
 * - For example, if stamp = "abc" and target = "abcba", then s is "?????" initially. In one turn you can:
 *
 * - place stamp at index 0 of s to obtain "abc??",
 *
 * - place stamp at index 1 of s to obtain "?abc?", or
 *
 * - place stamp at index 2 of s to obtain "??abc".
 *
 *         Note that stamp must be fully contained in the boundaries of s in order to stamp (i.e., you
 * cannot place stamp at index 3 of s).
 *
 * We want to convert s to target using at most 10 * target.length turns.
 *
 * Return an array of the index of the left-most letter being stamped at each turn. If we cannot obtain
 * target from s within 10 * target.length turns, return an empty array.
 *
 * Example 1:
 *
 * Input: stamp = "abc", target = "ababc"
 * Output: [0,2]
 * Explanation: Initially s = "?????".
 * - Place stamp at index 0 to get "abc??".
 * - Place stamp at index 2 to get "ababc".
 * [1,0,2] would also be accepted as an answer, as well as some other answers.
 *
 * Example 2:
 *
 * Input: stamp = "abca", target = "aabcaca"
 * Output: [3,0,1]
 * Explanation: Initially s = "???????".
 * - Place stamp at index 3 to get "???abca".
 * - Place stamp at index 0 to get "abcabca".
 * - Place stamp at index 1 to get "aabcaca".
 *
 * Constraints:
 *
 * - 1 <= stamp.length <= target.length <= 1000
 *
 * - stamp and target consist of lowercase English letters.
 */
public class Solution0936_StampingTheSequence_Approach2 {
    public int[] movesToStamp(String S, String T) {
        if (S == T) return new int[]{0};

        char[] SC = S.toCharArray(), TC = T.toCharArray();

        int slen = SC.length, tlen = TC.length - slen + 1, i, j;

        List<Integer> lans = new ArrayList<>();
        Boolean tdiff = true, sdiff;

        while (tdiff){
            for (i = 0, tdiff = false; i < tlen; i++) {
                for (j = 0, sdiff = false; j < slen; j++){
                    if (TC[i+j] == '*') continue;
                    else if (TC[i+j] != SC[j]) break;
                    else sdiff = true;
                }
                if (j == slen && sdiff) {
                    for (j = i, tdiff = true; j < slen + i; j++)
                        TC[j] = '*';
                    lans.add(0, i);
                }
            }
        }

        for (i = 0; i < TC.length; i++) if (TC[i] != '*') 
            return new int[]{};
        int[] ans = new int[lans.size()];
        for (i = 0; i < lans.size(); i++) ans[i] = lans.get(i);
            return ans;
    }
}

# Problem: Longest Palindromic Subsequence After at Most K Operations
# Approach: Python | DP | Top Down with Memoization | Straightforward commented, Easy to understand
# Source: https://leetcode.com/problems/longest-palindromic-subsequence-after-at-most-k-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3:
    def longestPalindromicSubsequence(self, s: str, k: int) -> int:
        # states: i, j, k represent for longest palindromic subsequence of nums[i..j] and at most k operations
        # transition states: consider 3 cases: if s[i] == s[j] => come to string insde
        #                                      if s[i] != s[j] => 2 cases: Exclude either s[i] or s[j]
        #                                      If we have remaining modifications, consider modifying one character
        dp = [[[ -1 for _ in range(k + 1)] for _ in range(len(s))] for _ in range(len(s))]

        # Recursive function to solve for the longest palindromic subsequence in the substring s[i..j] with k modifications
        def solve(i, j, k):
            # Base case: Single character is always a palindrome of length 1
            # If i == j, then the substring is a single character, and it’s trivially a palindrome of length 1.
            if i == j:
                return 1

            # Base case: If indices cross (i > j), no valid palindrome subsequence exists in this range.
            if i > j:
                return 0

            # If we've already computed the result for this substring (i..j) with k modifications, return it.
            # This is where memoization comes in to avoid redundant calculations.
            if dp[i][j][k] != -1:
                return dp[i][j][k]

            # Case 1: If the characters at both ends (s[i] and s[j]) are the same
            # This means we can safely include these characters in the palindromic subsequence.
            if s[i] == s[j]:
                # The result for s[i..j] with k modifications is the result for s[i+1..j-1] (inner substring) with the same k,
                # plus 2 since we can include both s[i] and s[j] in the subsequence.
                dp[i][j][k] = solve(i + 1, j - 1, k) + 2
            else:
                # Case 2: If the characters at both ends (s[i] and s[j]) are different
                # We have two options: either exclude s[i] or exclude s[j].
                # We take the maximum result of excluding either side.
                dp[i][j][k] = max(solve(i + 1, j, k), solve(i, j - 1, k))

                # Case 3: If we have remaining modifications (k > 0), we can modify one of the characters
                # to make s[i] and s[j] the same, and potentially extend the palindrome.
                if k > 0:
                    # Calculate the direct distance between s[i] and s[j] in terms of their character values.
                    diff = abs(ord(s[i]) - ord(s[j]))  # The direct distance between s[i] and s[j] in the alphabet.

                    # The wrap-around distance takes into account the circular nature of the alphabet (e.g., from 'z' to 'a').
                    totalDiff = min(diff, 26 - diff)  # Wrap-around distance to make the characters equal.

                    # If the required modifications (totalDiff) are less than or equal to the remaining modifications (k),
                    # we can modify one character to match the other and extend the palindrome by 2 characters.
                    if totalDiff <= k:
                        dp[i][j][k] = max(dp[i][j][k], solve(i + 1, j - 1, k - totalDiff) + 2)

            # Return the computed result for the substring s[i..j] with k modifications
            return dp[i][j][k]

        # Start solving for the entire string s[0..n-1] with at most k modifications.
        return solve(0, len(s) - 1, k)

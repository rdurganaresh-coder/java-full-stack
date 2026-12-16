# Problem: Maximize Palindrome Length From Subsequences
# Approach: A simple solution based on Longest Palindromic Subsequence (LC 516)
# Source: https://leetcode.com/problems/maximize-palindrome-length-from-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1771_MaximizePalindromeLengthFromSubsequences_Approach2:
    def longestPalindrome(self, word1: str, word2: str) -> int:

        # palindrome
        # dp[i][j] == len of longest palindrome within i,j
        # if w[i] == w[j] => dp[i][j] = ...

        # insight: you can just start off with concatenation, and ensure that i and j are on separate sides of the concat index?
        # => requires another if check, but this is cheap
        # => time and space complexity unchanged

        n = len(word1) + len(word2)
        w = word1 + word2
        split_i = len(word1) # i >= split_t => inside word 2
        dp = [[0] * n for _ in range(n)]
        ans = 0

        for i in range(n):
            dp[i][i] = 1

        for l in range(1,n):
            for i in range(n-l):
                j = i + l
                if j - i == 1:
                    dp[i][j] = 2 if w[i] == w[j] else 1 

                    if i < split_i and j >= split_i:
                        ans = max(ans, dp[i][j]) # edge case here if i,j are just on the split cutoff it could get tracked as +1 even if they don't form a palindrome crossing the border
                elif w[i] == w[j]:
                    dp[i][j] = 2 + dp[i+1][j-1]

                    if i < split_i and j >= split_i:
                        ans = max(ans, dp[i][j])
                else:
                    dp[i][j] = max(dp[i+1][j], dp[i][j-1])


        # catch edge case
        return ans if ans != 1 else 0

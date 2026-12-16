# Problem: Longest Palindromic Subsequence After at Most K Operations
# Approach: Python DP
# Source: https://leetcode.com/problems/longest-palindromic-subsequence-after-at-most-k-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2:
    def longestPalindromicSubsequence(self, s: str, k: int) -> int:

        def cost(c1, c2):
            ord1, ord2 = ord(c1), ord(c2)
            d = abs(ord1 - ord2)
            w = 26 - d  
            return min(d,w)

        @cache
        def dp(i,j,k):
            if j < i:
                return 0
            if j == i:
                return 1
            if k == 0:
                res = float('-inf')
                if s[i] == s[j]:
                    res = max(res, 2 + dp(i+1, j-1, 0))
                res = max(res, dp(i+1,j,0))
                res = max(res, dp(i,j-1,0))
                res = max(res, dp(i+1,j-1,0))
                return res
            else:
                res = float('-inf')
                if s[i] == s[j]:
                    res = max(res, 2+dp(i+1,j-1,k))
                c = cost(s[i],s[j])
                if c <= k:
                    res = max(res, 2+dp(i+1,j-1,k-c))
                res = max(res, dp(i+1,j,k))
                res = max(res, dp(i,j-1,k))
                res = max(res, dp(i+1,j-1,k))
                return res
        return dp(0, len(s)-1,k)

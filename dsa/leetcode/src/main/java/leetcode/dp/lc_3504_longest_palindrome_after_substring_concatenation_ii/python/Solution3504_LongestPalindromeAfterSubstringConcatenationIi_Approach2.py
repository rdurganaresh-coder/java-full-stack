# Problem: Longest Palindrome After Substring Concatenation II
# Approach: [Python] DP
# Source: https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2:
    def longestPalindrome(self, S, T):
        ST = S + T

        @cache
        def pali_length(A, i, j):
            # length of A[i..j] if its a palindrome, else 0
            if i >= j:
                return +(i == j)
            if A[i] != A[j]:
                return -inf
            return 2 + pali_length(A, i + 1, j - 1)

        @cache
        def S_suffix(i, j):
            # max length palindrome starting with S[i] in S
            if i >= j:
                return +(i == j)
            return max(pali_length(S, i, j), S_suffix(i, j - 1))

        @cache
        def T_prefix(i, j):
            # max length palindrome ending with T[j] in T
            if i >= j:
                return +(i == j)
            return max(pali_length(T, i, j), T_prefix(i + 1, j))

        @cache
        def dp(i, j):
            # answer when considering ST[i..j] possibly with deleted middle
            if i >= j:
                return +(i == j)
            ans = max(S_suffix(i, len(S) - 1), T_prefix(0, j - len(S)))
            if i < len(S) and j >= len(S) and ST[i] == ST[j]:
                ans = max(ans, 2 + dp(i + 1, j - 1))
            return ans

        ans = max(S_suffix(i, len(S) - 1) for i in range(len(S)))
        ans = max(ans, *(T_prefix(0, j) for j in range(len(T))))
        for i in range(len(S)):
            for j in range(len(S), len(S) + len(T)):
                ans = max(ans, dp(i, j))

        pali_length.cache_clear()
        S_suffix.cache_clear()
        T_prefix.cache_clear()
        dp.cache_clear()

        return ans

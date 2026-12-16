# Problem: Maximize Palindrome Length From Subsequences
# Approach: Maximize Palindrome Length From Subsequences — DP & Longest Palindromic Subsequence Optimization.
# Source: https://leetcode.com/problems/maximize-palindrome-length-from-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1771_MaximizePalindromeLengthFromSubsequences_Approach1:
    def longestPalindrome(self, word1: str, word2: str) -> int:

        @cache
        def fn(lo, hi):
            """Return length of longest palindromic subsequence."""
            if lo >= hi: return int(lo == hi)
            if word[lo] == word[hi]: return 2 + fn(lo+1, hi-1)
            return max(fn(lo+1, hi), fn(lo, hi-1))

        ans = 0
        word = word1 + word2
        for x in ascii_lowercase: 
            i = word1.find(x) 
            j = word2.rfind(x)
            if i != -1 and j != -1: ans = max(ans, fn(i, j + len(word1)))
        return ans

# Problem: Count Different Palindromic Subsequences
# Approach: Count Different Palindromic Subsequences — DP with Interval Expansion & Deduplication Optimization.
# Source: https://leetcode.com/problems/count-different-palindromic-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0730_CountDifferentPalindromicSubsequences:
    def countPalindromicSubsequences(self, s: str) -> int:

        @lru_cache(None)
        def dp(left: int, rght: int, res = 0):

            for ch in 'abcd':

                l, r = s.find(ch,left,rght), s.rfind(ch,left,rght)

                res+= 0 if l==-1 else 1 if l==r else dp(l+1,r)+2

            return res %1_000_000_007

        return dp(0,len(s))

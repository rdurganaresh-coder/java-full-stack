# Problem: Guess Number Higher or Lower II
# Approach: Python3 || dp, binSearch w/ explanation || T/S: 89% / 41%
# Source: https://leetcode.com/problems/guess-number-higher-or-lower-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0375_GuessNumberHigherOrLowerIi:
    def getMoneyAmount(self, n):

        @lru_cache(None)              # <-- we cache function results to avoid recomputing them
        def dp(l = 1, r = n)-> int:
            if r-l < 1: return 0      # <-- base case for the recursion; one number in [l,r]       
            ans = 1000                # <-- the answer for n = 200 is 952

            for choice in range((l+r)//2,r):
                ans = min(ans,choice+max(dp(l,choice-1),dp(choice+1,r)))

            return ans

        return dp()

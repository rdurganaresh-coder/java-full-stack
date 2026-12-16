# Problem: Longest Unequal Adjacent Groups Subsequence II
# Approach: ✅ Six Simple Lines of Code
# Source: https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach3:
    def getWordsInLongestSubsequence(self, w: List[str], g: List[int]) -> List[str]:
        dp = []
        for s,g1 in zip(w,g):
            dp.append(max((q for t,g2,q in zip(w,g,dp) 
                    if g1!=g2 and len(s)==len(t) and sum(map(ne,s,t))<2),
                key=len,default=[]) + [s])

        return max(dp,key=len)

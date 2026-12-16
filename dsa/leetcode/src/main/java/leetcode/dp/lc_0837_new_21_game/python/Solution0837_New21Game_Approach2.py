# Problem: New 21 Game
# Approach: Sliding window of fixed size+DP||beats 100%
# Source: https://leetcode.com/problems/new-21-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0837_New21Game_Approach2:
    def new21Game(self, n: int, k: int, maxPts: int) -> float:
        if k==0 or n>=k+maxPts-1: return 1.0
        dp=[0.0]*(n+1)
        dp[0]=1
        wsum, prob, l=1.0, 0.0, 0
        for r in range(1, n+1):
            dp[r]=wsum/maxPts
            if r<k:
                wsum+=dp[r]
            else:
                prob+=dp[r]
            if r>=maxPts:
                wsum-=dp[l]
                l+=1
        return prob

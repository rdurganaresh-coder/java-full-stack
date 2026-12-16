# Problem: Maximum Difference Score in a Grid
# Approach: Forward iteration and prefix grid min
# Source: https://leetcode.com/problems/maximum-difference-score-in-a-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3148_MaximumDifferenceScoreInAGrid:
    def maxScore(self, grid: List[List[int]]) -> int:
        m=len(grid)
        n=len(grid[0])
        dp=[[float('-inf')]*(n) for _ in range(m)]
        pref=[[float('-inf')]*(n) for _ in range(m)]
        #pref should store the best of dp[i][j]-grid[i][j]
        ans=float('-inf')
        pref[0][0]=-grid[0][0]
        for i in range(m):
            for j in range(n):
                best=float('-inf')
                if i>0:
                    best=max(best,pref[i-1][j])
                if j>0:
                    best=max(best,pref[i][j-1])
                dp[i][j]=max(dp[i][j],best+grid[i][j])
                pref[i][j]=max(dp[i][j]-grid[i][j],-grid[i][j])
                if i>0:
                    pref[i][j]=max(pref[i-1][j],pref[i][j])
                if j>0:
                    pref[i][j]=max(pref[i][j-1],pref[i][j])
                ans=max(ans,dp[i][j])
        return ans

# Problem: Maximum Points Tourist Can Earn
# Approach: Easy,Small,Well Explained, Beginner Friendly Solution , Recursive (memoization) , Top-down DP
# Source: https://leetcode.com/problems/maximum-points-tourist-can-earn/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import sys
sys.setrecursionlimit(10**8)

class Solution3332_MaximumPointsTouristCanEarn_Approach3:
    def maxScore(self, n: int, k: int, stayScore: List[List[int]], travelScore: List[List[int]]) -> int:
        @lru_cache(maxsize=None)
        def dpAns(currK,currN):
            if(currK == k):
                return 0
            #stay
            ans = stayScore[currK][currN]+dpAns(currK+1,currN) 
            # move
            for j in range(n):
                if(j != currN):
                    ans = max(ans, travelScore[currN][j]+dpAns(currK+1,j))
            return ans

        ans = 0
        dp = {}
        for i in range(n):
            ans = max(ans, dpAns(0,i))
        return ans

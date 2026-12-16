# Problem: Minimum Time to Remove All Cars Containing Illegal Goods
# Approach: Python 2 solutions: DP using loops ( Accepted ),  Recursive Memoization ( Memory Exceeded )
# Source: https://leetcode.com/problems/minimum-time-to-remove-all-cars-containing-illegal-goods/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach2:
    def minimumTime(self, s: str) -> int:
        n = len(s)
        @lru_cache(None)
        def f(i,state=0):
            if i==n:return 0
            if state==0:
                return min (
                    f(i,state+1),
                    1 + f(i+1,state)
                )
            elif state==1:
                return min(
                    f(i,state+1),
                    (2 if s[i]=='1' else 0) + f(i+1,state))
            else:
                return n - i
        #return f(0)



        curr = {0:0, 1:0, 2:0}
        nex = curr.copy()

        for i in range(n-1,-1,-1):
            for state in (2,1,0):
                if state==0:
                    curr[state] = min(curr[state+1], 1+nex[state])
                elif state==1:
                    curr[state] = min(curr[state+1], (2 if s[i]=='1' else 0)+nex[state])
                else:
                    curr[state] = n - i
            nex = curr.copy()

        return nex[0]

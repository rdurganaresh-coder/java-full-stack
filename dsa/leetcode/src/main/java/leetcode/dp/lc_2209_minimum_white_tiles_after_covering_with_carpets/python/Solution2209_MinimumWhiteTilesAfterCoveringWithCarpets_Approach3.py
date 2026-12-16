# Problem: Minimum White Tiles After Covering With Carpets
# Approach: Python3 beat 65%
# Source: https://leetcode.com/problems/minimum-white-tiles-after-covering-with-carpets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach3:
    def minimumWhiteTiles(self, floor: str, numCarpets: int, carpetLen: int) -> int:
        #prefix sum
        n=len(floor)
        pre = [0]

        for i in range(0,n):
            pre.append(pre[-1]+int(floor[i]))

        #print(pre)

        look=[]
        for i in range(n):
            tt= floor[i:].find("1")
            if tt==-1:
                look.append(n)
                break
            else:
                look.append(i+tt)
        look = look+([n]*(n-len(look)))
        print(look)
        #replace find next with look up instead
        def findNext(index):
            return look[index]



        @cache
        def dp(i,k):
            if k==0:
                return pre[-1]-pre[i]
            if i>=n-carpetLen:
                return 0
            #fill and find next white
            l=dp(findNext(i+1),k)+int(floor[i])
            r=dp(findNext(i+carpetLen),k-1)
            return min(l,r)

        return dp(findNext(0),numCarpets)

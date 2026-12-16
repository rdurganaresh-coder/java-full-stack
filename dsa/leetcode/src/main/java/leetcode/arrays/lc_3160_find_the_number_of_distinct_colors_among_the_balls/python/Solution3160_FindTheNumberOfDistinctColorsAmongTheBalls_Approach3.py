# Problem: Find the Number of Distinct Colors Among the Balls
# Approach: 2 hash maps 1 pass||C++95.82% Python
# Source: https://leetcode.com/problems/find-the-number-of-distinct-colors-among-the-balls/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3:
    def queryResults(self, limit: int, queries: List[List[int]]) -> List[int]:
        n=len(queries)
        ans=[0]*n
        mp={}
        color=defaultdict(int)
        i=0
        for x, c in queries:
            if x in mp:
                c0=mp[x]
                color[c0]-=1
                if color[c0]==0:
                    color.pop(c0)
            mp[x]=c
            color[c]+=1
            ans[i]=len(color)
            i+=1
        return ans

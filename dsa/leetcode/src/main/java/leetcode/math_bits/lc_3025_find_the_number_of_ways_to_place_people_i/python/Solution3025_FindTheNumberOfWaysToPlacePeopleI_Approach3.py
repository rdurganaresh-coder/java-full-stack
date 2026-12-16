# Problem: Find the Number of Ways to Place People I
# Approach: Same as the hard LC 3027||Beats 100%
# Source: https://leetcode.com/problems/find-the-number-of-ways-to-place-people-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3:
    def numberOfPairs(self, P: List[List[int]]) -> int:
        P.sort(key=lambda p: (-p[0], p[1]))
        n, ans=len(P), 0
        for i in range(n-1):
            y=1<<31
            for j in range(i+1, n):
                if y>P[j][1]>=P[i][1]:
                    ans+=1
                    y=P[j][1]
        return ans

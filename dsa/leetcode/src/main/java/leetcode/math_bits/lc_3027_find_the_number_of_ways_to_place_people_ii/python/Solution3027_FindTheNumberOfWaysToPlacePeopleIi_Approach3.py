# Problem: Find the Number of Ways to Place People II
# Approach: Sort+Double loop|beats 100%|C|C++|Java|Py3|Rust
# Source: https://leetcode.com/problems/find-the-number-of-ways-to-place-people-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach3:
    def numberOfPairs(self, P: List[List[int]]) -> int:
        P.sort(key=lambda p:(-p[0], p[1]))
        ans, n=0, len(P)
        for i in range(n-1):
            y, yi=1<<31, P[i][1]
            for j in range(i+1, n):
                yj=P[j][1]
                if y>yj>=yi:
                    ans+=1
                    y=yj
                    if yi==yj: break
        return ans

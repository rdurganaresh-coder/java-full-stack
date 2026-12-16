# Problem: Stone Game VII
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/stone-game-vii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1690_StoneGameVii_Approach1:
    def stoneGameVII(self, a: List[int]) -> int:
        return (f:=lru_cache(1500)(lambda i,j,p=[0,*accumulate(a)]:
            i<j and max(p[j]-p[i]-f(i+1,j),p[j-1]-p[i-1]-f(i,j-1))))(1,len(a))

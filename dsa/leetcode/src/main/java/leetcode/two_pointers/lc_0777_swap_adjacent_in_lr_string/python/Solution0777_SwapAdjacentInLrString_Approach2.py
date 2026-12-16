# Problem: Swap Adjacent in LR String
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/swap-adjacent-in-lr-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0777_SwapAdjacentInLrString_Approach2:
    def canChange(self, s: str, t: str) -> bool:
        return (f:=lambda q:(p for p in enumerate(q) if p[1]!='X')) and all(c==w and (i<=j,i>=j)[c=='L'] for (i,c),(j,w) in zip_longest(f(s),f(t),fillvalue=(0,'')))

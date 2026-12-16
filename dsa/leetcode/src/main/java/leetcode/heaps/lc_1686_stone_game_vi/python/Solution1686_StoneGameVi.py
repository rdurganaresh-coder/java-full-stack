# Problem: Stone Game VI
# Approach: ✅ Three Simple Lines of Code
# Source: https://leetcode.com/problems/stone-game-vi/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1686_StoneGameVi:
    def stoneGameVI(self, a: List[int], b: List[int]) -> int:
        a,b = zip(*sorted(zip(a,b),key=sum))
        q,p = sum(a[::-2]),sum(b[-2::-2])
        return (q>p)-(q<p)

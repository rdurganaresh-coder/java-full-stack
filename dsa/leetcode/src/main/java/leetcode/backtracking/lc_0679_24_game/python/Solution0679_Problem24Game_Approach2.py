# Problem: 24 Game
# Approach: ✅ Four Simple Lines of Code
# Source: https://leetcode.com/problems/24-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0679_Problem24Game_Approach2:
    def judgePoint24(self, a: List[int]) -> bool:
        if len(a)==1: return isclose(a[0],24)
        return any(self.judgePoint24([q]+rest)
            for v,u,*rest in permutations(a)
                for q in {v+u,v-u,v*u,u and v/u})

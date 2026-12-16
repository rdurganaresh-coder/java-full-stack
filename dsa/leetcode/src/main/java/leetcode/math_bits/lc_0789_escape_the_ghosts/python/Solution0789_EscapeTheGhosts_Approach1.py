# Problem: Escape The Ghosts
# Approach: Easypython code with functions
# Source: https://leetcode.com/problems/escape-the-ghosts/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0789_EscapeTheGhosts_Approach1:
    def escapeGhosts(self, ghosts: List[List[int]], target: List[int]) -> bool:
        def moves(x , y):
            count = 0
            count += abs(x[0] - y[0])
            count += abs(x[1] - y[1])

            return count

        a = []
        for i in ghosts:
            a.append(moves(i,target))

        z = moves(target , [0,0])

        ans = True

        for i in a:
            if i <= z:
                ans = False

        return ans

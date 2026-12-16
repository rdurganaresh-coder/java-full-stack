# Problem: Find Champion I
# Approach: 💌[C++/Java/Python/JavaScript]🪟🗝️| BEATS 100%⚡⌛🧠 with EASY EXPLANATION✅
# Source: https://leetcode.com/problems/find-champion-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2923_FindChampionI:
    def findChampion(self, grid: List[List[int]]) -> int:
        winner = 0
        n = len(grid)
        for opponent in range(n):
            if opponent == winner:
                continue
            if grid[winner][opponent] == 0:
                winner = opponent
        return winner

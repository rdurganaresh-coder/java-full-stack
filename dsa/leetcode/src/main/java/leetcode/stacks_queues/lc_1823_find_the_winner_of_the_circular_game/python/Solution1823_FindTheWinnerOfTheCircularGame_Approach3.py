# Problem: Find the Winner of the Circular Game
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/find-the-winner-of-the-circular-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1823_FindTheWinnerOfTheCircularGame_Approach3:
    def findTheWinner(self, n: int, k: int) -> int:
        return self.winnerHelper(n, k) + 1

    def winnerHelper(self, n: int, k: int) -> int:
        if n == 1:
            return 0
        return (self.winnerHelper(n - 1, k) + k) % n

# Problem: Stone Game IV
# Approach: 😼 Game Theory DP; Step by Step from Brute Force; Minimax, DFS Memo, Tabulation;
# Source: https://leetcode.com/problems/stone-game-iv/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1510_StoneGameIv_Approach2:
    def winnerSquareGame(self, n):
        # Intuition: plain recursive minimax, Alice maximizes, Bob minimizes, no caching
        return self.game(n, True)

    def game(self, n, isAlice):
        if n == 0:
            return not isAlice
        i = 1
        while i * i <= n:
            if isAlice:
                if self.game(n - i * i, False):
                    return True
            else:
                if not self.game(n - i * i, True):
                    return False
            i += 1
        return not isAlice

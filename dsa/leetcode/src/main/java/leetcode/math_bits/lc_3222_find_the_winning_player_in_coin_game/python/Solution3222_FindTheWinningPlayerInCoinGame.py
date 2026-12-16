# Problem: Find the Winning Player in Coin Game
# Approach: Find the Winning Player in Coin Game
# Source: https://leetcode.com/problems/find-the-winning-player-in-coin-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3222_FindTheWinningPlayerInCoinGame:
    def winningPlayer(self, x: int, y: int) -> str:
        max_turns = min(x, y // 4)

        if max_turns % 2 == 1:
            return "Alice"
        else:
            return "Bob"

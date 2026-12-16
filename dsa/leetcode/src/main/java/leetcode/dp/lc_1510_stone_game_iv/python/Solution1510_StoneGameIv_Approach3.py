# Problem: Stone Game IV
# Approach: 26ms | Beats 86.89% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/stone-game-iv/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1510_StoneGameIv_Approach3:
    def winnerSquareGame(self, n: int) -> bool:
        dp = [False] * (n + 1)

        dp[0] = False

        for i in range(1, n + 1):
            j = 1
            while j * j <= i:
                if not dp[i - j * j]:
                    dp[i] = True

                    break

                j += 1

        return dp[n]

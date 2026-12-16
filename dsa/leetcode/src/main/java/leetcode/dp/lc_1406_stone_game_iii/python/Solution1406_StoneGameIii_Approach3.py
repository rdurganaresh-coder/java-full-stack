# Problem: Stone Game III
# Approach: 12ms | Beats 86.94% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/stone-game-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1406_StoneGameIii_Approach3:
    def stoneGameIII(self, stoneValue: List[int]) -> str:

        n = len(stoneValue)

        dp = [0] * (n + 1)

        for i in range(n - 1, -1, -1):

            dp[i] = float("-inf")
            total = 0

            for j in range(i, min(n, i + 3)):

                total += stoneValue[j]

                dp[i] = max(dp[i], total - dp[j + 1])

        if dp[0] > 0:
            return "Alice"
        elif dp[0] < 0:
            return "Bob"
        else:
            return "Tie"

# Problem: Sum Game
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/sum-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1927_SumGame_Approach1:
    def sumGame(self, num: str) -> bool:
        n = len(num)

        def get(s: str) -> (int, int):
            nn = qq = 0
            for ch in s:
                if ch == "?":
                    qq += 1
                else:
                    nn += int(ch)
            return nn, qq

        n0, q0 = get(num[: n // 2])
        n1, q1 = get(num[n // 2 :])

        return (q0 + q1) % 2 == 1 or n0 - n1 != (q1 - q0) * 9 // 2

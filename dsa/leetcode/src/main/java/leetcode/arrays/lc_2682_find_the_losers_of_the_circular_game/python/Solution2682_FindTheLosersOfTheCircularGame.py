# Problem: Find the Losers of the Circular Game
# Approach: 🌟 By using Set  💯🔥🗿
# Source: https://leetcode.com/problems/find-the-losers-of-the-circular-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2682_FindTheLosersOfTheCircularGame:
    def circularGameLosers(self, n: int, k: int) -> List[int]:
        seen = set()
        pos = 0
        step = 1
        while pos not in seen:
            seen.add(pos)
            pos = (pos + step * k) % n
            step += 1
        return [i + 1 for i in range(n) if i not in seen]

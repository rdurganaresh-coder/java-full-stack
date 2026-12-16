# Problem: Alice and Bob Playing Flower Game
# Approach: number of x+y=odd||beats 100%
# Source: https://leetcode.com/problems/alice-and-bob-playing-flower-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3021_AliceAndBobPlayingFlowerGame_Approach2:
    def flowerGame(self, n: int, m: int) -> int:
        return n*m//2

# Problem: Alice and Bob Playing Flower Game
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/alice-and-bob-playing-flower-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3021_AliceAndBobPlayingFlowerGame_Approach1:
    def flowerGame(self, n: int, m: int) -> int:
        return (m * n) // 2

# Problem: Chalkboard XOR Game
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/chalkboard-xor-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0810_ChalkboardXorGame_Approach3:
    def xorGame(self, nums: list[int]) -> bool:
        xor = 0
        for num in nums:
            xor ^= num
        return xor == 0 or len(nums) % 2 == 0

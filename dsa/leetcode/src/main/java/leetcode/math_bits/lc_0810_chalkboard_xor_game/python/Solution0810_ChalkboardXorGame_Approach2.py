# Problem: Chalkboard XOR Game
# Approach: simple explanation
# Source: https://leetcode.com/problems/chalkboard-xor-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0810_ChalkboardXorGame_Approach2:
    def xorGame(self, nums: List[int]) -> bool:
        totalXor = 0
        for value in nums:
            totalXor ^= value

        isXorZero = (totalXor == 0)
        hasEvenLength = (len(nums) % 2 == 0)

        return isXorZero or hasEvenLength

# Problem: Chalkboard XOR Game
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/chalkboard-xor-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0810_ChalkboardXorGame_Approach1(object):
    def xorGame(self, nums):
        return reduce(operator.xor, nums) == 0 or len(nums) % 2 == 0

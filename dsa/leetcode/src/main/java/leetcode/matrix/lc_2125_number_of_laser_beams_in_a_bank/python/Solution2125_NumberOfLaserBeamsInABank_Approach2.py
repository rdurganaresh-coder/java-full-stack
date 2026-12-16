# Problem: Number of Laser Beams in a Bank
# Approach: Beats 100% | Explained
# Source: https://leetcode.com/problems/number-of-laser-beams-in-a-bank/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2125_NumberOfLaserBeamsInABank_Approach2:
    def numberOfBeams(self, bank: List[str]) -> int:
        beams, prev = 0, 0
        for row in bank:
            devices = row.count("1")
            if devices:
                beams += prev * devices
                prev = devices
        return beams

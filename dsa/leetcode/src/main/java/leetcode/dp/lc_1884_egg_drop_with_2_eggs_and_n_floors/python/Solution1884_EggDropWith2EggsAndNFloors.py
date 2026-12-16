# Problem: Egg Drop With 2 Eggs and N Floors
# Approach: Asked in USA based company for swe Role as puzzel 
# Source: https://leetcode.com/problems/egg-drop-with-2-eggs-and-n-floors/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1884_EggDropWith2EggsAndNFloors:
    def twoEggDrop(self, n: int) -> int:
        i = 1
        while (i * (i + 1)) // 2 < n:
            i += 1
        return i

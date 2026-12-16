# Problem: Apple Redistribution into Boxes
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/apple-redistribution-into-boxes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3074_AppleRedistributionIntoBoxes_Approach1:
    def minimumBoxes(self, apple: List[int], capacity: List[int]) -> int:
        total_apples = sum(apple)
        capacity.sort(reverse=True)

        need = 0
        while total_apples > 0:
            total_apples -= capacity[need]
            need += 1

        return need

# Problem: Building Boxes
# Approach: 1739. Building Boxes
# Source: https://leetcode.com/problems/building-boxes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1739_BuildingBoxes_Approach2:
    def minimumBoxes(self, n: int) -> int:
        height = 0
        while n > 0:
            height += 1
            n -= (height * (height + 1)) // 2

        decrease = 0
        while n < 0:
            decrease += 1
            n += height - decrease + 1

        if n > 0:
            decrease -= 1

        return (height * (height + 1)) // 2 - decrease

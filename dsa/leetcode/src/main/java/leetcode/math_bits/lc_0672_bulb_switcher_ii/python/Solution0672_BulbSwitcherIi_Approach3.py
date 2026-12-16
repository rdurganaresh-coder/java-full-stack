# Problem: Bulb Switcher II
# Approach: O(1) REALLY EASY SOLUTION PYTHON. STRAIGHT FORWARD ANSWER
# Source: https://leetcode.com/problems/bulb-switcher-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0672_BulbSwitcherIi_Approach3:
    def flipLights(self, n: int, m: int) -> int:
        if m == 0:
            return 1
        if n == 1:
            return 2
        if n == 2 and m == 1:
            return 3
        if n == 2 or m == 1:
            return 4
        if m == 2:
            return 7
        return 8

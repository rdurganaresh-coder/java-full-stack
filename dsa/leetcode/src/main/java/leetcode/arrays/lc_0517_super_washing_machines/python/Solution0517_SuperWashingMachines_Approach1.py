# Problem: Super Washing Machines
# Approach: Python 3   ||   divmod and accumulate   ||   T/S: 99% / 89%
# Source: https://leetcode.com/problems/super-washing-machines/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0517_SuperWashingMachines_Approach1:
    def findMinMoves(self, machines: List[int]) -> int:

        ave, rem = divmod(sum(machines),len(machines))    # <– 1.
        if rem: return -1                                 #

        machines = [m - ave for m in machines]            # <– 2.

        return max(max(machines),                         # <– 3.
                   max(map(abs,(accumulate(machines)))))  # <– 4.

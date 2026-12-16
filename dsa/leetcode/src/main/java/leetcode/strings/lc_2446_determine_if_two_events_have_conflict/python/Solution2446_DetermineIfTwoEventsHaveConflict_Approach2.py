# Problem: Determine if Two Events Have Conflict
# Approach: Python Elegant & Short | Four Cases
# Source: https://leetcode.com/problems/determine-if-two-events-have-conflict/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2446_DetermineIfTwoEventsHaveConflict_Approach2:
    def haveConflict(self, a: list[str], b: list[str]) -> bool:
        a_start, a_end = a
        b_start, b_end = b

        # First event starts before second ends or ends after second starts
        if b_start <= a_start <= b_end or b_start <= a_end <= b_end:
            return True

        # Second event starts before first ends or ends after first starts
        if a_start <= b_start <= a_end or a_start <= b_end <= a_end:
            return True

        return False

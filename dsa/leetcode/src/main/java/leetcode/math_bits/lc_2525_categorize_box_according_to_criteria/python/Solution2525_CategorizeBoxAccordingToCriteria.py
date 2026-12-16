# Problem: Categorize Box According to Criteria
# Approach: Bulky and Heavy Flags | C++ Java Python JS
# Source: https://leetcode.com/problems/categorize-box-according-to-criteria/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2525_CategorizeBoxAccordingToCriteria:
    def categorizeBox(self, length: int, width: int, height: int, mass: int) -> str:
        isb, ish = False, False
        x = length
        x *= height
        x *= width
        if length >= 10000 or width >= 10000 or height >= 10000 or x >= 1000000000:
            isb = True
        if mass >= 100:
            ish = True
        if isb and ish:
            return "Both"
        if not isb and not ish:
            return "Neither"
        if isb:
            return "Bulky"
        return "Heavy"

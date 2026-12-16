# Problem: Minimum Impossible OR
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/minimum-impossible-or/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2568_MinimumImpossibleOr:
    def minImpossibleOR(self, a: List[int]) -> int:
        return next(1<<i for i in range(31) if 1<<i not in a)

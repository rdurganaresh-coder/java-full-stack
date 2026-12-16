# Problem: 4Sum II
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/4sum-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0454_Problem4sumIi:
    def fourSumCount(self, a: List[int], b: List[int], w: List[int], o: List[int]) -> int:
        z = Counter(v+u for v in a for u in b)
        return sum(z[-p-q] for p in w for q in o)

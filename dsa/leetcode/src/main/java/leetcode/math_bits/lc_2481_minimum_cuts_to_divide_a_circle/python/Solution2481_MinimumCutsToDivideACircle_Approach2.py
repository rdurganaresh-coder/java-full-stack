# Problem: Minimum Cuts to Divide a Circle
# Approach: Minimum Cuts to Divide a Circle (O(1) Solution) (One-liner)
# Source: https://leetcode.com/problems/minimum-cuts-to-divide-a-circle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2481_MinimumCutsToDivideACircle_Approach2:
    def numberOfCuts(self, n: int) -> int:
        return n//2 if not n%2 else (0 if n==1 else n)

# Problem: Minimum Cuts to Divide a Circle
# Approach: Python | O(1) Time & Space | 3 One-Line Solutions
# Source: https://leetcode.com/problems/minimum-cuts-to-divide-a-circle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2481_MinimumCutsToDivideACircle_Approach3:
    def numberOfCuts(self, n: int) -> int:
        return n // 2 if n % 2 == 0 or n == 1 else n

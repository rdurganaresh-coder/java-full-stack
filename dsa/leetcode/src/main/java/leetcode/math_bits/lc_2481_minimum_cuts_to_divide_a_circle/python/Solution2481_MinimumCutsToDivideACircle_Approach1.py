# Problem: Minimum Cuts to Divide a Circle
# Approach: 2481. Minimum Cuts to Divide a Circle, Time complexity: O(1), Space complexity: O(1)
# Source: https://leetcode.com/problems/minimum-cuts-to-divide-a-circle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2481_MinimumCutsToDivideACircle_Approach1:
    def numberOfCuts(self, n) -> int:
        if (n %2 == 1 and n > 1):
            return n
        else:
            return n // 2

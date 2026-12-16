# Problem: Smallest Even Multiple
# Approach: 2413. Smallest Even Multiple, Time complexity: O(N), Space complexity: O(1)
# Source: https://leetcode.com/problems/smallest-even-multiple/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import math

class Solution2413_SmallestEvenMultiple_Approach1:
    def smallestEvenMultiple(self, n: int) -> int:
        return math.lcm(2, n)

# Problem: Smallest Number With All Set Bits
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/smallest-number-with-all-set-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3370_SmallestNumberWithAllSetBits_Approach1:
    def smallestNumber(self, n: int) -> int:
        x = 1
        while x < n:
            x = x * 2 + 1
        return x

# Problem: Count Distinct Numbers on Board
# Approach: One liner math solution
# Source: https://leetcode.com/problems/count-distinct-numbers-on-board/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2549_CountDistinctNumbersOnBoard_Approach1:
    def distinctIntegers(self, n: int) -> int:
        return max(1,n-1)

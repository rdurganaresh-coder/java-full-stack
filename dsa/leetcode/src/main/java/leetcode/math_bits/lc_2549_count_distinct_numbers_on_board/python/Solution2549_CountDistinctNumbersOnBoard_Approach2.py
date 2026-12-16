# Problem: Count Distinct Numbers on Board
# Approach: One Line
# Source: https://leetcode.com/problems/count-distinct-numbers-on-board/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2549_CountDistinctNumbersOnBoard_Approach2:
    def distinctIntegers(self, n: int) -> int:
        return n - 1 or 1

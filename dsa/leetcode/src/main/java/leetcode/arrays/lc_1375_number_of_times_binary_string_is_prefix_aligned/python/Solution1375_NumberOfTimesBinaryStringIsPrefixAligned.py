# Problem: Number of Times Binary String Is Prefix-Aligned
# Approach: python3
# Source: https://leetcode.com/problems/number-of-times-binary-string-is-prefix-aligned/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1375_NumberOfTimesBinaryStringIsPrefixAligned:
    def numTimesAllBlue(self, flips: list[int]) -> int:
        return sum(map(eq, accumulate(flips, max), count(1)))  # biggest flip so far == flips so far

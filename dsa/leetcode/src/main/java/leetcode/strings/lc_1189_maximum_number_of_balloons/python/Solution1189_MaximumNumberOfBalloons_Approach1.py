# Problem: Maximum Number of Balloons
# Approach: Maximum Number of Balloons || Hash Table || Frequency Array ||  Beats 100%
# Source: https://leetcode.com/problems/maximum-number-of-balloons/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1189_MaximumNumberOfBalloons_Approach1:
    def maxNumberOfBalloons(self, text: str) -> int:
        f = Counter(text)
        return min(f["b"], f["a"], f["l"] >> 1, f["o"] >> 1, f["n"])

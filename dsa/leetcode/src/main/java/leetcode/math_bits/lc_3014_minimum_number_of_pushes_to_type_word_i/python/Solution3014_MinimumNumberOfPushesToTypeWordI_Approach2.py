# Problem: Minimum Number of Pushes to Type Word I
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-number-of-pushes-to-type-word-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3014_MinimumNumberOfPushesToTypeWordI_Approach2:
    def minimumPushes(self, word: str) -> int:
        n = len(word)
        m = (n - 1) // 8 + 1
        return m * (m - 1) * 4 + (n - (m - 1) * 8) * m

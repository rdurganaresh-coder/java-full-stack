# Problem: Longest Uncommon Subsequence I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/longest-uncommon-subsequence-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0521_LongestUncommonSubsequenceI:
    def findLUSlength(self, a: str, b: str) -> int:
        if a == b:
            return -1
        else:
            return max(len(a), len(b))

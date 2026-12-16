# Problem: Count Binary Substrings
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/count-binary-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0696_CountBinarySubstrings_Approach2(object):
    def countBinarySubstrings(self, s):
        groups = [len(list(v)) for _, v in itertools.groupby(s)]
        return sum(min(a, b) for a, b in zip(groups, groups[1:]))

# Problem: Minimum Number of Changes to Make Binary String Beautiful
# Approach: ✅ Pairs, Not Runs | One XOR | Beats 100%
# Source: https://leetcode.com/problems/minimum-number-of-changes-to-make-binary-string-beautiful/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach3:
    def minChanges(self, s: str) -> int:
        return sum(a != b for a, b in batched(s, 2))

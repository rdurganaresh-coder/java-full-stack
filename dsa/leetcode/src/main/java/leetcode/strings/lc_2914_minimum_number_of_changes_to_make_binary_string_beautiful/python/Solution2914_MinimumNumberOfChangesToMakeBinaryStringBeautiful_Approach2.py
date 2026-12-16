# Problem: Minimum Number of Changes to Make Binary String Beautiful
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-number-of-changes-to-make-binary-string-beautiful/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach2:
    def minChanges(self, s: str) -> int:
        min_changes_required = 0

        # Check pairs of characters (i, i+1) with step size 2
        for i in range(0, len(s), 2):
            # If characters in current pair don't match,
            # we need one change to make them equal
            if s[i] != s[i + 1]:
                min_changes_required += 1
        return min_changes_required


"""
pythonic one liner:

class Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach2:
    def minChanges(self, s: str) -> int:
        # Count changes needed for each unmatched pair
        return sum(s[i] != s[i + 1] for i in range(0, len(s), 2))
"""

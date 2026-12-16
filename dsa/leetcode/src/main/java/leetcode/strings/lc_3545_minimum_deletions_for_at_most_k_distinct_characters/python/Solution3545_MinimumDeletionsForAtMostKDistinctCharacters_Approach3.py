# Problem: Minimum Deletions for At Most K Distinct Characters
# Approach: py one line
# Source: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3:
    def minDeletion(self, s: str, k: int) -> int:
        return sum(sorted(Counter(s).values())[:-k])

# Problem: Minimum Deletions for At Most K Distinct Characters
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach1:
    def minDeletion(self, s: str, k: int) -> int:
        cnt = sorted(Counter(s).values(), reverse=True)
        return len(s) - sum(cnt[:k])

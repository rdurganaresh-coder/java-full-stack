# Problem: Minimum Deletions for At Most K Distinct Characters
# Approach: Python3 || 2 lines,  nsmallest  || T/S: 99% / 76%
# Source: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2:
    def minDeletion(self, s: str, k: int) -> int:

        ctr = defaultdict(int)
        for ch in s: ctr[ch]+= 1

        return sum(nsmallest(len(ctr) - k, ctr.values()))

# Problem: Minimum Deletions to Make String K-Special
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-deletions-to-make-string-k-special/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1:
    def minimumDeletions(self, word: str, k: int) -> int:
        cnt = defaultdict(int)
        for c in word:
            cnt[c] += 1
        res = len(word)
        for a in cnt.values():
            deleted = 0
            for b in cnt.values():
                if a > b:
                    deleted += b
                elif b > a + k:
                    deleted += b - (a + k)
            res = min(res, deleted)
        return res

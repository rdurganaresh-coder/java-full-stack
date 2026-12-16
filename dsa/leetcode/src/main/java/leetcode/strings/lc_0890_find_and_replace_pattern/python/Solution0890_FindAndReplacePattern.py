# Problem: Find and Replace Pattern
# Approach: 🌟 Simplest Solution For Beginners 💯🔥
# Source: https://leetcode.com/problems/find-and-replace-pattern/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0890_FindAndReplacePattern:
    def findAndReplacePattern(self, words: List[str], pattern: str) -> List[str]:

        counts = [pattern.index(i) for i in pattern]
        res = []
        for i in words:
            count = []
            for j in i:
                count.append(i.index(j))
            if count == counts:
                res.append(i)
        return res

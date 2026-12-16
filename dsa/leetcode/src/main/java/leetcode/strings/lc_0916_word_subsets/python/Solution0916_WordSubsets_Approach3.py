# Problem: Word Subsets
# Approach: Simple Brute Force Solution✅ || C++| Java | Python | JavaScript
# Source: https://leetcode.com/problems/word-subsets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0916_WordSubsets_Approach3:
    def wordSubsets(self, words1: List[str], words2: List[str]) -> List[str]:
        from collections import Counter

        req = Counter()
        for word in words2:
            cur = Counter(word)
            for ch in cur:
                req[ch] = max(req[ch], cur[ch])

        ans = []
        for word in words1:
            cur = Counter(word)
            if all(cur[ch] >= req[ch] for ch in req):
                ans.append(word)

        return ans

# Problem: Minimum Additions to Make Valid String
# Approach: Greedy Count of "abc" Groups, Beats 100%
# Source: https://leetcode.com/problems/minimum-additions-to-make-valid-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2645_MinimumAdditionsToMakeValidString:
    def addMinimum(self, word: str) -> int:
        groups=1
        for i in range(1,len(word)):
            if word[i]<=word[i-1]:
                groups+=1
        return groups*3-len(word)

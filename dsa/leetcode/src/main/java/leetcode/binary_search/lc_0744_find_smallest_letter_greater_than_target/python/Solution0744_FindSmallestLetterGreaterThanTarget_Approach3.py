# Problem: Find Smallest Letter Greater Than Target
# Approach: 2 lines->1 line|beats 100%
# Source: https://leetcode.com/problems/find-smallest-letter-greater-than-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0744_FindSmallestLetterGreaterThanTarget_Approach3:
    def nextGreatestLetter(self, L: List[str], target: str) -> str:
        i=bisect_right(L, target)
        return L[i] if i<len(L) else L[0]

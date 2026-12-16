# Problem: Find Smallest Letter Greater Than Target
# Approach: simple explanation
# Source: https://leetcode.com/problems/find-smallest-letter-greater-than-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0744_FindSmallestLetterGreaterThanTarget_Approach2:
    def nextGreatestLetter(self, letters: List[str], target: str) -> str:
        low, high = 0, len(letters) - 1
        pos = -1

        while low <= high:
            mid = low + (high - low) // 2
            if letters[mid] > target:
                pos = mid
                high = mid - 1
            else:
                low = mid + 1

        return letters[0] if pos == -1 else letters[pos]

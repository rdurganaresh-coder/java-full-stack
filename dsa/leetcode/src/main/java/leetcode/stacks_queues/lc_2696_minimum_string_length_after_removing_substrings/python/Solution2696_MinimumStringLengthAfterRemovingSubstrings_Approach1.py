# Problem: Minimum String Length After Removing Substrings
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-string-length-after-removing-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1:
    def minLength(self, s: str) -> int:
        # Continue processing while "AB" or "CD" substrings exist
        while "AB" in s or "CD" in s:
            if "AB" in s:
                # Remove all occurrences of "AB"
                s = s.replace("AB", "")
            elif "CD" in s:
                # Remove all occurrences of "CD"
                s = s.replace("CD", "")

        return len(s)

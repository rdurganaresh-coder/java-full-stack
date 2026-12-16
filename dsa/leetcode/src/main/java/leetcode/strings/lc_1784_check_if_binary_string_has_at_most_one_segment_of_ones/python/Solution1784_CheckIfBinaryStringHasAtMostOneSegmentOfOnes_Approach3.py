# Problem: Check if Binary String Has at Most One Segment of Ones
# Approach: B K's Solution (100% Beats || HINT: No Leading Zeros || 1Line Solution)
# Source: https://leetcode.com/problems/check-if-binary-string-has-at-most-one-segment-of-ones/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3:
    def checkOnesSegment(self, s: str) -> bool:
        for i in range(1, len(s)):
            if s[i] == '1' and s[i - 1] == '0': 
                return False
        return True

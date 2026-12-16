# Problem: Check if Binary String Has at Most One Segment of Ones
# Approach: 🔥Naruto Beats 100% VIDEO - SEE IT VISUALLY 🔥
# Source: https://leetcode.com/problems/check-if-binary-string-has-at-most-one-segment-of-ones/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2:
    def checkOnesSegment(self, s: str) -> bool:
        seen_zero = False

        for c in s:
            if c == '0':
                seen_zero = True
            elif seen_zero:
                return False

        return True

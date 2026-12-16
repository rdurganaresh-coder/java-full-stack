# Problem: Check if Binary String Has at Most One Segment of Ones
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/check-if-binary-string-has-at-most-one-segment-of-ones/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach1:
    def checkOnesSegment(self, s: str) -> bool:
        return "01" not in s

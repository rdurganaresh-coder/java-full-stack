# Problem: Number of Segments in a String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/number-of-segments-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0434_NumberOfSegmentsInAString_Approach1:
    def countSegments(self, s):
        return len(s.split())

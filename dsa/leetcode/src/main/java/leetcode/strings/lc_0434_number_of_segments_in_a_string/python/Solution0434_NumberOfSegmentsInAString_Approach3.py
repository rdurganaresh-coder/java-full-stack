# Problem: Number of Segments in a String
# Approach: Clean ✅ | Simple ✨ | Beats 💯% 🔥 | Easy to Understand 💡 | Efficient ⚡ | 2 Approaches 🔄
# Source: https://leetcode.com/problems/number-of-segments-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0434_NumberOfSegmentsInAString_Approach3(object):
    def countSegments(self, s):
        return len(s.split())

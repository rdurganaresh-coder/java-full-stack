# Problem: Maximum Repeating Substring
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/maximum-repeating-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1668_MaximumRepeatingSubstring_Approach2:
    def maxRepeating(self, s: str, w: str) -> int:
        return bisect_left(range(len(s)+1),1,key=lambda k:w*k not in s)-1

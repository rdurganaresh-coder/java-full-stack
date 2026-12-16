# Problem: Maximum Number of Occurrences of a Substring
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/maximum-number-of-occurrences-of-a-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach2:
    def maxFreq(self, s: str, q: int, l: int, L: int) -> int:
        return max(Counter(t for t in findall(f'(?=(.{{{l}}}))',s)
            if len({*t})<=q).values(),default=0)

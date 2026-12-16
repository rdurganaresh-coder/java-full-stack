# Problem: Minimum Time to Type Word Using Special Typewriter
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/minimum-time-to-type-word-using-special-typewriter/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2:
    def minTimeToType(self, word: str) -> int:

        t, pos = 0, "a"
        for  w in word:
            dist = abs(ord(w) - ord(pos))
            t += min(dist, 26 - dist) + 1
            pos = w
        return t

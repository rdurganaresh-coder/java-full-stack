# Problem: Assign Cookies
# Approach:  [Beats 99.31%🔥] | Using Greedy for Beginners🍪 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/assign-cookies/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0455_AssignCookies_Approach2:
    def findContentChildren(self, g: List[int], s: List[int]) -> int:
        g.sort()
        s.sort()
        i = j = 0

        while i < len(s) and j < len(g):
            if g[j] <= s[i]:
                j += 1
            i += 1

        return j

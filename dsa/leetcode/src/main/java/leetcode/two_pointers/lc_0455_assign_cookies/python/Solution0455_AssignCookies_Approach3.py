# Problem: Assign Cookies
# Approach: Clean ✅ | Simple ✨ | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/assign-cookies/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0455_AssignCookies_Approach3:
    def findContentChildren(self, g, s):
        g.sort()
        s.sort()
        i = 0
        j = 0
        count = 0

        while i < len(g) and j < len(s):
            if g[i] <= s[j]:
                count += 1
                i += 1
                j += 1
            elif g[i] > s[j]:
                j += 1
            else:
                i += 1

        return count

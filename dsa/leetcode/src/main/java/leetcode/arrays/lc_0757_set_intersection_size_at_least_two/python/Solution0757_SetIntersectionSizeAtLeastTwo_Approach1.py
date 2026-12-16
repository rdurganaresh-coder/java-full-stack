# Problem: Set Intersection Size At Least Two
# Approach: ⚡BEATS 💯%⚡ ALL LANGUAGES C, C++, JAVA, PYTHON
# Source: https://leetcode.com/problems/set-intersection-size-at-least-two/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0757_SetIntersectionSizeAtLeastTwo_Approach1(object):
    def intersectionSizeTwo(self, intervals):
        intervals.sort(key=lambda x: (x[1], -x[0]))

        ans = 0
        a, b = -1, -1

        for l, r in intervals:
            if l > b:
                a = r - 1
                b = r
                ans += 2
            elif l > a:
                a = b
                b = r
                ans += 1

        return ans

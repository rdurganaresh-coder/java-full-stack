# Problem: Construct the Rectangle
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/construct-the-rectangle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from math import sqrt

class Solution0492_ConstructTheRectangle:
    def constructRectangle(self, area: int) -> list[int]:
        w = int(sqrt(area))
        while area%w:
            w -= 1
        return [area//w, w]

# Problem: Intersection of Multiple Arrays
# Approach: Python Elegant & Short | 1-Line
# Source: https://leetcode.com/problems/intersection-of-multiple-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from functools import reduce
from operator import and_


class Solution2248_IntersectionOfMultipleArrays:
    def intersection(self, arrays: list[list[int]]) -> list[int]:
        return sorted(reduce(and_, map(set, arrays)))

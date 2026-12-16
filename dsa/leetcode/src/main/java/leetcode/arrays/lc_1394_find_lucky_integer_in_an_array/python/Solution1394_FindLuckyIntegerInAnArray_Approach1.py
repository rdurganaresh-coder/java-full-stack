# Problem: Find Lucky Integer in an Array
# Approach: Count freq& backward loop vs 1-liner Counter||C++ Py3 beats 100%
# Source: https://leetcode.com/problems/find-lucky-integer-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1394_FindLuckyIntegerInAnArray_Approach1:
    def findLucky(self, arr: List[int]) -> int:
        return max((x for x, f in Counter(arr).items() if x==f), default=-1)

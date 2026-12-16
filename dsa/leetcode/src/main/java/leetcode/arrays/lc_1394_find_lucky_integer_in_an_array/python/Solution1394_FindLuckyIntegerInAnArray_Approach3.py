# Problem: Find Lucky Integer in an Array
# Approach: Python3 ||  filter, then max || T/S: 99% / 96%
# Source: https://leetcode.com/problems/find-lucky-integer-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1394_FindLuckyIntegerInAnArray_Approach3:
    def findLucky(self, arr: list[int]) -> int:

        d = defaultdict(int)
        for num in arr: d[num]+= 1

        return max(filter(lambda x: d[x] == x, d), default = -1)

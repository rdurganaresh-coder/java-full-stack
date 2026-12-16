# Problem: Find Lucky Integer in an Array
# Approach: Beat 100% simple seven lines of code
# Source: https://leetcode.com/problems/find-lucky-integer-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1394_FindLuckyIntegerInAnArray_Approach2:
    def findLucky(self, arr: list[int]) -> int:
        from collections import Counter

        freq = Counter(arr)
        lucky = -1

        for num, count in freq.items():
            if num == count:
                lucky = max(lucky, num)

        return lucky

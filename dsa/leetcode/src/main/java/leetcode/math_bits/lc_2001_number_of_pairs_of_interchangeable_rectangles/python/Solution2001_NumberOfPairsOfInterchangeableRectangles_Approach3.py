# Problem: Number of Pairs of Interchangeable Rectangles
# Approach: Hashmap + combination ease and concise
# Source: https://leetcode.com/problems/number-of-pairs-of-interchangeable-rectangles/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach3:
    def interchangeableRectangles(self, rectangles: List[List[int]]) -> int:
        dic = defaultdict(int)

        for i in rectangles:
            ratio = i[0]/i[1]
            dic[ratio] += 1

        res = 0
        for i in dic:
            res += (dic[i] *(dic[i] - 1))/2
        return int(res)

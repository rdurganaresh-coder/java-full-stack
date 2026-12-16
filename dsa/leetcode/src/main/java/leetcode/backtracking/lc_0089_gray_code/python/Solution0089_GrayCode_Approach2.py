# Problem: Gray Code
# Approach: Top 100% solution
# Source: https://leetcode.com/problems/gray-code/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0089_GrayCode_Approach2:
    def grayCode(self, n: int) -> List[int]:
        #calculating how many elements we will have
        iters = 1 << n 
        ret = [0]*iters

        for y in range(iters):
            #easiest way to convert binary to gray
            ret[y] = y ^ (y>>1)

        return ret

# Problem: DI String Match
# Approach: Efficient Two Pointer solution to this Shitty Question. 
# Source: https://leetcode.com/problems/di-string-match/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0942_DiStringMatch_Approach2:
    def diStringMatch(self, s: str) -> List[int]:
        left = 0
        right = len(s)

        res = []
        for char in s:
            if char == 'I':
                res.append(left)
                left+=1
            else:
                res.append(right)
                right-=1
        res.append(left)
        return res

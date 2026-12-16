# Problem: Reach a Number
# Approach: Mathematical Solution With Derivation - Beats 100% Python
# Source: https://leetcode.com/problems/reach-a-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0754_ReachANumber_Approach2:
    def reachNumber(self, target: int) -> int:
        target=abs(target)
        firstN = math.ceil((-1+((1+8*target)**0.5))/2)
        for n in range(firstN,2*target):
            S = (n*(n+1)-2*target)/4
            if int(S)==S:
                return n

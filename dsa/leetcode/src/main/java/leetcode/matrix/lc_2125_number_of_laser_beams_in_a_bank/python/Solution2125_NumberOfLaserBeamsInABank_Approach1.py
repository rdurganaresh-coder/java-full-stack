# Problem: Number of Laser Beams in a Bank
# Approach: multiplicative principle of counting
# Source: https://leetcode.com/problems/number-of-laser-beams-in-a-bank/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2125_NumberOfLaserBeamsInABank_Approach1:
    def numberOfBeams(self, bank: List[str]) -> int:
        ans=0
        prev=0
        for row in bank:
            dev=row.count('1')
            if dev>0:
                ans+=dev*prev
                prev=dev
        return ans

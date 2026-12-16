# Problem: Max Consecutive Ones
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/max-consecutive-ones/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0485_MaxConsecutiveOnes_Approach2:
    def findMaxConsecutiveOnes(self, a: List[int]) -> int:
        return max(accumulate(a,lambda q,v:q*v+v))

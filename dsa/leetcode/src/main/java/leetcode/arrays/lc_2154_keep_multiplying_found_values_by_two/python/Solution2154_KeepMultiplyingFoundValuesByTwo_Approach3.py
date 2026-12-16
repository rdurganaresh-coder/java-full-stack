# Problem: Keep Multiplying Found Values by Two
# Approach: Bitset is good||beats 100%
# Source: https://leetcode.com/problems/keep-multiplying-found-values-by-two/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2154_KeepMultiplyingFoundValuesByTwo_Approach3:
    def findFinalValue(self, nums: List[int], original: int) -> int:
        seen=set(nums)
        x=original
        while x<=1000:
            if x in seen: x*=2
            else: break
        return x

# Problem: Keep Multiplying Found Values by Two
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/keep-multiplying-found-values-by-two/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2:
    def findFinalValue(self, nums: List[int], original: int) -> int:
        s = set(nums)
        while original in s:
            original *= 2
        return original

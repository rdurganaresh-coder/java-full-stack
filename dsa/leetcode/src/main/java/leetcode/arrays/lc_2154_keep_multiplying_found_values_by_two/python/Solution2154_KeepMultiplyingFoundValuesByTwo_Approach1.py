# Problem: Keep Multiplying Found Values by Two
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/keep-multiplying-found-values-by-two/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1:
    def findFinalValue(self, nums: List[int], original: int) -> int:
        nums.sort()
        for num in nums:
            if num == original:
                original *= 2
        return original

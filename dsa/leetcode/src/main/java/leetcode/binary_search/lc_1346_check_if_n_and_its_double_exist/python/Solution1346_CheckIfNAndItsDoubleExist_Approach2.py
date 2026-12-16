# Problem: Check If N and Its Double Exist
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/check-if-n-and-its-double-exist/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1346_CheckIfNAndItsDoubleExist_Approach2:
    def checkIfExist(self, arr: List[int]) -> bool:
        seen = set()
        for num in arr:
            # Check if 2 * num or num / 2 exists in the set
            if 2 * num in seen or (num % 2 == 0 and num // 2 in seen):
                return True
            # Add the current number to the set
            seen.add(num)
        # No valid pair found
        return False

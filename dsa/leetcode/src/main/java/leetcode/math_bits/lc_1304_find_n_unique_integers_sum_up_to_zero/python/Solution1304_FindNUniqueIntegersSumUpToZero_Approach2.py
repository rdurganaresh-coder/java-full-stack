# Problem: Find N Unique Integers Sum up to Zero
# Approach: Elegant Closed form 1 liner Solutions
# Source: https://leetcode.com/problems/find-n-unique-integers-sum-up-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1304_FindNUniqueIntegersSumUpToZero_Approach2:
    def sumZero(self, n: int) -> List[int]:
        return [ n * (1 - n) // 2] + list(range(1, n))

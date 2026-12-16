# Problem: Find N Unique Integers Sum up to Zero
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-n-unique-integers-sum-up-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1304_FindNUniqueIntegersSumUpToZero_Approach1:
    def sumZero(self, n: int) -> List[int]:
        ans = []
        for i in range(1, n // 2 + 1):
            ans.append(i)
            ans.append(-i)
        if n % 2 == 1:
            ans.append(0)
        return ans

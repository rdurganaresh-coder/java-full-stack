# Problem: Beautiful Arrangement II
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/beautiful-arrangement-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0667_BeautifulArrangementIi_Approach2:
    def constructArray(self, n: int, k: int) -> List[int]:
        ans = [0] * n
        c = 0
        for v in range(1, n - k):
            ans[c] = v
            c += 1
        for i in range(k + 1):
            ans[c] = n - k + i // 2 if i % 2 == 0 else n - i // 2
            c += 1
        return ans

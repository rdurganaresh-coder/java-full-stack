# Problem: Find Minimum Log Transportation Cost
# Approach: ✅Simple O(1) Solution | Explanation | Java | C++ | Python |✨
# Source: https://leetcode.com/problems/find-minimum-log-transportation-cost/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3560_FindMinimumLogTransportationCost_Approach1:
    def minCuttingCost(self, n: int, m: int, k: int) -> int:

        ans = 0

        if m <= k and n <= k:
            return 0

        if m > k and n <= k:
            ans += (m - k) * k
        if n > k and m <= k:
            ans += (n - k) * k


        return ans

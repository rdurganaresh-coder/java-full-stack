# Problem: Maximize Number of Nice Divisors
# Approach: Python 1-liner
# Source: https://leetcode.com/problems/maximize-number-of-nice-divisors/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1808_MaximizeNumberOfNiceDivisors_Approach2:
    def maxNiceDivisors(self, v: int) -> int:
        return 1 if v==1 else pow(3,v//3,10**9+7) * [1,333333337,2][v%3] % (10**9+7)

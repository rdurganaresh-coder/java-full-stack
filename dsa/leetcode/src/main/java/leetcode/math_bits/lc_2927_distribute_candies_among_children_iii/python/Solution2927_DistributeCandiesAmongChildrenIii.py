# Problem: Distribute Candies Among Children III
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/distribute-candies-among-children-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


def cal(x):
    if x < 0:
        return 0
    return x * (x - 1) // 2


class Solution2927_DistributeCandiesAmongChildrenIii:
    def distributeCandies(self, n: int, limit: int) -> int:
        return (
            cal(n + 2)
            - 3 * cal(n - limit + 1)
            + 3 * cal(n - (limit + 1) * 2 + 2)
            - cal(n - 3 * (limit + 1) + 2)
        )

# Problem: Distribute Candies Among Children I
# Approach: [Maths Solution 🔥] | Beginner Friendly Explanation🚀 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/distribute-candies-among-children-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2928_DistributeCandiesAmongChildrenI_Approach1:
    def distributeCandies(self, n: int, limit: int) -> int:
        min_first = max(0, n - 2 * limit)
        max_first = min(n, limit)
        ways = 0

        for i in range(min_first, max_first + 1):
            N = n - i  # Remaining candies

            min_ch2 = max(0, N - limit)
            max_ch2 = min(N, limit)

            ways += max_ch2 - min_ch2 + 1  # Count valid pairs (second, third)

        return ways

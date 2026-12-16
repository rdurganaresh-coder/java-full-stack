# Problem: Maximum Candies Allocated to K Children
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART
# Source: https://leetcode.com/problems/maximum-candies-allocated-to-k-children/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List

class Solution2226_MaximumCandiesAllocatedToKChildren_Approach3:
    def maximumCandies(self, candies: List[int], k: int) -> int:
        if sum(candies) < k: return 0  # Not enough candies

        left, right = 1, max(candies)
        result = 0

        while left <= right:
            mid = (left + right) // 2
            if self.canDistribute(candies, k, mid):
                result = mid
                left = mid + 1  # Try larger `mid`
            else:
                right = mid - 1  # Try smaller `mid`

        return result

    def canDistribute(self, candies: List[int], k: int, val: int) -> bool:
        return sum(c // val for c in candies) >= k

# Problem: Maximum Candies Allocated to K Children
# Approach: ✔️ Binary Search | Python | C++ | Java | JS | Go | C# | Swift
# Source: https://leetcode.com/problems/maximum-candies-allocated-to-k-children/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2226_MaximumCandiesAllocatedToKChildren_Approach2:
    def maximumCandies(self, candies: List[int], k: int) -> int:        
        left, right = 1, max(candies)
        result = 0

        while left <= right:
            mid = (left + right) // 2

            children_count = sum(pile // mid for pile in candies)

            if children_count >= k:
                result = mid
                left = mid + 1
            else:
                right = mid - 1

        return result

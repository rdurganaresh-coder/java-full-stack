# Problem: Shortest Subarray With OR at Least K I
# Approach: Optimal Solution beats 100% 😉
# Source: https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3095_ShortestSubarrayWithOrAtLeastKI:
    def minimumSubarrayLength(self, nums: List[int], k: int) -> int:
        n = len(nums)
        ans = inf

        for left in range(n):
            temp = 0
            for right in range(left,n):
                temp |= nums[right]

                if temp>=k:
                    ans = min(ans,right-left+1)
                    break

        return ans if ans!=inf else -1

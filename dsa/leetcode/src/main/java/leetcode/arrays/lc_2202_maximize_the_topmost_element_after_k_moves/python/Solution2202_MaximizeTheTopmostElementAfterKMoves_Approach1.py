# Problem: Maximize the Topmost Element After K Moves
# Approach: Clean $O(N)$ Logic + All Test Cases included.
# Source: https://leetcode.com/problems/maximize-the-topmost-element-after-k-moves/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach1:
    def maximumTop(self, nums: list[int], k: int) -> int:
        n = len(nums)

        # Edge case: One element, odd moves leaves it empty
        if n == 1 and k % 2 == 1:
            return -1

        # If k is 0, nothing changes
        if k == 0:
            return nums[0] if n > 0 else -1

        # We can only ever consider elements within the first k+1 positions
        # Take the max of the first k-1 elements
        max_seen = -1
        upper_limit = min(n, k - 1)
        for i in range(upper_limit):
            if nums[i] > max_seen:
                max_seen = nums[i]

        # If k < n, we can also choose to pop k elements and leave nums[k] on top
        if k < n:
            max_seen = max(max_seen, nums[k])

        return max_seen

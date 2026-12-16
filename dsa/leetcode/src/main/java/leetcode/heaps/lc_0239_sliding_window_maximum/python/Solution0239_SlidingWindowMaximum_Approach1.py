# Problem: Sliding Window Maximum
# Approach: 【Video】Keep decreasing order in deque
# Source: https://leetcode.com/problems/sliding-window-maximum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0239_SlidingWindowMaximum_Approach1:
    def maxSlidingWindow(self, nums: List[int], k: int) -> List[int]:
        res = []
        q = deque()

        for idx, num in enumerate(nums):
            while q and q[-1] < num:
                q.pop()
            q.append(num)

            if idx >= k and nums[idx - k] == q[0]:
                q.popleft()

            if idx >= k - 1:
                res.append(q[0])

        return res

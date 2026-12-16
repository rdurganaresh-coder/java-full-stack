# Problem: Next Greater Element IV
# Approach: Efficient Second Greater Element Search Using Monotonic and Regular Queues
# Source: https://leetcode.com/problems/next-greater-element-iv/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2454_NextGreaterElementIv_Approach2:
    def secondGreaterElement(self, nums: List[int]) -> List[int]:
        m = len(nums)
        res = [-1] * m
        q = deque()
        q2 = []

        # 2 4 0 9 6
        # first greater integer
        # 4 9 9 -1 -1
        # second greater integer

        for i, num in enumerate(nums):
            while q2 and nums[q2[-1]] < num:
                idx = q2.pop()
                res[idx] = num

            temp = []
            while q and nums[q[-1]] < num:
                idx = q.pop()
                temp.append(idx)

            for _ in reversed(temp):
                q2.append(_)

            q.append(i)

        return res

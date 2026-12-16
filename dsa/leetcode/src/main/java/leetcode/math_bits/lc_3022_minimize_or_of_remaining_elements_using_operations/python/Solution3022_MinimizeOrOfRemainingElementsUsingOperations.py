# Problem: Minimize OR of Remaining Elements Using Operations
# Approach: Greedy | Most Significant Bit First | Python
# Source: https://leetcode.com/problems/minimize-or-of-remaining-elements-using-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3022_MinimizeOrOfRemainingElementsUsingOperations:
    def minOrAfterOperations(self, nums: List[int], k: int) -> int:
        mask = (1 << 31) - 1
        for i in range(30, -1, -1):
            tmp_mask = mask & ~(1 << i)
            cnt = 0
            carry = (1 << 31) - 1
            for i, val in enumerate(nums):
                if (carry & val & ~tmp_mask):
                    cnt += 1
                    carry &= val
                else:
                    carry = (1 << 31) - 1
            if (cnt <= k):
                mask = tmp_mask

        return mask

# Problem: Maximize the Topmost Element After K Moves
# Approach: Very easy | Beat 100% | Python | Explanation 👌☠🦁
# Source: https://leetcode.com/problems/maximize-the-topmost-element-after-k-moves/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach2:
    def maximumTop(self, nums: List[int], k: int) -> int:

        n=len(nums)

        if k==0: 
            return nums[0]
        if n == 1:
            return -1 if k % 2 == 1 else nums[0]
        if k == 1:
            return nums[1]
        if k == n:
            return max(nums[:n-1])
        if k>n:
            return max(nums)
        if k<n:
            return max(max(nums[:k-1]),nums[k])

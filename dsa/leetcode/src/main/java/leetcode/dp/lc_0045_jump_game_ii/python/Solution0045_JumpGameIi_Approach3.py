# Problem: Jump Game II
# Approach: Most Optimal Solution ✅Beats 100% | C++| Java | Python | JavaScript
# Source: https://leetcode.com/problems/jump-game-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0045_JumpGameIi_Approach3:
    def jump(self, nums):
        jumps, currentEnd, farthest = 0, 0, 0
        for i in range(len(nums) - 1):
            farthest = max(farthest, i + nums[i])
            if i == currentEnd:
                jumps += 1
                currentEnd = farthest
        return jumps

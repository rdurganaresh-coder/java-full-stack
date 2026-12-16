# Problem: Jump Game
# Approach: BEATS💯✅[C++/Python/Java/JavaScript] | 🪟 CLEAN SOLUTION 🗝️💌
# Source: https://leetcode.com/problems/jump-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0055_JumpGame_Approach2:
    def canJump(self, nums: List[int]) -> bool:
        goal = len(nums) - 1
        for i in range(len(nums) - 2, -1, -1):
            if nums[i] + i >= goal:
                goal = i
        return goal == 0

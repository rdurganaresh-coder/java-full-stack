# Problem: Find the Maximum Achievable Number
# Approach: Simple Solution for Beginners from a Beginner | Easy
# Source: https://leetcode.com/problems/find-the-maximum-achievable-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2769_FindTheMaximumAchievableNumber_Approach2:
    def theMaximumAchievableX(self, num: int, t: int) -> int:
        x = num + t * 2
        return x

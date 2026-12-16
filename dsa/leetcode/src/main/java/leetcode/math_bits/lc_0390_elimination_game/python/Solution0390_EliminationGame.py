# Problem: Elimination Game
# Approach: 😼 O(log n) 2 Approaches: Two Pointers vs. Recursion 
# Source: https://leetcode.com/problems/elimination-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0390_EliminationGame:
    def lastRemaining(self, n):
        left = 1
        right = n
        step = 1
        fromLeft = True

        while left < right:
            nums = (right - left) // step + 1
            if fromLeft:
                left += step
                if nums % 2 == 1:
                    right -= step
            else:
                right -= step
                if nums % 2 == 1:
                    left += step
            fromLeft = not fromLeft
            step *= 2
        return left

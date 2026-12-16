# Problem: Reach a Number
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/reach-a-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0754_ReachANumber_Approach1(object):
    def reachNumber(self, target):
        target = abs(target)
        k = 0
        while target > 0:
            k += 1
            target -= k

        return k if target % 2 == 0 else k + 1 + k%2

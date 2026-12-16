# Problem: Minimum Number of Operations to Convert Time
# Approach: leetcodedaybyday - Beats 100% with C++ and Python3
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-convert-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2224_MinimumNumberOfOperationsToConvertTime:
    def convertTime(self, current: str, correct: str) -> int:
        cur = 60 * int(current[:2]) + int(current[3:])
        target = 60 * int(correct[:2]) + int(correct[3:])
        diff = target - cur
        count = 0
        steps = [60, 15, 5, 1]
        for step in steps:
            count += diff // step
            diff %= step
        return count

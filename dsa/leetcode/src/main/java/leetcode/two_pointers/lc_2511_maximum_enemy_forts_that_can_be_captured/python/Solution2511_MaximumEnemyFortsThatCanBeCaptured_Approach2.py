# Problem: Maximum Enemy Forts That Can Be Captured
# Approach: leetcodedaybyday - Beats 100% with C++ and Beats 100% with Python3
# Source: https://leetcode.com/problems/maximum-enemy-forts-that-can-be-captured/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach2:
    def captureForts(self, forts: List[int]) -> int:
        left, right = 0, 0
        maxCapture = 0
        n = len(forts)
        while right < n:
            if forts[right] == 1 or forts[right] == -1:
                if (forts[left] == 1 and forts[right] == -1) or (forts[left] == -1 and forts[right] == 1):
                    diff = right - left - 1
                    maxCapture = max(maxCapture, diff)
                left = right
            right += 1
        return maxCapture

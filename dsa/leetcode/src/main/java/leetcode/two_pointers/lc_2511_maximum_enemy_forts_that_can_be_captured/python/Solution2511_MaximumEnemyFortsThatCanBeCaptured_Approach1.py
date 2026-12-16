# Problem: Maximum Enemy Forts That Can Be Captured
# Approach: Two Pointers Approach | Beats 100% | Easy to Understand 🔥🔥🔥
# Source: https://leetcode.com/problems/maximum-enemy-forts-that-can-be-captured/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach1:
    def captureForts(self, forts: List[int]) -> int:
        count = 0
        left = 0
        for right in range(len(forts)):
            if forts[right] != 0:
                if (forts[left] == 1 and forts[right] == -1) or (forts[left] == -1 and forts[right] ==1):
                    count = max(count, right - left - 1)
                left = right
        return count

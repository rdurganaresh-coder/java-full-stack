# Problem: Maximum Fruits Harvested After at Most K Steps
# Approach: 🔥🚀100% Runtime Beat |🧩Optimal Maximum 🍎 Fruits in K Steps🚶 | Smart Sliding Window + Step Math💡
# Source: https://leetcode.com/problems/maximum-fruits-harvested-after-at-most-k-steps/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach3:
    def maxTotalFruits(self, fruits, startPos: int, k: int) -> int:
        left = total = res = 0
        for right in range(len(fruits)):
            total += fruits[right][1]
            while left <= right and min(
                abs(startPos - fruits[left][0]) + fruits[right][0] - fruits[left][0],
                abs(startPos - fruits[right][0]) + fruits[right][0] - fruits[left][0]
            ) > k:
                total -= fruits[left][1]
                left += 1
            res = max(res, total)
        return res

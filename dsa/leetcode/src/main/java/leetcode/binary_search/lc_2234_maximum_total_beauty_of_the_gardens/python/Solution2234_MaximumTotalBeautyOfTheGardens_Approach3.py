# Problem: Maximum Total Beauty of the Gardens
# Approach: pre sum + binary search
# Source: https://leetcode.com/problems/maximum-total-beauty-of-the-gardens/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2234_MaximumTotalBeautyOfTheGardens_Approach3:
    def maximumBeauty(self, flowers: List[int], newFlowers: int, target: int, full: int, partial: int) -> int:
        n = len(flowers)
        for i in range(n):
            if flowers[i] > target:
                flowers[i] = target

        flowers.sort()
        if flowers[0] == target:
            return full * n

        preSum = [0] * n
        preSum[0] = flowers[0]
        for i in range(1, n):
            preSum[i] = preSum[i-1] + flowers[i]

        cost = [0] * n
        for i in range(n):
            cost[i] = flowers[i] * (i+1) - preSum[i]

        cpl = 0
        res = 0
        while cpl <= n:
            pos = n - cpl
            if pos < n:
                newFlowers -= target - flowers[pos]
            if newFlowers < 0:
                break

            idx = bisect.bisect_right(cost, newFlowers)
            if idx > pos:
                idx =  pos
            idx -= 1

            remain = newFlowers - cost[idx]
            x, y = remain // (idx+1), remain % (idx+1)
            low = flowers[idx] + x
            if low < target - 1:
                res = max(res, cpl * full + low * partial)
            elif low == target - 1:
                res = max(res, (cpl + y) * full + low * partial)
            else:
                return max(full * n, full * (n-1) + partial * (target-1))

            cpl += 1

        return res

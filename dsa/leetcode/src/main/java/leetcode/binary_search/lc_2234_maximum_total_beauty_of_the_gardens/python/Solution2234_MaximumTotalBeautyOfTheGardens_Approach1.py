# Problem: Maximum Total Beauty of the Gardens
# Approach: Sort + Two Pointers: Complete the Largest, Level the Smallest | O(n log n)
# Source: https://leetcode.com/problems/maximum-total-beauty-of-the-gardens/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from bisect import bisect_left
from itertools import islice

class Solution2234_MaximumTotalBeautyOfTheGardens_Approach1:
    def maximumBeauty(self, flowers: list[int], newFlowers: int, target: int, full: int, partial: int) -> int:
        flowers.sort()
        n = len(flowers)
        m = bisect_left(flowers, target)  # number of incomplete gardens

        if m == 0:
            return n * full

        need = m * target - sum(islice(flowers, m))  # cost to complete all m
        ans = j = s = 0  # s = sum of the j smallest gardens

        for i in range(m + 1):  # i = gardens left incomplete
            if i:
                need -= target - flowers[i - 1]
            if need > newFlowers:
                continue

            remaining = newFlowers - need
            beauty = (n - i) * full

            if i:
                while j < i and flowers[j] * j - s <= remaining:
                    s += flowers[j]
                    j += 1
                low = (remaining + s) // j
                if low >= target:
                    low = target - 1
                beauty += low * partial

            if beauty > ans:
                ans = beauty

        return ans

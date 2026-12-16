# Problem: Minimum Average of Smallest and Largest Elements
# Approach: ✔️✔️✔️easiest solution - brute force⚡⚡⚡PYTHON⚡⚡⚡
# Source: https://leetcode.com/problems/minimum-average-of-smallest-and-largest-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2:
    def minimumAverage(self, nums: List[int]) -> float:
        fin = []
        while len(nums) > 0:
            mini = min(nums)
            maxx = max(nums)
            fin.append((mini + maxx) / 2)
            nums.remove(mini)
            nums.remove(maxx)
        return min(fin)

# Problem: Minimum Average of Smallest and Largest Elements
# Approach: Clean ✅ | Simple ✨ | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/minimum-average-of-smallest-and-largest-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1(object):
    def minimumAverage(self, nums):
        min_avg = float('inf')
        nums.sort()
        j = len(nums)-1
        for i in range(len(nums)/2):
            avg = (nums[i] + nums[j])/2.0
            min_avg = min(avg, min_avg)
            j -= 1

        return min_avg

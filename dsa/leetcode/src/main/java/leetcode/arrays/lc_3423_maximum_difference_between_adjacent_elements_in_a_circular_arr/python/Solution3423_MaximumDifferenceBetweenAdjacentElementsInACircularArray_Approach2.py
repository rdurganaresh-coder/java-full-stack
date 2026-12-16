# Problem: Maximum Difference Between Adjacent Elements in a Circular Array
# Approach: Easy array vs 1 liner|C++ Py3 beats 100%
# Source: https://leetcode.com/problems/maximum-difference-between-adjacent-elements-in-a-circular-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2:
    def maxAdjacentDistance(self, nums: List[int]) -> int:
        return max(abs(nums[0]-nums[-1]), max(abs(x-y) for x, y in pairwise(nums)))

# Problem: Maximum Difference Between Adjacent Elements in a Circular Array
# Approach: CPP / JAVA / PYTHON ||🫅Array ||👍100% beats ||😊easy to understand
# Source: https://leetcode.com/problems/maximum-difference-between-adjacent-elements-in-a-circular-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3:
    def maxAdjacentDistance(self, nums):
        n = len(nums)
        maxa = abs(nums[0] - nums[-1])
        for i in range(n - 1):
            maxa = max(maxa, abs(nums[i] - nums[i + 1]))
        return maxa

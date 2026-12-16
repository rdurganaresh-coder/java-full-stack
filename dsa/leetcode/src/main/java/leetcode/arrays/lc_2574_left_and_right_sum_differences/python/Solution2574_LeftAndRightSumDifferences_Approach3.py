# Problem: Left and Right Sum Differences
# Approach: beats 100% | running left sum and right sum | video solution available
# Source: https://leetcode.com/problems/left-and-right-sum-differences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2574_LeftAndRightSumDifferences_Approach3:
    def leftRightDifference(self, nums: List[int]) -> List[int]:
        right_sum = sum(nums)

        left_sum = 0
        result = []

        for num in nums:
            right_sum -= num
            result.append(abs(left_sum - right_sum))
            left_sum += num

        return result

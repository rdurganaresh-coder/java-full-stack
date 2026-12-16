# Problem: Minimum Difference Between Highest and Lowest of K Scores
# Approach: Most Optimised Sliding Window | O(NlogN) | O(1) 
# Source: https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3:
    def minimumDifference(self, nums: list[int], k: int) -> int:
        if k == 1:
            return 0

        nums.sort()

        min_diff = float('inf')

        for i in range(len(nums) - k + 1):
            current_diff = nums[i + k - 1] - nums[i]
            min_diff = min(min_diff, current_diff)

        return min_diff

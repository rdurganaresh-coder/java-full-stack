# Problem: Find the Maximum Divisibility Score
# Approach: 2644. Find the Maximum Divisibility Score, Time complexity: O(N*D), Space complexity: O(1)
# Source: https://leetcode.com/problems/find-the-maximum-divisibility-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2644_FindTheMaximumDivisibilityScore_Approach1:
    def maxDivScore(self, nums, divisors):
        max_divisibility_score = None
        max_divisibility_score_divisor = None

        for i, d in enumerate(divisors):
            divisibility_score = 0
            for n in nums:
                if (n % d == 0):
                    divisibility_score += 1

            if (max_divisibility_score is None or divisibility_score >= max_divisibility_score):
                max_divisibility_score_divisor = min(max_divisibility_score_divisor, d) if divisibility_score == max_divisibility_score else d
                max_divisibility_score = divisibility_score

        return max_divisibility_score_divisor

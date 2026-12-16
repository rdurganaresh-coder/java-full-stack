# Problem: Minimum Number of Food Buckets to Feed the Hamsters
# Approach: ✅ Sharing Is Caring | 1 Line | Beats 100%
# Source: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2:
    def minimumBuckets(self, hamsters: str) -> int:
        if 'HHH' in f'H{hamsters}H':
            return -1
        return hamsters.count('H') - hamsters.count('H.H')

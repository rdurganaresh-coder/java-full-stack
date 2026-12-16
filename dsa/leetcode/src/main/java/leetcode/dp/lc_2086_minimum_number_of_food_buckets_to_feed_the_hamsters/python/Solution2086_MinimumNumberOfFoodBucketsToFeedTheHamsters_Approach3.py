# Problem: Minimum Number of Food Buckets to Feed the Hamsters
# Approach: 🎯 Lookahead Greedy: Easy Method ✅
# Source: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach3:
    def minimumBuckets(self, hamsters: str) -> int:
        n = len(hamsters)
        buckets = 0
        i = 0
        while i < n:
            if hamsters[i] != 'H':
                i += 1
                continue
            if i + 1 < n and hamsters[i + 1] == '.':
                buckets += 1
                i += 2
            elif i > 0 and hamsters[i - 1] == '.':
                buckets += 1
            else:
                return -1
            i += 1
        return buckets

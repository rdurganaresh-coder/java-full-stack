# Problem: Minimum Number of Food Buckets to Feed the Hamsters
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1:
    def minimumBuckets(self, hamsters: str) -> int:
        n = len(hamsters)
        i = ans = 0
        while i < n:
            if hamsters[i] == "H":
                if i + 1 < n and hamsters[i + 1] == ".":
                    ans += 1
                    # Skip the next two positions.
                    i += 2
                elif i - 1 >= 0 and hamsters[i - 1] == ".":
                    ans += 1
                else:
                    return -1
            i += 1
        return ans

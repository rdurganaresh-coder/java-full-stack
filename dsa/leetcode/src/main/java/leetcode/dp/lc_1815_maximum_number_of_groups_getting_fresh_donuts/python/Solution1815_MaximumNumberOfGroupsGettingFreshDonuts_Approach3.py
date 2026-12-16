# Problem: Maximum Number of Groups Getting Fresh Donuts
# Approach: 1815. Maximum Number of Groups Getting Fresh Donuts
# Source: https://leetcode.com/problems/maximum-number-of-groups-getting-fresh-donuts/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from functools import lru_cache

class Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach3:
    def maxHappyGroups(self, B, groups):
        full_sets = 0
        remainder_counts = [0] * B

        for group in groups:
            remainder = group % B
            if remainder == 0:
                full_sets += 1
            else:
                remainder_counts[remainder] += 1

        for i in range(1, B):
            complement = B - i
            if i < complement:
                matched_pairs = min(remainder_counts[i], remainder_counts[complement])
                full_sets += matched_pairs
                remainder_counts[i] -= matched_pairs
                remainder_counts[complement] -= matched_pairs
            elif i == complement:
                full_sets += remainder_counts[i] // 2
                remainder_counts[i] %= 2

        if sum(remainder_counts) == 0:
            return full_sets

        @lru_cache(None)
        def find_max(state, remaining):
            if not any(state):
                return 0

            best = 0
            for i in range(B):
                if state[i] > 0:
                    new_state = list(state)
                    new_state[i] -= 1
                    penalty = 1 if remaining == 0 else 0
                    next_remaining = (remaining - i) % B
                    best = max(best, find_max(tuple(new_state), next_remaining) + penalty)
            return best

        return full_sets + max(find_max(tuple(remainder_counts), i) for i in range(B))

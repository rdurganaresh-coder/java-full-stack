# Problem: Select K Disjoint Special Substrings
# Approach: 🔥 [Greedy + Interval Merging] Find k Disjoint Special Substrings
# Source: https://leetcode.com/problems/select-k-disjoint-special-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3458_SelectKDisjointSpecialSubstrings_Approach3:
    def maxSubstringLength(self, s: str, k: int) -> bool:
        n = len(s)
        first = {}
        last = {}

        # Step 1: record first and last occurrence
        for i, ch in enumerate(s):
            if ch not in first:
                first[ch] = i
            last[ch] = i

        intervals = []

        # Step 2: find closed intervals
        for ch in first:
            start, end = first[ch], last[ch]
            valid = True
            i = start
            while i <= end:
                d = s[i]
                if first[d] < start:
                    valid = False
                    break
                end = max(end, last[d])
                i += 1

            if valid and (start > 0 or end < n - 1):
                intervals.append((start, end))

        # Step 3: interval scheduling
        intervals.sort(key=lambda x: x[1])
        count, prev_end = 0, -1
        for start, end in intervals:
            if start > prev_end:
                count += 1
                prev_end = end
                if count >= k:
                    return True

        return False

# Problem: Shortest Matching Substring
# Approach: Two (or Three) Pointers | No KMP Implementation Needed | Clean Code | Python 
# Source: https://leetcode.com/problems/shortest-matching-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3455_ShortestMatchingSubstring_Approach2:
    def shortestMatchingSubstring(self, s: str, p: str) -> int:
        # Split pattern by "*""
        p_splits = [sp for sp in p.split("*") if sp != ""]
        num_splits = len(p_splits)
        if num_splits == 0:
            # p == "**"
            return 0
        elif num_splits == 1:
            # there is only one substring we need to match in s, so we simply find if the substring in s or not
            return len(p_splits[0]) if p_splits[0] in s else -1

        # for each splits of p, we record all the occurrence of start indices in s
        splits_indices = []
        for sub in p_splits:
            splits_indices.append([i for i in range(len(s)) if s.startswith(sub, i)])

        # for each split, we maintain a pointer to which position it is currently pointing to
        inds = [0] * (num_splits)
        minLen = float("inf")
        for first_ind in range(len(splits_indices[0])):
            inds[0] = first_ind

            for i in range(1, num_splits):
                # for each split, we need to make sure its current position is latter than the previous split
                while inds[i] < len(splits_indices[i]) and (
                    splits_indices[i][inds[i]]
                    < splits_indices[i - 1][inds[i - 1]] + len(p_splits[i - 1])
                ):
                    inds[i] += 1

                # move out of bound, so we can do a early return here
                if inds[i] >= len(splits_indices[i]):
                    return minLen if minLen != float("inf") else -1

            # if we find a valid group of indices, 
            # the length of the current matched substring would be :
            # the position of the ending index of last split + 1 - the start index of the first split
            minLen = min(
                minLen,
                splits_indices[-1][inds[-1]]
                + len(p_splits[-1])
                - splits_indices[0][inds[0]],
            )

        return minLen if minLen != float("inf") else -1

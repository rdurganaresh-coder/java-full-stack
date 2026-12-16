# Problem: Rearrange K Substrings to Form Target String
# Approach: Solution using set
# Source: https://leetcode.com/problems/rearrange-k-substrings-to-form-target-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3365_RearrangeKSubstringsToFormTargetString_Approach1:
    def isPossibleToRearrange(self, s: str, t: str, k: int) -> bool:
        assert(len(s) == len(t))

        substrings = dict()

        k = len(s) // k

        curr = ''
        for c in s:
            curr += c
            if len(curr) == k:
                substrings[curr] = substrings.get(curr, 0) + 1
                curr = ''


        curr = ''

        for c in t:
            curr += c
            if len(curr) == k:
                if curr not in substrings:
                    return False
                else:
                    substrings[curr] -= 1
                    if substrings[curr] == 0:
                        del substrings[curr]
                    curr = ''

        return len(substrings) == 0

# Problem: Replace the Substring for Balanced String
# Approach: Python3  ||  9 lines, pointers , w/ some explanation   ||  T/S: 75% / 56%
# Source: https://leetcode.com/problems/replace-the-substring-for-balanced-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1234_ReplaceTheSubstringForBalancedString_Approach1:
    def balancedString(self, s: str) -> int:

        n = len(s)
        left, ans, ctr = 0, n, Counter(s) 

        for right in range(n):                               # step the right pointer left while at least 
            ctr[s[right]] -= 1                              # one letter count is greater than the target

            while left < n and 4*max(ctr.values()) <= n:    # When letter counts are all less than n//4, step
                ans = min(ans, right-left+1)                # the left pointer to the right and update the answer.
                ctr[s[left]] += 1 
                left += 1

        return ans

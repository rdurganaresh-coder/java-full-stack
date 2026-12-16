# Problem: Minimum Length of String After Deleting Similar Ends
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/minimum-length-of-string-after-deleting-similar-ends/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach3:
    def minimumLength(self, s: str) -> int:
        l, r = 0, len(s) - 1

        while l < r and s[l] == s[r]:
            tmp = s[l]
            while l <= r and s[l] == tmp:
                l += 1
            while l <= r and s[r] == tmp:
                r -= 1
        return (r - l + 1)

# Problem: Find the Maximum Length of Valid Subsequence II
# Approach: ✅ Four Simple Lines of Code
# Source: https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3:
    def maximumLength(self, a: List[int], k: int) -> int:
        z = Counter()
        for p in product((v%k for v in a),range(k)):
            z[p] = z[p[::-1]]+1

        return max(z.values())

# Problem: Count K-Subsequences of a String With Maximum Beauty
# Approach: Python 3   ||   10 lines, combinatorics,  Counter   ||   T/S:  99%  /  74%
# Source: https://leetcode.com/problems/count-k-subsequences-of-a-string-with-maximum-beauty/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1:
    def countKSubsequencesWithMaxBeauty(self, s: str, k: int) -> int:

        mod = 1_000_000_007
        ctr = Counter(s)
        if len(ctr) < k: return 0

        _, cnt = zip(*ctr.most_common(k))
        mn = cnt[-1]
        needed, numMn = cnt.count(mn), list(ctr.values()).count(mn)

        ans = reduce(mul,filter(lambda x: x != mn, cnt), 1) %mod
        ans*= pow(mn, needed) * comb(numMn, needed) %mod

        return ans %mod

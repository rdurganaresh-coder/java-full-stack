# Problem: Count Substrings That Satisfy K-Constraint II
# Approach: [Python 3] Explanation with pictures, Sliding Window + Presum + Binary Search
# Source: https://leetcode.com/problems/count-substrings-that-satisfy-k-constraint-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3261_CountSubstringsThatSatisfyKConstraintIi:
    def countKConstraintSubstrings(self, S: str, k: int, Q: List[List[int]]) -> List[int]:
        l, n = 0, len(S)
        cnt, L, ans = [0, 0], [], []

        for r in range(n):
            cnt[int(S[r])] += 1
            while l < r and min(cnt) > k:
                cnt[int(S[l])] -= 1
                l += 1
            L.append(l)

        V = [r - L[r] + 1 for r in range(n)]
        P = list(accumulate(V, initial=0))
        for li, ri in Q:
            k = bisect_left(L, li, lo=li, hi=ri+1)
            lft = k - li
            c1 = (1 + lft) * lft // 2
            c2 = P[ri + 1] - P[k]
            ans.append(c1 + c2)

        return ans

# Problem: Minimum Operations to Make Character Frequencies Equal
# Approach: 100% Beats | (C, C++, Python, Java, JS, Go, Swift, PHP) | Easy Sorting
# Source: https://leetcode.com/problems/minimum-operations-to-make-character-frequencies-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2(object):
    def makeStringGood(self, s):
        cnt = [0] * 26
        for c in s:
            cnt[ord(c) - 97] += 1

        n = len(s)
        mx = max(cnt)
        result = n
        INF = 10**9

        for f in range(1, mx + 1):
            dp0, dp1, dp2 = 0, INF, INF

            for i in range(26):
                prev_min = min(dp0, dp1, dp2)
                next_dp0 = next_dp1 = next_dp2 = INF

                if cnt[i] == 0:
                    next_dp0 = prev_min
                elif cnt[i] >= f:
                    excess = cnt[i] - f
                    next_dp0 = prev_min + excess
                    next_dp1 = prev_min + excess
                    next_dp2 = prev_min + cnt[i]
                else:
                    need = f - cnt[i]
                    c1 = (cnt[i - 1] - f) if (i > 0 and cnt[i - 1] >= f) else 0
                    c2 = cnt[i - 1] if i > 0 else 0

                    op0 = dp0 + need
                    op1 = dp1 + max(0, need - c1) if dp1 < INF else INF
                    op2 = dp2 + max(0, need - c2) if dp2 < INF else INF

                    next_dp0 = min(op0, op1, op2)
                    next_dp2 = prev_min + cnt[i]

                dp0, dp1, dp2 = next_dp0, next_dp1, next_dp2

            result = min(result, dp0, dp1, dp2)

        return result

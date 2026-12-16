# Problem: Number of Ways to Wear Different Hats to Each Other
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/number-of-ways-to-wear-different-hats-to-each-other/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1:
    def numberWays(self, hats: List[List[int]]) -> int:
        @cache
        def dp(hat, mask):
            if mask == done:
                return 1

            if hat > 40:
                return 0

            ans = dp(hat + 1, mask)

            for person in hats_to_people[hat]:
                if mask & (1 << person) == 0:
                    ans = (ans + dp(hat + 1, mask | (1 << person))) % MOD

            return ans

        hats_to_people = defaultdict(list)
        for i in range(len(hats)):
            for hat in hats[i]:
                hats_to_people[hat].append(i)

        n = len(hats)
        MOD = 10 ** 9 + 7
        done = 2 ** n - 1
        return dp(1, 0)

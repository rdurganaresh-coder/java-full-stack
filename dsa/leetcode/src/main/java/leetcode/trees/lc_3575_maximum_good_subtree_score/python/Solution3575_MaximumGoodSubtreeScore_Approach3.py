# Problem: Maximum Good Subtree Score
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/maximum-good-subtree-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3575_MaximumGoodSubtreeScore_Approach3:
    def goodSubtreeSum(self, vals: list[int], par: list[int]) -> int:
        n = len(par)
        children = [[] for _ in range(n)]
        for i in range(1, n):
            children[par[i]].append(i)
        masks = []
        val_mask = []
        for v in vals:
            m = 0
            ok = True
            for d in str(v):
                b = 1 << int(d)
                if m & b:
                    ok = False
                    break
                m |= b
            masks.append(m)
            val_mask.append((v, m) if ok else (0, 0))

        resSum = 0

        def dfs(u: int) -> dict:
            dp = {0: 0}
            for c in children[u]:
                child_dp = dfs(c)
                new_dp = dp.copy()
                for m1, s1 in dp.items():
                    for m2, s2 in child_dp.items():
                        if m1 & m2 == 0:
                            nm = m1 | m2
                            new_dp[nm] = max(new_dp.get(nm, 0), s1 + s2)
                dp = new_dp
            v, vm = val_mask[u]
            if vm:
                for m, s in list(dp.items()):
                    if m & vm == 0:
                        nm = m | vm
                        dp[nm] = max(dp.get(nm, 0), s + v)
            nonlocal resSum
            best = max(dp.values())
            resSum = (resSum + best) % (10**9 + 7)
            return dp

        dfs(0)
        return resSum

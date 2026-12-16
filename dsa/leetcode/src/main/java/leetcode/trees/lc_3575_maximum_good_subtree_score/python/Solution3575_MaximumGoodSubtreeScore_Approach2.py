# Problem: Maximum Good Subtree Score
# Approach: DFS + Bitmask DP (with pick , not pick) | concise
# Source: https://leetcode.com/problems/maximum-good-subtree-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3575_MaximumGoodSubtreeScore_Approach2:
    def goodSubtreeSum(self, vals: List[int], parents: List[int]) -> int:
        n = len(vals)
        graph = defaultdict(list)
        for v,u in enumerate(parents):graph[u].append(v)

        def solve(l, i, msk):
            if i == len(l):return 0
            ans = solve(l, i + 1, msk) # not pick
            cur = l[i]
            while cur:
                d = cur % 10
                if (msk >> d) & 1:break
                msk |= (1 << d)
                cur //= 10
            else:ans = max(ans, l[i] + solve(l, i + 1, msk)) # pick
            return ans

        dp = {}
        def dfs(node, par):
            dp[node] = {vals[node]}
            for child in graph[node]:
                if child == par:continue
                dp[node] |= dfs(child, node)
            return dp[node]
        dfs(0, -1)

        ans = sum(solve(list(dp[node]), 0, 0) for node in range(n))
        return ans % (10 ** 9 + 7)

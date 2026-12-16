# Problem: Count Valid Paths in a Tree
# Approach: DFS | DP on Trees | Python
# Source: https://leetcode.com/problems/count-valid-paths-in-a-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


prime = [True] * 100001
prime[1] = False
p = 2
while p * p <= 100000:
    if prime[p]:
        for i in range(p * p, 100001, p):
            prime[i] = False
    p += 1

class Solution2867_CountValidPathsInATree_Approach1:
    def countPaths(self, n: int, e: List[List[int]]) -> int:
        adj = defaultdict(list)
        for u, v in e:
            adj[u].append(v)
            adj[v].append(u)

        dp = [[0, 0] for _ in range(n + 1)]
        cnt = 0

        def dfs(node, par):
            nonlocal cnt
            if prime[node]:
                dp[node][1] = 1
            else:
                dp[node][0] = 1

            for child in adj[node]:
                if child != par:
                    dfs(child, node)
                    cnt += dp[node][1] * dp[child][0] + dp[node][0] * dp[child][1] 
                    if prime[node]:
                        dp[node][1] += dp[child][0]
                    else:
                        dp[node][1] += dp[child][1]
                        dp[node][0] += dp[child][0]


        dfs(1, 0)
        return cnt

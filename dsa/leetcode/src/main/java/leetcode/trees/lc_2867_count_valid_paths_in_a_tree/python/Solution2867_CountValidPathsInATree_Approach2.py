# Problem: Count Valid Paths in a Tree
# Approach: Divide and Conquer + Backtracking [EXPLAINED]
# Source: https://leetcode.com/problems/count-valid-paths-in-a-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2867_CountValidPathsInATree_Approach2:
    def __init__(self):
        self.res = 0

    def countPaths(self, n: int, edges: List[List[int]]) -> int:
        adj = [[] for _ in range(n + 1)]
        is_prime = [0] * (n + 1)

        # Sieve of Eratosthenes to mark primes
        is_prime[1] = 1
        for i in range(2, int(n ** 0.5) + 1):
            if is_prime[i] == 1:
                continue
            for j in range(i * i, n + 1, i):
                is_prime[j] = 1

        # Create adjacency list
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)

        # DFS helper function
        def dfs(node: int, parent: int) -> List[int]:
            prime0, prime1 = 0, 0
            if is_prime[node] == 0:
                prime1 += 1
            else:
                prime0 += 1

            for neighbor in adj[node]:
                if neighbor != parent:
                    v0, v1 = dfs(neighbor, node)
                    self.res += prime0 * v1 + prime1 * v0

                    if is_prime[node] == 0:
                        prime1 += v0
                    else:
                        prime0 += v0
                    if is_prime[node] == 1:
                        prime1 += v1
            return prime0, prime1

        # Start DFS from node 1
        dfs(1, -1)
        return self.res

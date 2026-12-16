# Problem: Minimum Edge Weight Equilibrium Queries in a Tree
# Approach: Binary Lifting + LCA + Prefix || With prerequisite problem + Hint
# Source: https://leetcode.com/problems/minimum-edge-weight-equilibrium-queries-in-a-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach2:
    def minOperationsQueries(self, n: int, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        maxbits = n.bit_length() + 1
        adj = [[] for _ in range(n)]

        for u, v, w in edges:
            adj[u].append((v, w))
            adj[v].append((u, w))

        up = [[0] * maxbits for _ in range(n)]
        depth = [0] * n
        f = [[0] * 27 for _ in range(n)]

        def dfs(u: int, p: int):
            up[u][0] = p
            for nb, w in adj[u]:
                if nb == p:
                    continue
                depth[nb] = depth[u] + 1

                # Copy frequencies from parent and add the new edge weight
                for i in range(27):
                    f[nb][i] = f[u][i]
                f[nb][w] += 1

                dfs(nb, u)

        dfs(0, 0)

        # Build binary lifting table
        for j in range(1, maxbits):
            for i in range(n):
                up[i][j] = up[up[i][j-1]][j-1]

        def get_kth_ancestor(node: int, k: int) -> int:
            for j in range(maxbits):
                if (k >> j) & 1:
                    node = up[node][j]
            return node

        def get_lca(u: int, v: int) -> int:
            if depth[u] > depth[v]:
                u = get_kth_ancestor(u, depth[u] - depth[v])
            elif depth[v] > depth[u]:
                v = get_kth_ancestor(v, depth[v] - depth[u])

            if u == v:
                return u

            for j in range(maxbits - 1, -1, -1):
                if up[u][j] != up[v][j]:
                    u = up[u][j]
                    v = up[v][j]

            return up[u][0]

        ans = []
        for u, v in queries:
            lca_node = get_lca(u, v)
            dist = depth[u] + depth[v] - 2 * depth[lca_node]

            max_freq = 0
            for w in range(27):
                freq = f[u][w] + f[v][w] - 2 * f[lca_node][w]
                if freq > max_freq:
                    max_freq = freq

            ans.append(dist - max_freq)

        return ans

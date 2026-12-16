# Problem: Find Weighted Median Node in Tree
# Approach: 100% Beats | (C, C++, Python, Java, JS, Go, Swift, PHP) | Easy Sorting
# Source: https://leetcode.com/problems/find-weighted-median-node-in-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3585_FindWeightedMedianNodeInTree_Approach2:
    def findMedian(self, n: int, edges: list[list[int]], queries: list[list[int]]) -> list[int]:
        LOG = 18
        tree = [[] for _ in range(n)]
        for u, v, w in edges:
            tree[u].append((v, w))
            tree[v].append((u, w))

        parent = [[-1] * LOG for _ in range(n)]
        costs = [0] * n
        depth = [0] * n

        stack = [(0, -1, 0, 0)]
        while stack:
            node, par, cur_cost, dep = stack.pop()
            parent[node][0] = par
            costs[node] = cur_cost
            depth[node] = dep
            for adj, w in tree[node]:
                if adj != par:
                    stack.append((adj, node, cur_cost + w, dep + 1))

        for j in range(1, LOG):
            for i in range(n):
                cur_par = parent[i][j - 1]
                if cur_par != -1:
                    parent[i][j] = parent[cur_par][j - 1]

        def find_lca(u: int, v: int) -> int:
            if depth[u] < depth[v]:
                u, v = v, u
            diff = depth[u] - depth[v]
            for k in range(LOG):
                if diff & (1 << k):
                    u = parent[u][k]
            if u == v:
                return u
            for k in range(LOG - 1, -1, -1):
                if parent[u][k] != parent[v][k]:
                    u = parent[u][k]
                    v = parent[v][k]
            return parent[u][0]

        def get_kth_ancestor(node: int, k: int) -> int:
            for j in range(LOG):
                if k & (1 << j):
                    node = parent[node][j]
                    if node == -1:
                        break
            return node

        def find_between(u: int, lca: int, total_cost: int, less: bool) -> int:
            low, high = 0, depth[u] - depth[lca]
            ans = u
            while low <= high:
                mid = (low + high) // 2
                x = get_kth_ancestor(u, mid)
                dist = costs[u] - costs[x]
                if not less:
                    if 2 * dist >= total_cost:
                        ans = x
                        high = mid - 1
                    else:
                        low = mid + 1
                else:
                    if 2 * dist <= total_cost:
                        ans = x
                        low = mid + 1
                    else:
                        high = mid - 1
            return ans

        ans = []
        for u, v in queries:
            lca = find_lca(u, v)
            total_cost = costs[u] + costs[v] - 2 * costs[lca]
            if costs[u] == costs[v]:
                ans.append(lca)
            elif costs[u] > costs[v]:
                ans.append(find_between(u, lca, total_cost, False))
            else:
                ans.append(find_between(v, lca, total_cost, True))
        return ans

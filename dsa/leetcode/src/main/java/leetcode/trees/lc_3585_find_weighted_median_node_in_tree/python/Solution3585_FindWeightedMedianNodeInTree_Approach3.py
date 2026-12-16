# Problem: Find Weighted Median Node in Tree
# Approach: Python3 | Binary Lifting | Binary Search | Simple | O(n log n)
# Source: https://leetcode.com/problems/find-weighted-median-node-in-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3585_FindWeightedMedianNodeInTree_Approach3:
    def findMedian(self, n: int, edges: List[List[int]], queries: List[List[int]]) -> List[int]:

        tree = defaultdict(list)
        for u, v, cost in edges:
            tree[u].append((v, cost))
            tree[v].append((u, cost))

        parent = [[-1]*32 for _ in range(n)]
        costs = [0]*n
        depth = [0]*n

        def dfs(node, par, curCost, dep):
            parent[node][0] = par
            costs[node] = curCost
            depth[node] = dep

            for adj, cost in tree[node]:
                if adj != par:
                    dfs(adj, node, curCost + cost, dep+1)

        def buildTree(tree):

            dfs(0, -1, 0, 0)
            for i in range(n):
                for j in range(1, 32):
                    curPar = parent[i][j-1]
                    parent[i][j] = parent[curPar][j-1] if curPar != -1 else -1

        buildTree(tree)

        def findLCA(u, v):
            if depth[u] < depth[v]:
                u, v = v, u
            diff = depth[u] - depth[v]
            for kx in range(32):
                if diff & (1 << kx):
                    u = parent[u][kx]

            if u == v:
                return u

            for k in range(31, -1, -1):
                if parent[u][k] != parent[v][k]:
                    u = parent[u][k]
                    v = parent[v][k]

            return parent[u][0]

        def get_kth_ancestor(node, k):
            for j in range(32):
                if k & (1 << j):
                    node = parent[node][j]
                    if node == -1:
                        break
            return node

        def findBetween(u, lca, halfCost, less):

            low, high = 0, depth[u]-depth[lca]

            ans = u
            # print(ans, low, high)

            while low <= high:
                mid = (low + high)//2
                x = get_kth_ancestor(u, mid)

                if less == 0:
                    if costs[u] - costs[x] >= halfCost:
                        ans = x
                        high = mid - 1
                    else:
                        low = mid + 1
                else:
                    if costs[u] - costs[x] <= halfCost:
                        ans = x
                        low = mid + 1
                    else:
                        high = mid - 1

            return ans




        def findMedian(u, v):
            lca = findLCA(u, v)
            totalCost = costs[u] + costs[v] - 2*costs[lca]

            if costs[u] == costs[v]:
                return lca

            if costs[u] > costs[v]:
                return findBetween(u, lca, totalCost / 2, 0)

            return findBetween(v, lca, totalCost / 2, 1)

        ans = []
        for u, v in queries:
            ans.append(findMedian(u, v))
        return ans

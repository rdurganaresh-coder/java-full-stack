# Problem: Minimum Edge Reversals So Every Node Is Reachable
# Approach: DFS + BFS [EXPLAINED]
# Source: https://leetcode.com/problems/minimum-edge-reversals-so-every-node-is-reachable/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable:
    def minEdgeReversals(self, n, edges):
        # Adjacency list to represent the graph
        graph = defaultdict(list)  # Adjacency list for the graph
        Size = [0] * n  # Array to store the size of each subtree rooted at a node
        res = [0] * n  # Array to store the result for each node

        # Depth-first search to calculate the size of each subtree and initial result values
        def dfs(x, f):
            Size[x] = 1  # Initialize the size of the subtree rooted at x to 1
            res[x] = 0   # Initialize the result for node x to 0
            for neighbor, weight in graph[x]:
                if neighbor != f:
                    dfs(neighbor, x)  # Recursively traverse the subtree
                    Size[x] += Size[neighbor]  # Update the size of the subtree rooted at x
                    res[x] += res[neighbor]    # Update the result for node x
                    res[x] += weight          # Add the edge weight to the result

        # Second depth-first search to calculate the result values after edge reversals
        def dfs2(x, f, val):
            for neighbor, weight in graph[x]:
                if neighbor != f:
                    add = res[x] - res[neighbor]
                    if weight:
                        add -= 1  # If the edge is reversed, subtract 1 from add
                    else:
                        add += 1  # If the edge is not reversed, add 1 to add
                    dfs2(neighbor, x, val + add)  # Recursively traverse the subtree
            res[x] += val  # Update the result for node x with the calculated value

        # Build the graph
        for u, v in edges:
            graph[u].append((v, 0))  # Add edge to the graph
            graph[v].append((u, 1))  # Add reversed edge to the graph

        # Call dfs to calculate initial result values
        dfs(0, -1)
        # Call dfs2 to calculate result values after edge reversals
        dfs2(0, -1, 0)

        return res  # Return the result

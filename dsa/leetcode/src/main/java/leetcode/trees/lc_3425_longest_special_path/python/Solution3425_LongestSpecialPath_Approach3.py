# Problem: Longest Special Path
# Approach: Python3: DFS with Sliding Window (beats 100%)
# Source: https://leetcode.com/problems/longest-special-path/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3425_LongestSpecialPath_Approach3:
    def longestSpecialPath(self, edges: List[List[int]], nums: List[int]) -> List[int]:
        graph = {}
        for a,b, l in edges:
            graph[a] = graph.get(a, [])
            graph[b] = graph.get(b, [])
            graph[a].append((b,l))
            graph[b].append((a,l))

        maxi = [0, 10000000000000]
        seen = set()

        last_values = {}
        seen_stack = []
        dists = {}
        seen.add(0)

        def dfs(n, start_order, total_dist):
            dists[n] = total_dist
            seen_stack.append(n)
            order = len(seen_stack)
            occur = last_values.get(nums[n])
            if occur is not None and occur >= start_order:
                start_order = occur
            last_values[nums[n]] = order


            total_size = dists[n] - dists[seen_stack[start_order]]
            total_nodes = order - start_order

            if total_size > maxi[0]:
                maxi[0] = total_size
                maxi[1] = total_nodes
            elif total_size == maxi[0] and total_nodes < maxi[1]:
                maxi[1] = total_nodes


            for next_node, l in graph[n]:
                if next_node not in seen:
                    seen.add(next_node)
                    dfs(next_node, start_order, total_dist + l)

            last_values[nums[n]] = occur
            seen_stack.pop()

        dfs(0,0,0)
        return maxi

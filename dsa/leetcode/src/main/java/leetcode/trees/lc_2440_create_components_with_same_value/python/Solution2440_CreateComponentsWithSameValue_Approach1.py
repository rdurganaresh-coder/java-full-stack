# Problem: Create Components With Same Value
# Approach: DFS math solution [EXPLAINED]
# Source: https://leetcode.com/problems/create-components-with-same-value/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2440_CreateComponentsWithSameValue_Approach1:
    def componentValue(self, nums, edges):
        from collections import defaultdict

        # Create an adjacency list for the tree
        graph = defaultdict(list)
        for a, b in edges:
            graph[a].append(b)
            graph[b].append(a)

        total_sum = sum(nums)

        def is_valid(target):
            """Check if it's possible to partition the tree into components with the target sum."""
            visited = [False] * len(nums)

            def dfs(node):
                visited[node] = True
                current_sum = nums[node]

                for neighbor in graph[node]:
                    if not visited[neighbor]:
                        subtree_sum = dfs(neighbor)
                        if subtree_sum == -1:
                            return -1
                        current_sum += subtree_sum

                if current_sum > target:
                    return -1
                return current_sum if current_sum < target else 0

            for i in range(len(nums)):
                if not visited[i]:
                    if dfs(i) == -1:
                        return False
            return True

        # Find the maximum number of deletable edges
        for k in range(total_sum, 0, -1):
            if total_sum % k == 0:
                target = total_sum // k
                if is_valid(target):
                    return k - 1

        return 0

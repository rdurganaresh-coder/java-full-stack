# Problem: Create Components With Same Value
# Approach: DFS Solution
# Source: https://leetcode.com/problems/create-components-with-same-value/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2440_CreateComponentsWithSameValue_Approach2:
    def componentValue(self, nums: List[int], edges: List[List[int]]) -> int:
        if len(nums) == 1:
            return 0

        adj_list = defaultdict(list)
        for i, j in edges:
            adj_list[i].append(j)
            adj_list[j].append(i)

        total_sum = sum(nums)

        # Helper function to perform DFS and check if the tree can be split with `target` as the component value
        def dfs(curr, parent, target):
            total = nums[curr]
            for child in adj_list[curr]:
                if child != parent:
                    subtree_sum = dfs(child, curr, target)
                    # If the subtree can't form a valid component, return a large number to indicate failure
                    if subtree_sum == -1:
                        return -1
                    total += subtree_sum

            # If this subtree forms a valid component, "cut" it and return 0
            if total == target:
                return 0

            # Otherwise, return the current total for further propagation
            return total if total < target else -1

        # Try all possible component values (divisors of total_sum)
        for target in range(1, total_sum + 1):
            if total_sum % target == 0:
                # Try to partition the tree with this target value
                if dfs(0, -1, target) == 0:
                    # If successful, calculate the number of edges removed
                    return total_sum // target - 1

        return 0

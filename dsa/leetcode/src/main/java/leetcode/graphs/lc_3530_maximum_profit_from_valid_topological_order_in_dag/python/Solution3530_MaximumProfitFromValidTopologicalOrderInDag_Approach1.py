# Problem: Maximum Profit from Valid Topological Order in DAG
# Approach: 🔥🔥🔥 Easy O(n*2^n) Python Solution with Video 🔥🔥🔥
# Source: https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1:
    def maxProfit(self, n: int, edges: List[List[int]], score: List[int]) -> int:
        # - Greedy doesn't work because you might want to use a high scorer to unlock some low scorers
        # - Brute forcing all the topological sorts out there don't work because if there are no edges, the number of
        #   all different valid topological sorts is n! and 22! is already too much (10^21).

        # n = 4; bitmask = 1010 => node 0 is not in the subset, node 1 is, node 2 isn't, and node 3 is.
        # dp[bitmask] => maximum profit we can get once we've placed all the nodes in the bitmask in a topological order.
        # edges = [[0, 1]] then the bitmask 10 is invalid / will never be considered

        necessary_precursors: list[int] = [0] * n
        for u, v in edges:
            necessary_precursors[v] |= (1 << u)

        dp: list[int] = [-1] * (1 << n)

        # Initialization
        dp[0] = 0

        # Transitions
        curr_valid_subsets: list[int] = [0]
        for k in range(n):
            # k will represent the number of nodes we have put so far in our topological order.
            next_curr_valid_subsets: list[int] = []
            for mask in curr_valid_subsets:
                # mask will represent the valid topological ordering of size k
                # we want to create valid topological ordering of size k+1 and compute the max profit we can make
                # with them
                for j in range(n):
                    j_bit_mask: int = (1 << j)
                    if (not mask & j_bit_mask) and (mask & necessary_precursors[j] == necessary_precursors[j]):
                        new_mask = mask | j_bit_mask
                        if dp[new_mask] == -1:
                            next_curr_valid_subsets.append(new_mask)
                        dp[new_mask] = max(
                            dp[new_mask],
                            dp[mask] + (k+1) * score[j]
                        )
            curr_valid_subsets = next_curr_valid_subsets

        return dp[-1]

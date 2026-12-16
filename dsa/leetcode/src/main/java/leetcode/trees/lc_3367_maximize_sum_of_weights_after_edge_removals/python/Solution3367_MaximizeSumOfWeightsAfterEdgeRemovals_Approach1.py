# Problem: Maximize Sum of Weights after Edge Removals
# Approach: Python3 / Cpp - Bottom-up Iterative "Greedy" Solution - O(n) - Beats 100%
# Source: https://leetcode.com/problems/maximize-sum-of-weights-after-edge-removals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach1:
    def maximizeSumOfWeights(self, es: List[List[int]], k: int) -> int:
        n = len(es) + 1
        pa = [0] * n  # XOR sum of neighbor indices
        ew = [0] * n  # XOR sum of edge weights
        deg = [0] * n
        deg[0] = 2    # Sentinel: prevents root from being processed until it's the last node

        for a, b, w in es:
            pa[a] ^= b; pa[b] ^= a
            ew[a] ^= w; ew[b] ^= w
            deg[a] += 1; deg[b] += 1

        ans = 0
        hs = [[] for _ in range(n)]  # Min-heap to store top k gains from children

        for i in range(n):
            # Iterative topological sort (peeling leaves)
            while deg[i] == 1:
                deg[i] = 0
                p = pa[i]; v = ew[i]

                # Remove i from p's neighbors (update XOR sums)
                pa[p] ^= i; ew[p] ^= v
                deg[p] -= 1

                hi = hs[i]; hp = hs[p]
                ans += sum(hi) # Secure the sum of the best children found so far

                # If full, to take parent edge 'v', we must drop the smallest child
                if len(hi) == k: v -= hi[0] 

                # Pass the marginal gain (option) to parent only if positive
                if v > 0: (heappush if len(hp) < k else heappushpop)(hp, v)

                i = p # Continue processing up the tree without recursion

        return ans + sum(hs[0])

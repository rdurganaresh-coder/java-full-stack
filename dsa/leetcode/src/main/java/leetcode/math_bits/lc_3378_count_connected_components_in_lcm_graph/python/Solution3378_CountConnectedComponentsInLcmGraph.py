# Problem: Count Connected Components in LCM Graph
# Approach:  Clean, Easy & Efficient DSU Solution 🚀🔥 
# Source: https://leetcode.com/problems/count-connected-components-in-lcm-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class DisjointSet:
    def __init__(self):
        self.par = {}  # Stores the parent (or representative) of each set
        self.size = defaultdict(lambda: 1)  # Tracks the size of each set for union by size

    def find(self, node):
        """Finds the ultimate parent (representative) of the set containing 'node'.
        Implements path compression to optimize future queries."""
        if node not in self.par:  # If node is not present, initialize it as its own parent
            self.par[node] = node
        if node != self.par[node]:  # If node is not its own parent, recursively find its leader
            self.par[node] = self.find(self.par[node])  # Path compression
        return self.par[node]

    def union_by_size(self, u, v):
        """Merges the sets containing 'u' and 'v' using union by size.
        The smaller set is merged into the larger set to optimize tree depth."""
        ulp_u = self.find(u)  # Find the ultimate parent of 'u'
        ulp_v = self.find(v)  # Find the ultimate parent of 'v'
        if ulp_u == ulp_v:  # If both belong to the same set, do nothing
            return 
        if self.size[ulp_u] > self.size[ulp_v]:  # Merge the smaller set into the larger one
            self.size[ulp_u] += self.size[ulp_v]
            self.par[ulp_v] = ulp_u
        else:
            self.size[ulp_v] += self.size[ulp_u]
            self.par[ulp_u] = ulp_v  # Attach 'ulp_u' to 'ulp_v'

class Solution3378_CountConnectedComponentsInLcmGraph:
    def countComponents(self, nums: List[int], threshold: int) -> int:        
        dsu = DisjointSet()
        n = len(nums)
        nums.sort()  # Sort the numbers to handle them in increasing order

        # Edge case: If the smallest number is 1, all numbers >= threshold + 1 are in a single component
        if nums[0] == 1:
            idx = bisect.bisect_left(nums, threshold + 1)  # Find index where numbers >= threshold + 1 start
            return n - idx + 1  # Count of elements forming a single component

        # Initialize DSU by adding each number as its own set
        for i, num in enumerate(nums):
            dsu.find(num)  # Ensures every number has an entry in the parent dictionary

            # Try to merge multiples of 'num' with 'num' if they are greater than threshold
            for multiple in range(num + num, threshold + 1, num):
                dsu.union_by_size(num, multiple)

        # Apply path compression to ensure all nodes point to their final representative
        for node in dsu.par:
            dsu.find(node)  

        # Count the number of unique connected components
        return len(set(dsu.par.values()))

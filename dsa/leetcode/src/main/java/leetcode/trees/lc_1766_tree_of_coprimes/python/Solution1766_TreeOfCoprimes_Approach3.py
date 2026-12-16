# Problem: Tree of Coprimes
# Approach: Python Hard
# Source: https://leetcode.com/problems/tree-of-coprimes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1766_TreeOfCoprimes_Approach3:
    def getCoprimes(self, nums: List[int], edges: List[List[int]]) -> List[int]:
        '''
        1 <= nums[i] <= 50

        probably rerooting

        we can precompute if there are no coprime

        TREE IS ROOTED AT 0

        must be an ancestor

        we can brute force this

        since  1 <= nums[i] <= 50, e can keep track of only closest ancestor for each node

        use bitmask

        '''
        N = len(nums)
        ans = [-1] * N
        lookup = defaultdict(list)
        for u, v in edges:
            lookup[u].append(v)
            lookup[v].append(u)



        vals = {}
        INF = 10 ** 10

        def dfs(u, prev, level):
            u_val = nums[u]

            mx_pos = -1
            res = -1
            for val, (node, pos) in vals.items():
                if gcd(u_val, val) == 1:
                    if mx_pos < pos:
                        mx_pos = pos
                        res = node


            ans[u] = res


            place_holder = None

            if u_val in vals:
                place_holder = vals[u_val]


            vals[u_val] = (u, level)


            for v in lookup[u]:
                if v == prev:
                    continue

                dfs(v, u, level + 1)

            if place_holder != None:
                vals[u_val] = place_holder
            else:
                del vals[u_val]




        dfs(0, -1, 0)
        return ans















        return ans
